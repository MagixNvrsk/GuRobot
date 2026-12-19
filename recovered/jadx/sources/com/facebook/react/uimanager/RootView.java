package com.facebook.react.uimanager;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public interface RootView {
    void handleException(Throwable th);

    void onChildStartedNativeGesture(MotionEvent motionEvent);
}
