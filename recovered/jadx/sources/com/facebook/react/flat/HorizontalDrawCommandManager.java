package com.facebook.react.flat;

import android.util.SparseIntArray;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class HorizontalDrawCommandManager extends ClippingDrawCommandManager {
    HorizontalDrawCommandManager(FlatViewGroup flatViewGroup, DrawCommand[] drawCommands) {
        super(flatViewGroup, drawCommands);
    }

    @Override // com.facebook.react.flat.ClippingDrawCommandManager
    int commandStartIndex() {
        int start = Arrays.binarySearch(this.mCommandMaxBottom, this.mClippingRect.left);
        return start < 0 ? start ^ (-1) : start;
    }

    @Override // com.facebook.react.flat.ClippingDrawCommandManager
    int commandStopIndex(int start) {
        int stop = Arrays.binarySearch(this.mCommandMinTop, start, this.mCommandMinTop.length, this.mClippingRect.right);
        return stop < 0 ? stop ^ (-1) : stop;
    }

    @Override // com.facebook.react.flat.ClippingDrawCommandManager
    int regionStopIndex(float touchX, float touchY) {
        int stop = Arrays.binarySearch(this.mRegionMinTop, 1.0E-4f + touchX);
        return stop < 0 ? stop ^ (-1) : stop;
    }

    @Override // com.facebook.react.flat.ClippingDrawCommandManager
    boolean regionAboveTouch(int index, float touchX, float touchY) {
        return this.mRegionMaxBottom[index] < touchX;
    }

    public static void fillMaxMinArrays(NodeRegion[] regions, float[] maxRight, float[] minLeft) {
        float last = 0.0f;
        for (int i = 0; i < regions.length; i++) {
            last = Math.max(last, regions[i].getTouchableRight());
            maxRight[i] = last;
        }
        for (int i2 = regions.length - 1; i2 >= 0; i2--) {
            last = Math.min(last, regions[i2].getTouchableLeft());
            minLeft[i2] = last;
        }
    }

    public static void fillMaxMinArrays(DrawCommand[] commands, float[] maxRight, float[] minLeft, SparseIntArray drawViewIndexMap) {
        float last = 0.0f;
        for (int i = 0; i < commands.length; i++) {
            if (commands[i] instanceof DrawView) {
                DrawView drawView = (DrawView) commands[i];
                drawViewIndexMap.append(drawView.reactTag, i);
                last = Math.max(last, drawView.mLogicalRight);
            } else {
                last = Math.max(last, commands[i].getRight());
            }
            maxRight[i] = last;
        }
        for (int i2 = commands.length - 1; i2 >= 0; i2--) {
            if (commands[i2] instanceof DrawView) {
                last = Math.min(last, ((DrawView) commands[i2]).mLogicalLeft);
            } else {
                last = Math.min(last, commands[i2].getLeft());
            }
            minLeft[i2] = last;
        }
    }
}
