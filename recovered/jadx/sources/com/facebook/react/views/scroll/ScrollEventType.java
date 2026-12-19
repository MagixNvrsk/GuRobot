package com.facebook.react.views.scroll;

/* JADX INFO: loaded from: classes.dex */
public enum ScrollEventType {
    BEGIN_DRAG("topScrollBeginDrag"),
    END_DRAG("topScrollEndDrag"),
    SCROLL("topScroll"),
    MOMENTUM_BEGIN("topMomentumScrollBegin"),
    MOMENTUM_END("topMomentumScrollEnd");

    private final String mJSEventName;

    ScrollEventType(String jsEventName) {
        this.mJSEventName = jsEventName;
    }

    public String getJSEventName() {
        return this.mJSEventName;
    }
}
