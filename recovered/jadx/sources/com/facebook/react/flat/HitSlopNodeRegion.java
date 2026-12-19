package com.facebook.react.flat;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
final class HitSlopNodeRegion extends NodeRegion {
    private final Rect mHitSlop;

    HitSlopNodeRegion(Rect hitSlop, float left, float top, float right, float bottom, int tag, boolean isVirtual) {
        super(left, top, right, bottom, tag, isVirtual);
        this.mHitSlop = hitSlop;
    }

    @Override // com.facebook.react.flat.NodeRegion
    float getTouchableLeft() {
        return getLeft() - this.mHitSlop.left;
    }

    @Override // com.facebook.react.flat.NodeRegion
    float getTouchableTop() {
        return getTop() - this.mHitSlop.top;
    }

    @Override // com.facebook.react.flat.NodeRegion
    float getTouchableRight() {
        return getRight() + this.mHitSlop.right;
    }

    @Override // com.facebook.react.flat.NodeRegion
    float getTouchableBottom() {
        return getBottom() + this.mHitSlop.bottom;
    }

    @Override // com.facebook.react.flat.NodeRegion
    boolean withinBounds(float touchX, float touchY) {
        return getTouchableLeft() <= touchX && touchX < getTouchableRight() && getTouchableTop() <= touchY && touchY < getTouchableBottom();
    }
}
