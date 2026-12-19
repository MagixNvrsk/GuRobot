package com.facebook.react.views.modal;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.facebook.infer.annotation.Assertions;

/* JADX INFO: loaded from: classes.dex */
class ModalHostHelper {
    private static final Point MIN_POINT = new Point();
    private static final Point MAX_POINT = new Point();
    private static final Point SIZE_POINT = new Point();

    ModalHostHelper() {
    }

    @TargetApi(16)
    public static Point getModalHostSize(Context context) {
        WindowManager wm = (WindowManager) context.getSystemService("window");
        Display display = ((WindowManager) Assertions.assertNotNull(wm)).getDefaultDisplay();
        display.getCurrentSizeRange(MIN_POINT, MAX_POINT);
        display.getSize(SIZE_POINT);
        int[] attrs = {R.attr.windowFullscreen};
        Resources.Theme theme = context.getTheme();
        TypedArray ta = theme.obtainStyledAttributes(attrs);
        boolean windowFullscreen = ta.getBoolean(0, false);
        Resources resources = context.getResources();
        int statusBarId = resources.getIdentifier("status_bar_height", "dimen", "android");
        int statusBarHeight = 0;
        if (windowFullscreen && statusBarId > 0) {
            statusBarHeight = (int) resources.getDimension(statusBarId);
        }
        return SIZE_POINT.x < SIZE_POINT.y ? new Point(MIN_POINT.x, MAX_POINT.y + statusBarHeight) : new Point(MAX_POINT.x, MIN_POINT.y + statusBarHeight);
    }
}
