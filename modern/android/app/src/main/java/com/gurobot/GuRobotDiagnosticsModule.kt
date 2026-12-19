package com.gurobot

import android.content.ContentValues
import android.content.Context
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.util.Log
import com.facebook.react.bridge.Promise
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** Keeps startup and JavaScript diagnostics locally and exports them to Downloads. */
object GuRobotDiagnosticStore {
  private const val TAG = "GuRobotDiagnostics"
  private const val FILE_NAME = "gurobot-diagnostics.log"

  private fun sanitize(message: String): String {
    var safe = message

    // Redact credential, account and device identifiers in key/value and JSON logs.
    val sensitiveField = Regex(
      """(?i)(["']?(?:password|passwd|pwd|ssid|access[_-]?token|refresh[_-]?token|token|authorization|secret|api[_-]?key|credential|uuid|device[_-]?id|user[_-]?id|account)["']?\\s*[:=]\\s*)(?:"[^"]*"|'[^']*'|[^,\\r\\n;&}]+)""",
    )
    safe = sensitiveField.replace(safe) { match ->
      match.groupValues[1] + "[REDACTED]"
    }

    // Also cover URL query parameters and bearer authorization headers.
    val querySecret = Regex(
      """(?i)([?&](?:password|passwd|pwd|ssid|access[_-]?token|refresh[_-]?token|token|authorization|secret|api[_-]?key|uuid|device[_-]?id|user[_-]?id)=)[^&#\\s]+""",
    )
    safe = querySecret.replace(safe) { match ->
      match.groupValues[1] + "[REDACTED]"
    }
    val bearer = Regex("""(?i)(Bearer\\s+)[A-Za-z0-9._~+/-]+=*""")
    safe = bearer.replace(safe) { match ->
      match.groupValues[1] + "[REDACTED]"
    }
    return safe
  }

  @Synchronized
  fun append(context: Context, message: String) {
    val safeMessage = sanitize(message)
    val line = "${SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(Date())} $safeMessage\n"
    try {
      File(context.filesDir, FILE_NAME).appendText(line, Charsets.UTF_8)
    } catch (error: Exception) {
      Log.e(TAG, "Cannot persist diagnostic line", error)
    }
    Log.i(TAG, safeMessage)
  }

  fun export(context: Context): String {
    val source = File(context.filesDir, FILE_NAME)
    val safeContents = if (source.exists()) sanitize(source.readText(Charsets.UTF_8)) else ""
    val stamp = SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(Date())
    val displayName = "GuRobot-diagnostics-$stamp.txt"

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
      val values = ContentValues().apply {
        put(MediaStore.Downloads.DISPLAY_NAME, displayName)
        put(MediaStore.Downloads.MIME_TYPE, "text/plain")
        put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/GuRobot")
        put(MediaStore.Downloads.IS_PENDING, 1)
      }
      val uri = context.contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
        ?: throw IllegalStateException("Unable to create diagnostic file in Downloads")
      context.contentResolver.openOutputStream(uri)?.use { output ->
        output.write(safeContents.toByteArray(Charsets.UTF_8))
      } ?: throw IllegalStateException("Unable to open diagnostic file")
      values.clear()
      values.put(MediaStore.Downloads.IS_PENDING, 0)
      context.contentResolver.update(uri, values, null, null)
      return "Downloads/GuRobot/$displayName"
    }

    if (context.checkSelfPermission(android.Manifest.permission.WRITE_EXTERNAL_STORAGE) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
      throw SecurityException("WRITE_EXTERNAL_STORAGE permission not granted")
    }
    val directory = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "GuRobot")
    if (!directory.exists() && !directory.mkdirs()) {
      throw IllegalStateException("Unable to create Downloads/GuRobot")
    }
    val target = File(directory, displayName)
    FileOutputStream(target).use { output ->
      output.write(safeContents.toByteArray(Charsets.UTF_8))
    }
    return target.absolutePath
  }
}

class GuRobotDiagnosticsModule(
  private val appContext: ReactApplicationContext,
) : ReactContextBaseJavaModule(appContext) {
  override fun getName(): String = "GuRobotDiagnostics"

  @ReactMethod
  fun log(message: String, level: String, promise: Promise) {
    GuRobotDiagnosticStore.append(appContext, "[JS/$level] $message")
    promise.resolve(true)
  }

  @ReactMethod
  fun exportLogs(promise: Promise) {
    try {
      promise.resolve(GuRobotDiagnosticStore.export(appContext))
    } catch (error: Exception) {
      promise.reject("E_LOG_EXPORT", error.message, error)
    }
  }
}
