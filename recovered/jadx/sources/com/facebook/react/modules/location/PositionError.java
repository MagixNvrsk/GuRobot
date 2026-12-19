package com.facebook.react.modules.location;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.iid.InstanceID;

/* JADX INFO: loaded from: classes.dex */
public class PositionError {
    public static int PERMISSION_DENIED = 1;
    public static int POSITION_UNAVAILABLE = 2;
    public static int TIMEOUT = 3;

    public static WritableMap buildError(int code, String message) {
        WritableMap error = Arguments.createMap();
        error.putInt("code", code);
        if (message != null) {
            error.putString("message", message);
        }
        error.putInt("PERMISSION_DENIED", PERMISSION_DENIED);
        error.putInt("POSITION_UNAVAILABLE", POSITION_UNAVAILABLE);
        error.putInt(InstanceID.ERROR_TIMEOUT, TIMEOUT);
        return error;
    }
}
