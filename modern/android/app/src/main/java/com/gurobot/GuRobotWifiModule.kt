package com.gurobot

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.provider.Settings
import android.content.pm.PackageManager
import android.net.wifi.WifiManager
import android.os.Build
import android.os.Handler
import android.os.Looper
import com.facebook.react.bridge.Arguments
import com.facebook.react.bridge.Promise
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod

/**
 * Wi-Fi scan bridge based on the recovered YxgWifiList module.
 * Android location permission and location services may be required by the OS.
 */
class GuRobotWifiModule(
  private val appContext: ReactApplicationContext,
) : ReactContextBaseJavaModule(appContext) {
  private val mainHandler = Handler(Looper.getMainLooper())
  private var activeReceiver: BroadcastReceiver? = null
  private var activePromise: Promise? = null

  override fun getName(): String = "GuRobotWifi"

  @ReactMethod
  fun getConnectedSsid(promise: Promise) {
    try {
      val wifiManager = appContext.applicationContext
        .getSystemService(Context.WIFI_SERVICE) as? WifiManager
      if (wifiManager == null || !wifiManager.isWifiEnabled) {
        promise.resolve("")
        return
      }
      @Suppress("DEPRECATION")
      val rawSsid = wifiManager.connectionInfo?.ssid.orEmpty()
      val ssid = rawSsid.removeSurrounding("\\\"").trim()
      promise.resolve(if (ssid == "<unknown ssid>") "" else ssid)
    } catch (error: SecurityException) {
      promise.reject("E_WIFI_PERMISSION", "Location permission is required to read the connected Wi-Fi name", error)
    } catch (error: Exception) {
      promise.reject("E_WIFI_STATE", "Unable to read the connected Wi-Fi network", error)
    }
  }

  @ReactMethod
  fun openWifiSettings(promise: Promise) {
    try {
      val intent = Intent(Settings.ACTION_WIFI_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
      appContext.startActivity(intent)
      promise.resolve(true)
    } catch (error: Exception) {
      promise.reject("E_WIFI_SETTINGS", "Unable to open Android Wi-Fi settings", error)
    }
  }

  @ReactMethod
  fun scanNetworks(promise: Promise) {
    if (appContext.checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) !=
      PackageManager.PERMISSION_GRANTED
    ) {
      promise.reject("E_WIFI_PERMISSION", "Location permission is required to scan nearby Wi-Fi networks")
      return
    }

    val wifiManager = appContext.applicationContext
      .getSystemService(Context.WIFI_SERVICE) as? WifiManager
    if (wifiManager == null) {
      promise.reject("E_WIFI_UNAVAILABLE", "Wi-Fi service is unavailable")
      return
    }
    if (!wifiManager.isWifiEnabled) {
      promise.reject("E_WIFI_DISABLED", "Enable Wi-Fi before scanning for networks")
      return
    }

    synchronized(this) {
      cleanupPendingScan()
      activePromise = promise
      val receiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
          if (intent?.action != WifiManager.SCAN_RESULTS_AVAILABLE_ACTION) return
          val updated = intent.getBooleanExtra(WifiManager.EXTRA_RESULTS_UPDATED, false)
          resolveScan(wifiManager, updated)
        }
      }
      activeReceiver = receiver
      val filter = IntentFilter(WifiManager.SCAN_RESULTS_AVAILABLE_ACTION)
      if (Build.VERSION.SDK_INT >= 33) {
        appContext.registerReceiver(receiver, filter, Context.RECEIVER_NOT_EXPORTED)
      } else {
        @Suppress("DEPRECATION")
        appContext.registerReceiver(receiver, filter)
      }

      mainHandler.postDelayed({
        synchronized(this) {
          if (activePromise === promise) {
            resolveScan(wifiManager, false)
          }
        }
      }, 12000)

      @Suppress("DEPRECATION")
      val started = wifiManager.startScan()
      if (!started) {
        // Android may throttle scans. Return the latest cached results rather than
        // blocking the UI or treating a throttled scan as a fatal failure.
        resolveScan(wifiManager, false)
      }
    }
  }

  private fun resolveScan(wifiManager: WifiManager, updated: Boolean) {
    val promise = activePromise ?: return
    val results = try {
      wifiManager.scanResults
    } catch (error: SecurityException) {
      cleanupPendingScan()
      promise.reject("E_WIFI_PERMISSION", error.message, error)
      return
    }

    val array = Arguments.createArray()
    results
      .filter { it.SSID.isNotBlank() }
      .distinctBy { it.SSID to it.BSSID }
      .sortedBy { it.SSID.lowercase() }
      .forEach { result ->
        array.pushMap(Arguments.createMap().apply {
          putString("ssid", result.SSID)
          putString("bssid", result.BSSID)
          putInt("frequency", result.frequency)
          putInt("level", result.level)
          putString("capabilities", result.capabilities)
        })
      }

    cleanupPendingScan()
    promise.resolve(Arguments.createMap().apply {
      putArray("networks", array)
      putBoolean("updated", updated)
    })
  }

  private fun cleanupPendingScan() {
    activeReceiver?.let { receiver ->
      try {
        appContext.unregisterReceiver(receiver)
      } catch (_: IllegalArgumentException) {
      }
    }
    activeReceiver = null
    activePromise = null
    mainHandler.removeCallbacksAndMessages(null)
  }

  override fun invalidate() {
    cleanupPendingScan()
    super.invalidate()
  }
}
