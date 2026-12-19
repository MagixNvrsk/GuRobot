package com.facebook.react.views.text;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes.dex */
public class CustomLineHeightSpan implements LineHeightSpan {
    private final int mHeight;

    CustomLineHeightSpan(float height) {
        this.mHeight = (int) Math.ceil(height);
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence text, int start, int end, int spanstartv, int v, Paint.FontMetricsInt fm) {
        if (fm.descent > this.mHeight) {
            int iMin = Math.min(this.mHeight, fm.descent);
            fm.descent = iMin;
            fm.bottom = iMin;
            fm.ascent = 0;
            fm.top = 0;
            return;
        }
        if ((-fm.ascent) + fm.descent > this.mHeight) {
            fm.bottom = fm.descent;
            int i = (-this.mHeight) + fm.descent;
            fm.ascent = i;
            fm.top = i;
            return;
        }
        if ((-fm.ascent) + fm.bottom > this.mHeight) {
            fm.top = fm.ascent;
            fm.bottom = fm.ascent + this.mHeight;
        } else {
            if ((-fm.top) + fm.bottom > this.mHeight) {
                fm.top = fm.bottom - this.mHeight;
                return;
            }
            int additional = this.mHeight - ((-fm.top) + fm.bottom);
            fm.top = (int) (((double) fm.top) - Math.ceil(additional / 2.0f));
            fm.bottom = (int) (((double) fm.bottom) + Math.floor(additional / 2.0f));
            fm.ascent = fm.top;
            fm.descent = fm.bottom;
        }
    }
}
