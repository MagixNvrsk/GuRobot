package com.gurobot

import com.facebook.react.bridge.Arguments
import com.facebook.react.bridge.Promise
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod
import com.facebook.react.modules.core.DeviceEventManagerModule
import org.json.JSONObject
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetSocketAddress
import java.net.SocketException
import java.nio.charset.StandardCharsets
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Receives legacy GuRobot discovery announcements.
 *
 * The recovered app listens on UDP/12476 and identifies devices by a JSON
 * "uuid" field. This module deliberately does not trust a packet as proof
 * of device identity; binding must still be confirmed by the authenticated API.
 */
class GuRobotUdpModule(
  private val appContext: ReactApplicationContext,
) : ReactContextBaseJavaModule(appContext) {
  private val running = AtomicBoolean(false)
  @Volatile private var socket: DatagramSocket? = null
  @Volatile private var receiverThread: Thread? = null
  @Volatile private var listenerCount = 0
  @Volatile private var multicastLock: android.net.wifi.WifiManager.MulticastLock? = null

  override fun getName(): String = "GuRobotUdp"

  @ReactMethod
  fun addListener(eventName: String) {
    listenerCount += 1
  }

  @ReactMethod
  fun removeListeners(count: Int) {
    listenerCount = (listenerCount - count).coerceAtLeast(0)
  }

  @ReactMethod
  fun startServer(port: Int, promise: Promise) {
    if (port !in 1..65535) {
      promise.reject("E_INVALID_PORT", "UDP port must be between 1 and 65535")
      return
    }
    synchronized(this) {
      if (running.get()) {
        promise.resolve(true)
        return
      }
      try {
        val udp = DatagramSocket(null)
        udp.reuseAddress = true
        udp.bind(InetSocketAddress(port))
        udp.soTimeout = 1000
        val wifiManager = appContext.applicationContext
          .getSystemService(android.content.Context.WIFI_SERVICE) as? android.net.wifi.WifiManager
        multicastLock = wifiManager?.createMulticastLock("GuRobotUdpDiscovery")?.apply {
          setReferenceCounted(false)
          acquire()
        }
        socket = udp
        running.set(true)
        receiverThread = Thread({ receiveLoop(udp) }, "GuRobot-UDP-$port").apply {
          isDaemon = true
          start()
        }
        promise.resolve(true)
      } catch (error: Exception) {
        running.set(false)
        socket?.close()
        socket = null
        releaseMulticastLock()
        promise.reject("E_UDP_START", error.message, error)
      }
    }
  }

  @ReactMethod
  fun stopServer(promise: Promise) {
    stopInternal()
    promise.resolve(true)
  }

  private fun receiveLoop(udp: DatagramSocket) {
    val buffer = ByteArray(8192)
    try {
      while (running.get() && !udp.isClosed) {
        val packet = DatagramPacket(buffer, buffer.size)
        try {
          udp.receive(packet)
          val payload = String(packet.data, packet.offset, packet.length, StandardCharsets.UTF_8)
          val parsed = try {
            JSONObject(payload)
          } catch (_: Exception) {
            null
          } ?: continue

          val uuid = parsed.optString("uuid", "").trim()
          if (uuid.isEmpty()) continue

          if (appContext.hasActiveReactInstance() && listenerCount > 0) {
            val event = Arguments.createMap().apply {
              putString("uuid", uuid)
              putString("address", packet.address.hostAddress ?: "")
              putInt("port", packet.port)
              putString("data", payload)
              putDouble("receivedAt", System.currentTimeMillis().toDouble())
            }
            appContext
              .getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter::class.java)
              .emit("YxgReceiveUdpData", payload)
            appContext
              .getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter::class.java)
              .emit("GuRobotUdpDevice", event)
          }
        } catch (_: java.net.SocketTimeoutException) {
          // Periodically re-check running so stopServer is responsive.
        } catch (error: SocketException) {
          if (running.get()) emitError(error)
          break
        } catch (error: Exception) {
          emitError(error)
        }
      }
    } finally {
      running.set(false)
      if (socket === udp) socket = null
      releaseMulticastLock()
    }
  }

  private fun emitError(error: Exception) {
    if (!appContext.hasActiveReactInstance() || listenerCount <= 0) return
    val event = Arguments.createMap().apply {
      putString("message", error.message ?: "UDP receive error")
    }
    appContext
      .getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter::class.java)
      .emit("GuRobotUdpError", event)
  }

  private fun releaseMulticastLock() {
    multicastLock?.let { lock ->
      try {
        if (lock.isHeld) lock.release()
      } catch (_: RuntimeException) {
      }
    }
    multicastLock = null
  }

  private fun stopInternal() {
    running.set(false)
    socket?.close()
    socket = null
    receiverThread?.interrupt()
    receiverThread = null
    releaseMulticastLock()
  }

  override fun invalidate() {
    stopInternal()
    super.invalidate()
  }
}
