package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class zzra extends Drawable implements Drawable.Callback {
    private int mFrom;

    /* JADX INFO: renamed from: wK */
    private boolean f884wK;

    /* JADX INFO: renamed from: wQ */
    private int f885wQ;

    /* JADX INFO: renamed from: wR */
    private int f886wR;

    /* JADX INFO: renamed from: wS */
    private int f887wS;

    /* JADX INFO: renamed from: wT */
    private int f888wT;

    /* JADX INFO: renamed from: wU */
    private int f889wU;

    /* JADX INFO: renamed from: wV */
    private boolean f890wV;

    /* JADX INFO: renamed from: wW */
    private zzb f891wW;

    /* JADX INFO: renamed from: wX */
    private Drawable f892wX;

    /* JADX INFO: renamed from: wY */
    private Drawable f893wY;

    /* JADX INFO: renamed from: wZ */
    private boolean f894wZ;

    /* JADX INFO: renamed from: xa */
    private boolean f895xa;

    /* JADX INFO: renamed from: xb */
    private boolean f896xb;

    /* JADX INFO: renamed from: xc */
    private int f897xc;
    private long zzczg;

    private static final class zza extends Drawable {

        /* JADX INFO: renamed from: xd */
        private static final zza f898xd = new zza();

        /* JADX INFO: renamed from: xe */
        private static final C1065zza f899xe = new C1065zza();

        /* JADX INFO: renamed from: com.google.android.gms.internal.zzra$zza$zza, reason: collision with other inner class name */
        private static final class C1065zza extends Drawable.ConstantState {
            private C1065zza() {
            }

            @Override // android.graphics.drawable.Drawable.ConstantState
            public int getChangingConfigurations() {
                return 0;
            }

            @Override // android.graphics.drawable.Drawable.ConstantState
            public Drawable newDrawable() {
                return zza.f898xd;
            }
        }

        private zza() {
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
        }

        @Override // android.graphics.drawable.Drawable
        public Drawable.ConstantState getConstantState() {
            return f899xe;
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -2;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    static final class zzb extends Drawable.ConstantState {
        int mChangingConfigurations;

        /* JADX INFO: renamed from: xf */
        int f900xf;

        zzb(zzb zzbVar) {
            if (zzbVar != null) {
                this.mChangingConfigurations = zzbVar.mChangingConfigurations;
                this.f900xf = zzbVar.f900xf;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.mChangingConfigurations;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new zzra(this);
        }
    }

    public zzra(Drawable drawable, Drawable drawable2) {
        this(null);
        drawable = drawable == null ? zza.f898xd : drawable;
        this.f892wX = drawable;
        drawable.setCallback(this);
        this.f891wW.f900xf |= drawable.getChangingConfigurations();
        drawable2 = drawable2 == null ? zza.f898xd : drawable2;
        this.f893wY = drawable2;
        drawable2.setCallback(this);
        this.f891wW.f900xf |= drawable2.getChangingConfigurations();
    }

    zzra(zzb zzbVar) {
        this.f885wQ = 0;
        this.f887wS = 255;
        this.f889wU = 0;
        this.f884wK = true;
        this.f891wW = new zzb(zzbVar);
    }

    public boolean canConstantState() {
        if (!this.f894wZ) {
            this.f895xa = (this.f892wX.getConstantState() == null || this.f893wY.getConstantState() == null) ? false : true;
            this.f894wZ = true;
        }
        return this.f895xa;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z = true;
        boolean z2 = false;
        switch (this.f885wQ) {
            case 1:
                this.zzczg = SystemClock.uptimeMillis();
                this.f885wQ = 2;
                break;
            case 2:
                if (this.zzczg >= 0) {
                    float fUptimeMillis = (SystemClock.uptimeMillis() - this.zzczg) / this.f888wT;
                    z = fUptimeMillis >= 1.0f;
                    if (z) {
                        this.f885wQ = 0;
                    }
                    this.f889wU = (int) ((Math.min(fUptimeMillis, 1.0f) * (this.f886wR + 0)) + 0.0f);
                    break;
                }
            default:
                z2 = z;
                break;
        }
        int i = this.f889wU;
        boolean z3 = this.f884wK;
        Drawable drawable = this.f892wX;
        Drawable drawable2 = this.f893wY;
        if (z2) {
            if (!z3 || i == 0) {
                drawable.draw(canvas);
            }
            if (i == this.f887wS) {
                drawable2.setAlpha(this.f887wS);
                drawable2.draw(canvas);
                return;
            }
            return;
        }
        if (z3) {
            drawable.setAlpha(this.f887wS - i);
        }
        drawable.draw(canvas);
        if (z3) {
            drawable.setAlpha(this.f887wS);
        }
        if (i > 0) {
            drawable2.setAlpha(i);
            drawable2.draw(canvas);
            drawable2.setAlpha(this.f887wS);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f891wW.mChangingConfigurations | this.f891wW.f900xf;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (!canConstantState()) {
            return null;
        }
        this.f891wW.mChangingConfigurations = getChangingConfigurations();
        return this.f891wW;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.f892wX.getIntrinsicHeight(), this.f893wY.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.f892wX.getIntrinsicWidth(), this.f893wY.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (!this.f896xb) {
            this.f897xc = Drawable.resolveOpacity(this.f892wX.getOpacity(), this.f893wY.getOpacity());
            this.f896xb = true;
        }
        return this.f897xc;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    @TargetApi(11)
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback;
        if (!com.google.android.gms.common.util.zzs.zzavn() || (callback = getCallback()) == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f890wV && super.mutate() == this) {
            if (!canConstantState()) {
                throw new IllegalStateException("One or more children of this LayerDrawable does not have constant state; this drawable cannot be mutated.");
            }
            this.f892wX.mutate();
            this.f893wY.mutate();
            this.f890wV = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f892wX.setBounds(rect);
        this.f893wY.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    @TargetApi(11)
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback;
        if (!com.google.android.gms.common.util.zzs.zzavn() || (callback = getCallback()) == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f889wU == this.f887wS) {
            this.f889wU = i;
        }
        this.f887wS = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f892wX.setColorFilter(colorFilter);
        this.f893wY.setColorFilter(colorFilter);
    }

    public void startTransition(int i) {
        this.mFrom = 0;
        this.f886wR = this.f887wS;
        this.f889wU = 0;
        this.f888wT = i;
        this.f885wQ = 1;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    @TargetApi(11)
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback;
        if (!com.google.android.gms.common.util.zzs.zzavn() || (callback = getCallback()) == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public Drawable zzarq() {
        return this.f893wY;
    }
}
