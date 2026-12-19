package com.facebook.react.bridge;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class NativeArgumentsParseException extends JSApplicationCausedNativeException {
    public NativeArgumentsParseException(String detailMessage) {
        super(detailMessage);
    }

    public NativeArgumentsParseException(@Nullable String detailMessage, @Nullable Throwable t) {
        super(detailMessage, t);
    }
}
