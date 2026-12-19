package com.gurobot.tool;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class SpUtils {
    public static final String SP_CONFIG = "app_config";
    public static SharedPreferences config;
    public static SharedPreferences.Editor editor;

    public static void init(Context c) {
        config = c.getSharedPreferences(SP_CONFIG, 0);
    }

    public static SharedPreferences.Editor getEditor() {
        if (editor == null) {
            editor = config.edit();
        }
        return editor;
    }

    public static void clearAllData() {
        SharedPreferences.Editor editor2 = getEditor();
        editor2.clear();
    }

    public static void putString(String key, String value) {
        getEditor().putString(key, value).commit();
    }

    public static void putInt(String key, int value) {
        getEditor().putInt(key, value).commit();
    }

    public static void putBoolean(String key, boolean value) {
        getEditor().putBoolean(key, value).commit();
    }

    public static void putFloat(String key, float value) {
        getEditor().putFloat(key, value).commit();
    }

    public static void putLong(String key, long value) {
        getEditor().putLong(key, value).commit();
    }

    public static String getString(String key, String defaultValue) {
        return config.getString(key, defaultValue);
    }

    public static int getInt(String key, int defaultValue) {
        return config.getInt(key, defaultValue);
    }

    public static long getLong(String key, int defaultValue) {
        return config.getLong(key, defaultValue);
    }

    public static boolean getBoolean(String key, boolean flag) {
        return config.getBoolean(key, flag);
    }

    public static float getFloat(String key, float defaultValue) {
        return config.getFloat(key, defaultValue);
    }
}
