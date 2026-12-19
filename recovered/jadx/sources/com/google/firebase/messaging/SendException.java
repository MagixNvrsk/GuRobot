package com.google.firebase.messaging;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class SendException extends Exception {
    public static final int ERROR_INVALID_PARAMETERS = 1;
    public static final int ERROR_SIZE = 2;
    public static final int ERROR_TOO_MANY_MESSAGES = 4;
    public static final int ERROR_TTL_EXCEEDED = 3;
    public static final int ERROR_UNKNOWN = 0;
    private final int zzbyi;

    SendException(String str) {
        super(str);
        this.zzbyi = zztb(str);
    }

    private int zztb(String str) {
        if (str == null) {
            return 0;
        }
        switch (str.toLowerCase(Locale.US)) {
            case "invalid_parameters":
            case "missing_to":
                return 1;
            case "messagetoobig":
                return 2;
            case "service_not_available":
                return 3;
            case "toomanymessages":
                return 4;
            default:
                return 0;
        }
    }

    public int getErrorCode() {
        return this.zzbyi;
    }
}
