package com.google.android.gms.internal;

import android.graphics.Canvas;
import android.net.Uri;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class zzrb extends ImageView {

    /* JADX INFO: renamed from: xg */
    private Uri f901xg;

    /* JADX INFO: renamed from: xh */
    private int f902xh;

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public int zzars() {
        return this.f902xh;
    }

    public void zzga(int i) {
        this.f902xh = i;
    }

    public void zzp(Uri uri) {
        this.f901xg = uri;
    }
}
