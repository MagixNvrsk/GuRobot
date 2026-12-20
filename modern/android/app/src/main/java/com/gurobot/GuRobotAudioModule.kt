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
 * Plays WAV files produced by the recovered GuRobot acoustic encoder.
 *
 * The bridge accepts only PCM mono/16-bit/32-kHz WAV files. It does not
 * generate tones or encode credentials; the codec remains gated until it
 * matches the original native library sample-for-sample.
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

    if (!file.isFile || !file.canRead() || !hasSupportedPcmWave(file)) {
      promise.reject(
        "E_AUDIO_FILE",
        "Expected a readable mono 16-bit 32000-Hz PCM WAV file",
      )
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
    promise.resolve(try {
      current?.isPlaying == true
    } catch (_: IllegalStateException) {
      false
    })
  }

  /** Validates RIFF chunk bounds and the exact PCM format recovered from libsound.so. */
  private fun hasSupportedPcmWave(file: File): Boolean {
    return try {
      RandomAccessFile(file, "r").use { input ->
        if (input.length() < 44L) return@use false

        val riff = ByteArray(12)
        input.readFully(riff)
        if (
          String(riff, 0, 4, Charsets.US_ASCII) != "RIFF" ||
          String(riff, 8, 4, Charsets.US_ASCII) != "WAVE"
        ) return@use false

        val riffEnd = readUInt32(riff, 4) + 8L
        if (riffEnd < 44L || riffEnd > input.length()) return@use false

        var offset = 12L
        var validFormat = false
        var hasAudioData = false

        while (offset + 8L <= riffEnd) {
          input.seek(offset)
          val chunkHeader = ByteArray(8)
          input.readFully(chunkHeader)
          val chunkId = String(chunkHeader, 0, 4, Charsets.US_ASCII)
          val chunkSize = readUInt32(chunkHeader, 4)
          val chunkData = offset + 8L
          val chunkEnd = chunkData + chunkSize
          if (chunkEnd < chunkData || chunkEnd > riffEnd) return@use false

          when (chunkId) {
            "fmt " -> {
              if (chunkSize < 16L) return@use false
              val format = ByteArray(16)
              input.seek(chunkData)
              input.readFully(format)
              validFormat =
                readUInt16(format, 0) == 1 &&
                readUInt16(format, 2) == 1 &&
                readUInt32(format, 4) == 32000L &&
                readUInt32(format, 8) == 64000L &&
                readUInt16(format, 12) == 2 &&
                readUInt16(format, 14) == 16
            }
            "data" -> hasAudioData = chunkSize > 0L && chunkSize % 2L == 0L
          }

          offset = chunkEnd + (chunkSize and 1L)
        }

        validFormat && hasAudioData
      }
    } catch (_: Exception) {
      false
    }
  }

  private fun readUInt16(bytes: ByteArray, offset: Int): Int =
    (bytes[offset].toInt() and 0xff) or
      ((bytes[offset + 1].toInt() and 0xff) shl 8)

  private fun readUInt32(bytes: ByteArray, offset: Int): Long =
    (bytes[offset].toLong() and 0xffL) or
      ((bytes[offset + 1].toLong() and 0xffL) shl 8) or
      ((bytes[offset + 2].toLong() and 0xffL) shl 16) or
      ((bytes[offset + 3].toLong() and 0xffL) shl 24)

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
