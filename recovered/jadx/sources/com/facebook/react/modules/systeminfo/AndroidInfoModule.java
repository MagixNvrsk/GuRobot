package com.facebook.react.modules.systeminfo;

import android.app.UiModeManager;
import android.os.Build;
import android.provider.Settings;
import android.support.v4.os.EnvironmentCompat;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.module.annotations.ReactModule;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = "PlatformConstants")
public class AndroidInfoModule extends ReactContextBaseJavaModule {
    private static final String IS_TESTING = "IS_TESTING";

    public AndroidInfoModule(ReactApplicationContext reactContext) {
        super(reactContext);
    }

    private String uiMode() {
        UiModeManager uiModeManager = (UiModeManager) getReactApplicationContext().getSystemService("uimode");
        switch (uiModeManager.getCurrentModeType()) {
            case 1:
                return "normal";
            case 2:
                return "desk";
            case 3:
                return "car";
            case 4:
                return "tv";
            case 5:
            default:
                return EnvironmentCompat.MEDIA_UNKNOWN;
            case 6:
                return "watch";
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "PlatformConstants";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    @Nullable
    public Map<String, Object> getConstants() {
        HashMap<String, Object> constants = new HashMap<>();
        constants.put("Version", Integer.valueOf(Build.VERSION.SDK_INT));
        constants.put("Release", Build.VERSION.RELEASE);
        constants.put("Serial", Build.SERIAL);
        constants.put("Fingerprint", Build.FINGERPRINT);
        constants.put("Model", Build.MODEL);
        constants.put("ServerHost", AndroidInfoHelpers.getServerHost());
        constants.put("isTesting", Boolean.valueOf("true".equals(System.getProperty(IS_TESTING))));
        constants.put("reactNativeVersion", ReactNativeVersion.VERSION);
        constants.put("uiMode", uiMode());
        constants.put("androidID", Settings.Secure.getString(getReactApplicationContext().getContentResolver(), "android_id"));
        return constants;
    }
}
