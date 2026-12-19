package com.facebook.react.views.scroll;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public class OnScrollDispatchHelper {
    private static final int MIN_EVENT_SEPARATION_MS = 10;
    private int mPrevX = Integer.MIN_VALUE;
    private int mPrevY = Integer.MIN_VALUE;
    private float mXFlingVelocity = 0.0f;
    private float mYFlingVelocity = 0.0f;
    private long mLastScrollEventTimeMs = -11;

    public boolean onScrollChanged(int x, int y) {
        long eventTime = SystemClock.uptimeMillis();
        boolean shouldDispatch = (eventTime - this.mLastScrollEventTimeMs <= 10 && this.mPrevX == x && this.mPrevY == y) ? false : true;
        if (eventTime - this.mLastScrollEventTimeMs != 0) {
            this.mXFlingVelocity = (x - this.mPrevX) / (eventTime - this.mLastScrollEventTimeMs);
            this.mYFlingVelocity = (y - this.mPrevY) / (eventTime - this.mLastScrollEventTimeMs);
        }
        this.mLastScrollEventTimeMs = eventTime;
        this.mPrevX = x;
        this.mPrevY = y;
        return shouldDispatch;
    }

    public float getXFlingVelocity() {
        return this.mXFlingVelocity;
    }

    public float getYFlingVelocity() {
        return this.mYFlingVelocity;
    }
}
