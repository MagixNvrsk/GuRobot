package com.facebook.react;

import android.view.KeyEvent;
import android.view.View;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.common.MapBuilder;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ReactAndroidHWInputDeviceHelper {
    private static final Map<Integer, String> KEY_EVENTS_ACTIONS = MapBuilder.m110of(23, "select", 66, "select", 62, "select", 85, "playPause", 89, "rewind", 90, "fastForward");
    private int mLastFocusedViewId = -1;
    private final ReactRootView mReactRootView;

    ReactAndroidHWInputDeviceHelper(ReactRootView mReactRootView) {
        this.mReactRootView = mReactRootView;
    }

    public void handleKeyEvent(KeyEvent ev) {
        int eventKeyCode = ev.getKeyCode();
        int eventKeyAction = ev.getAction();
        if (eventKeyAction == 1 && KEY_EVENTS_ACTIONS.containsKey(Integer.valueOf(eventKeyCode))) {
            dispatchEvent(KEY_EVENTS_ACTIONS.get(Integer.valueOf(eventKeyCode)), this.mLastFocusedViewId);
        }
    }

    public void onFocusChanged(View newFocusedView) {
        if (this.mLastFocusedViewId != newFocusedView.getId()) {
            if (this.mLastFocusedViewId != -1) {
                dispatchEvent("blur", this.mLastFocusedViewId);
            }
            this.mLastFocusedViewId = newFocusedView.getId();
            dispatchEvent("focus", newFocusedView.getId());
        }
    }

    public void clearFocus() {
        if (this.mLastFocusedViewId != -1) {
            dispatchEvent("blur", this.mLastFocusedViewId);
        }
        this.mLastFocusedViewId = -1;
    }

    private void dispatchEvent(String eventType, int targetViewId) {
        WritableMap event = new WritableNativeMap();
        event.putString("eventType", eventType);
        if (targetViewId != -1) {
            event.putInt("tag", targetViewId);
        }
        this.mReactRootView.sendEvent("onHWKeyEvent", event);
    }
}
