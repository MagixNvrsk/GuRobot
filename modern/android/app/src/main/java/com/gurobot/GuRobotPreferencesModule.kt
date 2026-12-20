package com.gurobot

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import com.facebook.react.bridge.Promise
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

/** Stores non-secret language settings and Keystore-encrypted session credentials. */
class GuRobotPreferencesModule(
  private val appContext: ReactApplicationContext,
) : ReactContextBaseJavaModule(appContext) {
  override fun getName(): String = "GuRobotPreferences"

  private val preferences
    get() = appContext.getSharedPreferences("gurobot_settings", Context.MODE_PRIVATE)

  private val securePreferences
    get() = appContext.getSharedPreferences("gurobot_secure_session", Context.MODE_PRIVATE)

  @ReactMethod
  fun getLanguage(promise: Promise) {
    promise.resolve(preferences.getString("app_language", "ru") ?: "ru")
  }

  @ReactMethod
  fun setLanguage(language: String, promise: Promise) {
    if (language != "ru" && language != "en") {
      promise.reject("E_INVALID_LANGUAGE", "Only ru and en are supported")
      return
    }
    preferences.edit().putString("app_language", language).apply()
    promise.resolve(language)
  }

  /**
   * Encrypts the API credential with an AES-256-GCM key held by Android Keystore.
   * Only ciphertext and the per-write IV are persisted in app preferences.
   */
  @ReactMethod
  fun setAccessToken(token: String, promise: Promise) {
    if (token.isBlank()) {
      promise.reject("E_INVALID_TOKEN", "Access token must not be empty")
      return
    }
    try {
      val cipher = Cipher.getInstance("AES/GCM/NoPadding")
      cipher.init(Cipher.ENCRYPT_MODE, getOrCreateSessionKey())
      val encrypted = cipher.doFinal(token.toByteArray(Charsets.UTF_8))
      val saved = securePreferences.edit()
        .putString("access_token_ciphertext", Base64.encodeToString(encrypted, Base64.NO_WRAP))
        .putString("access_token_iv", Base64.encodeToString(cipher.iv, Base64.NO_WRAP))
        .commit()
      if (!saved) {
        promise.reject("E_SECURE_STORE_WRITE", "Could not persist encrypted session credential")
        return
      }
      promise.resolve(true)
    } catch (error: Exception) {
      promise.reject("E_SECURE_STORE_ENCRYPT", "Could not encrypt session credential", error)
    }
  }

  @ReactMethod
  fun getAccessToken(promise: Promise) {
    val ciphertext = securePreferences.getString("access_token_ciphertext", null)
    val ivText = securePreferences.getString("access_token_iv", null)
    if (ciphertext == null || ivText == null) {
      promise.resolve(null)
      return
    }
    try {
      val cipher = Cipher.getInstance("AES/GCM/NoPadding")
      val iv = Base64.decode(ivText, Base64.NO_WRAP)
      val encrypted = Base64.decode(ciphertext, Base64.NO_WRAP)
      cipher.init(Cipher.DECRYPT_MODE, getOrCreateSessionKey(), GCMParameterSpec(128, iv))
      val token = cipher.doFinal(encrypted).toString(Charsets.UTF_8)
      promise.resolve(token)
    } catch (error: Exception) {
      // Fail closed: never return corrupted data or fall back to plaintext storage.
      securePreferences.edit().clear().commit()
      promise.reject("E_SECURE_STORE_DECRYPT", "Stored session credential could not be decrypted", error)
    }
  }

  @ReactMethod
  fun clearAccessToken(promise: Promise) {
    val cleared = securePreferences.edit().clear().commit()
    if (cleared) promise.resolve(true)
    else promise.reject("E_SECURE_STORE_CLEAR", "Could not clear session credential")
  }

  private fun getOrCreateSessionKey(): SecretKey {
    val keyStore = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
    val existing = keyStore.getKey(SESSION_KEY_ALIAS, null) as? SecretKey
    if (existing != null) return existing

    val generator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
    generator.init(
      KeyGenParameterSpec.Builder(
        SESSION_KEY_ALIAS,
        KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT,
      )
        .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
        .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
        .setKeySize(256)
        .setRandomizedEncryptionRequired(true)
        .build(),
    )
    return generator.generateKey()
  }

  private companion object {
    const val SESSION_KEY_ALIAS = "gurobot_api_session_v1"
  }
}
