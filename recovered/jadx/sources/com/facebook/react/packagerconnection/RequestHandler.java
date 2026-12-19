package com.facebook.react.packagerconnection;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface RequestHandler {
    void onNotification(@Nullable Object obj);

    void onRequest(@Nullable Object obj, Responder responder);
}
