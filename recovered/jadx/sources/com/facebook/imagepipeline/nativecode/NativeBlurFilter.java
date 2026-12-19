package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import com.facebook.common.internal.DoNotStrip;
import com.facebook.common.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public class NativeBlurFilter {
    @DoNotStrip
    private static native void nativeIterativeBoxBlur(Bitmap bitmap, int i, int i2);

    static {
        ImagePipelineNativeLoader.load();
    }

    public static void iterativeBoxBlur(Bitmap bitmap, int iterations, int blurRadius) {
        Preconditions.checkNotNull(bitmap);
        Preconditions.checkArgument(iterations > 0);
        Preconditions.checkArgument(blurRadius > 0);
        nativeIterativeBoxBlur(bitmap, iterations, blurRadius);
    }
}
