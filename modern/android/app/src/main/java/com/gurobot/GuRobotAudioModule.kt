package com.gurobot

import android.media.AudioManager
import android.media.MediaPlayer
import com.facebook.react.bridge.Promise
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod
import java.io.File
import java.io.RandomAccessFile

/**
 * Plays a WAV file produced by the recovered GuRobot acoustic encoder.
 *
 * This module intentionally does not generate tones or encode credentials.
 * Only a validated WAV file may be passed here; the codec remains a separate,
 * gated implementation until it matches the original native library.
 */
class GuRobotAudioModule(
  private val appContext: ReactApplicationContext,
) : ReactContextBaseJavaModule(appContext) {
  private val lock = Any()
  @Volatile private var player: MediaPlayer? = null
  @Volatile private var playbackPromise: Promise? = null

  override fun getName(): String = "GuRobotAudio"

  @ReactMethod
  fun playWav(path: String, promise: Promise) {
    val file = try {
      File(path).canonicalFile
    } catch (error: Exception) {
      promise.reject("E_AUDIO_PATH", "Invalid WAV file path", error)
      return
    }

    if (!file.isFile || !file.canRead() || file.length() < 44L || !hasWaveHeader(file)) {
      promise.reject("E_AUDIO_FILE", "WAV file is missing, unreadable, or has an invalid RIFF/WAVE header")
      return
    }

    synchronized(lock) {
      releaseCurrent("E_AUDIO_REPLACED", "Playback replaced by a new WAV file")
      try {
        val next = MediaPlayer()
        player = next
        playbackPromise = promise
        next.setAudioStreamType(AudioManager.STREAM_MUSIC)
        next.setDataSource(file.absolutePath)
        next.setOnPreparedListener { prepared ->
          synchronized(lock) {
            if (player !== prepared) return@setOnPreparedListener
            try {
              prepared.start()
            } catch (error: Exception) {
              finishWithError(prepared, "E_AUDIO_START", "Unable to start WAV playback", error)
            }
          }
        }
        next.setOnCompletionListener { completed ->
          synchronized(lock) {
            if (player === completed) {
              player = null
              val pending = playbackPromise
              playbackPromise = null
              completed.release()
              pending?.resolve(true)
            }
          }
        }
        next.setOnErrorListener { failed, what, extra ->
          synchronized(lock) {
            if (player === failed) {
              finishWithError(
                failed,
                "E_AUDIO_PLAYBACK",
                "WAV playback failed (what=$what, extra=$extra)",
                null,
              )
            }
          }
          true
        }
        next.prepareAsync()
      } catch (error: Exception) {
        val current = player
        if (current != null) {
          finishWithError(current, "E_AUDIO_PREPARE", "Unable to prepare WAV playback", error)
        } else {
          promise.reject("E_AUDIO_PREPARE", "Unable to prepare WAV playback", error)
        }
      }
    }
  }

  @ReactMethod
  fun stopPlayback(promise: Promise) {
    synchronized(lock) {
      releaseCurrent(null, null)
    }
    promise.resolve(true)
  }

  @ReactMethod
  fun isPlaying(promise: Promise) {
    val current = player
    promise.resolve(current?.isPlaying == true)
  }

  private fun hasWaveHeader(file: File): Boolean {
    return try {
      RandomAccessFile(file, "r").use { input ->
        val header = ByteArray(12)
        input.readFully(header)
        String(header, 0, 4, Charsets.US_ASCII) == "RIFF" &&
          String(header, 8, 4, Charsets.US_ASCII) == "WAVE"
      }
    } catch (_: Exception) {
      false
    }
  }

  private fun finishWithError(
    failed: MediaPlayer,
    code: String,
    message: String,
    error: Exception?,
  ) {
    if (player !== failed) return
    player = null
    val pending = playbackPromise
    playbackPromise = null
    try {
      failed.release()
    } catch (_: Exception) {
    }
    if (error == null) pending?.reject(code, message) else pending?.reject(code, message, error)
  }

  private fun releaseCurrent(code: String?, message: String?) {
    val current = player
    player = null
    val pending = playbackPromise
    playbackPromise = null
    if (current != null) {
      try {
        current.release()
      } catch (_: Exception) {
      }
    }
    if (code != null && message != null) {
      pending?.reject(code, message)
    } else {
      pending?.resolve(false)
    }
  }

  override fun invalidate() {
    synchronized(lock) {
      releaseCurrent("E_AUDIO_DESTROYED", "Audio module was destroyed")
    }
    super.invalidate()
  }
}
