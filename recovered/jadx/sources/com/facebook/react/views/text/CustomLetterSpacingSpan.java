package com.facebook.react.views.text;

import android.annotation.TargetApi;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public class CustomLetterSpacingSpan extends MetricAffectingSpan {
    private final float mLetterSpacing;

    public CustomLetterSpacingSpan(float letterSpacing) {
        this.mLetterSpacing = letterSpacing;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint paint) {
        apply(paint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint paint) {
        apply(paint);
    }

    private void apply(TextPaint paint) {
        if (!Float.isNaN(this.mLetterSpacing)) {
            paint.setLetterSpacing(this.mLetterSpacing / paint.getTextSize());
        }
    }
}
