package com.facebook.react.views.text;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultStyleValuesUtil {
    private DefaultStyleValuesUtil() {
        throw new AssertionError("Never invoke this for an Utility class!");
    }

    public static ColorStateList getDefaultTextColorHint(Context context) {
        return getDefaultTextAttribute(context, R.attr.textColorHint);
    }

    public static ColorStateList getDefaultTextColor(Context context) {
        return getDefaultTextAttribute(context, R.attr.textColor);
    }

    public static int getDefaultTextColorHighlight(Context context) {
        return getDefaultTextAttribute(context, R.attr.textColorHighlight).getDefaultColor();
    }

    private static ColorStateList getDefaultTextAttribute(Context context, int attribute) {
        Resources.Theme theme = context.getTheme();
        TypedArray textAppearances = null;
        try {
            textAppearances = theme.obtainStyledAttributes(new int[]{attribute});
            ColorStateList textColor = textAppearances.getColorStateList(0);
            return textColor;
        } finally {
            if (textAppearances != null) {
                textAppearances.recycle();
            }
        }
    }
}
