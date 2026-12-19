package com.facebook.react.animated;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes.dex */
class FrameBasedAnimationDriver extends AnimationDriver {
    private static final double FRAME_TIME_MILLIS = 16.666666666666668d;
    private int mCurrentLoop;
    private double[] mFrames;
    private double mFromValue;
    private int mIterations;
    private long mStartFrameTimeNanos;
    private double mToValue;

    FrameBasedAnimationDriver(ReadableMap config) {
        resetConfig(config);
    }

    @Override // com.facebook.react.animated.AnimationDriver
    public void resetConfig(ReadableMap config) {
        ReadableArray frames = config.getArray("frames");
        int numberOfFrames = frames.size();
        if (this.mFrames == null || this.mFrames.length != numberOfFrames) {
            this.mFrames = new double[numberOfFrames];
        }
        for (int i = 0; i < numberOfFrames; i++) {
            this.mFrames[i] = frames.getDouble(i);
        }
        this.mToValue = config.getDouble("toValue");
        this.mIterations = config.hasKey("iterations") ? config.getInt("iterations") : 1;
        this.mCurrentLoop = 1;
        this.mHasFinished = this.mIterations == 0;
        this.mStartFrameTimeNanos = -1L;
    }

    @Override // com.facebook.react.animated.AnimationDriver
    public void runAnimationStep(long frameTimeNanos) {
        double nextValue;
        if (this.mStartFrameTimeNanos < 0) {
            this.mStartFrameTimeNanos = frameTimeNanos;
            if (this.mCurrentLoop == 1) {
                this.mFromValue = this.mAnimatedValue.mValue;
            }
        }
        long timeFromStartMillis = (frameTimeNanos - this.mStartFrameTimeNanos) / 1000000;
        int frameIndex = (int) Math.round(timeFromStartMillis / FRAME_TIME_MILLIS);
        if (frameIndex < 0) {
            throw new IllegalStateException("Calculated frame index should never be lower than 0");
        }
        if (!this.mHasFinished) {
            if (frameIndex >= this.mFrames.length - 1) {
                nextValue = this.mToValue;
                if (this.mIterations == -1 || this.mCurrentLoop < this.mIterations) {
                    this.mStartFrameTimeNanos = -1L;
                    this.mCurrentLoop++;
                } else {
                    this.mHasFinished = true;
                }
            } else {
                nextValue = this.mFromValue + (this.mFrames[frameIndex] * (this.mToValue - this.mFromValue));
            }
            this.mAnimatedValue.mValue = nextValue;
        }
    }
}
