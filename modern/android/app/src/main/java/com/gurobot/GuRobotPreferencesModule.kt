package com.gurobot

import android.content.Context
import com.facebook.react.bridge.Promise
import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.bridge.ReactContextBaseJavaModule
import com.facebook.react.bridge.ReactMethod

/** Persists the user's RU/EN choice in Android private app preferences. */
class GuRobotPreferencesModule(
  private val appContext: ReactApplicationContext,
) : ReactContextBaseJavaModule(appContext) {
  override fun getName(): String = "GuRobotPreferences"

  private val preferences
    get() = appContext.getSharedPreferences("gurobot_settings", Context.MODE_PRIVATE)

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
}
