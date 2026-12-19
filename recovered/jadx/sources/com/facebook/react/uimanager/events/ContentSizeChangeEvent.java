package com.facebook.react.uimanager.events;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;

/* JADX INFO: loaded from: classes.dex */
public class ContentSizeChangeEvent extends Event<ContentSizeChangeEvent> {
    public static final String EVENT_NAME = "topContentSizeChange";
    private final int mHeight;
    private final int mWidth;

    public ContentSizeChangeEvent(int viewTag, int width, int height) {
        super(viewTag);
        this.mWidth = width;
        this.mHeight = height;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "topContentSizeChange";
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void dispatch(RCTEventEmitter rctEventEmitter) {
        WritableMap data = Arguments.createMap();
        data.putDouble("width", PixelUtil.toDIPFromPixel(this.mWidth));
        data.putDouble("height", PixelUtil.toDIPFromPixel(this.mHeight));
        rctEventEmitter.receiveEvent(getViewTag(), "topContentSizeChange", data);
    }
}
