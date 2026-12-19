package com.facebook.react.fabric.events;

import android.annotation.TargetApi;
import android.util.Log;
import android.util.Pair;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.Scheduler;
import com.facebook.react.fabric.Work;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.TouchesHelper;
import java.io.Closeable;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(5)
public class FabricEventEmitter implements RCTEventEmitter, Closeable {
    private static final String TAG = FabricEventEmitter.class.getSimpleName();
    private final FabricUIManager mFabricUIManager;
    private final Scheduler mScheduler;

    public FabricEventEmitter(ReactApplicationContext context, FabricUIManager fabricUIManager) {
        this.mScheduler = new Scheduler(context);
        this.mFabricUIManager = fabricUIManager;
    }

    @Override // com.facebook.react.uimanager.events.RCTEventEmitter
    public void receiveEvent(int reactTag, String eventName, @Nullable WritableMap params) {
        try {
            long eventTarget = this.mFabricUIManager.createEventTarget(reactTag);
            this.mScheduler.scheduleWork(new FabricUIManagerWork(eventTarget, eventName, params));
        } catch (IllegalViewOperationException e) {
            Log.e(TAG, "Unable to emmit event for tag " + reactTag, e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.mScheduler.shutdown();
    }

    private class FabricUIManagerWork implements Work {
        private final String mEventName;
        private final long mEventTarget;
        private final WritableMap mParams;

        public FabricUIManagerWork(long eventTarget, @Nullable String eventName, WritableMap params) {
            this.mEventTarget = eventTarget;
            this.mEventName = eventName;
            this.mParams = params;
        }

        @Override // com.facebook.react.fabric.Work
        public void run() {
            try {
                FabricEventEmitter.this.mFabricUIManager.invoke(this.mEventTarget, this.mEventName, this.mParams);
            } catch (Throwable t) {
                Log.e(FabricEventEmitter.TAG, "Error sending event " + this.mEventName, t);
            } finally {
                FabricEventEmitter.this.mFabricUIManager.releaseEventTarget(this.mEventTarget);
            }
        }
    }

    @Override // com.facebook.react.uimanager.events.RCTEventEmitter
    public void receiveTouches(String eventTopLevelType, WritableArray touches, WritableArray changedIndices) {
        Pair<WritableArray, WritableArray> result;
        if (TouchesHelper.TOP_TOUCH_END_KEY.equalsIgnoreCase(eventTopLevelType) || TouchesHelper.TOP_TOUCH_CANCEL_KEY.equalsIgnoreCase(eventTopLevelType)) {
            result = removeTouchesAtIndices(touches, changedIndices);
        } else {
            result = touchSubsequence(touches, changedIndices);
        }
        WritableArray changedTouches = (WritableArray) result.first;
        WritableArray touches2 = (WritableArray) result.second;
        for (int jj = 0; jj < changedTouches.size(); jj++) {
            WritableMap touch = getWritableMap(changedTouches.getMap(jj));
            touch.putArray(TouchesHelper.CHANGED_TOUCHES_KEY, changedTouches);
            touch.putArray(TouchesHelper.TOUCHES_KEY, touches2);
            int rootNodeID = 0;
            int target = touch.getInt(TouchesHelper.TARGET_KEY);
            if (target < 1) {
                Log.e(TAG, "A view is reporting that a touch occurred on tag zero.");
            } else {
                rootNodeID = target;
            }
            receiveEvent(rootNodeID, eventTopLevelType, touch);
        }
    }

    private Pair<WritableArray, WritableArray> removeTouchesAtIndices(WritableArray touches, WritableArray indices) {
        WritableArray rippedOut = new WritableNativeArray();
        WritableArray tempTouches = new WritableNativeArray();
        Set<Integer> rippedOutIndices = new HashSet<>();
        for (int i = 0; i < indices.size(); i++) {
            int index = indices.getInt(i);
            rippedOut.pushMap(getWritableMap(touches.getMap(index)));
            rippedOutIndices.add(Integer.valueOf(index));
        }
        for (int j = 0; j < touches.size(); j++) {
            if (!rippedOutIndices.contains(Integer.valueOf(j))) {
                tempTouches.pushMap(getWritableMap(touches.getMap(j)));
            }
        }
        return new Pair<>(rippedOut, tempTouches);
    }

    private Pair<WritableArray, WritableArray> touchSubsequence(WritableArray touches, WritableArray changedIndices) {
        WritableArray result = new WritableNativeArray();
        for (int i = 0; i < changedIndices.size(); i++) {
            result.pushMap(getWritableMap(touches.getMap(i)));
        }
        return new Pair<>(result, touches);
    }

    private WritableMap getWritableMap(ReadableMap readableMap) {
        WritableNativeMap map = new WritableNativeMap();
        map.merge(readableMap);
        return map;
    }
}
