package com.facebook.react.packagerconnection;

import com.facebook.common.logging.FLog;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class RequestOnlyHandler implements RequestHandler {
    private static final String TAG = JSPackagerClient.class.getSimpleName();

    @Override // com.facebook.react.packagerconnection.RequestHandler
    public abstract void onRequest(@Nullable Object obj, Responder responder);

    @Override // com.facebook.react.packagerconnection.RequestHandler
    public final void onNotification(@Nullable Object params) {
        FLog.m42e(TAG, "Notification is not supported");
    }
}
