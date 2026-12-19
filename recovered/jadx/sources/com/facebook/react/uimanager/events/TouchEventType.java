package com.facebook.react.uimanager.events;

/* JADX INFO: loaded from: classes.dex */
public enum TouchEventType {
    START("topTouchStart"),
    END(TouchesHelper.TOP_TOUCH_END_KEY),
    MOVE("topTouchMove"),
    CANCEL(TouchesHelper.TOP_TOUCH_CANCEL_KEY);

    private final String mJSEventName;

    TouchEventType(String jsEventName) {
        this.mJSEventName = jsEventName;
    }

    public String getJSEventName() {
        return this.mJSEventName;
    }
}
