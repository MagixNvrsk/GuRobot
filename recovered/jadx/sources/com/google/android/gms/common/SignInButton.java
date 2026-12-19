package com.google.android.gms.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import com.google.android.gms.C0716R;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zzaf;
import com.google.android.gms.common.internal.zzag;
import com.google.android.gms.dynamic.zzg;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {
    public static final int COLOR_AUTO = 2;
    public static final int COLOR_DARK = 0;
    public static final int COLOR_LIGHT = 1;
    public static final int SIZE_ICON_ONLY = 2;
    public static final int SIZE_STANDARD = 0;
    public static final int SIZE_WIDE = 1;
    private int mColor;
    private int mSize;

    /* JADX INFO: renamed from: rA */
    private View.OnClickListener f167rA;

    /* JADX INFO: renamed from: ry */
    private Scope[] f168ry;

    /* JADX INFO: renamed from: rz */
    private View f169rz;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ButtonSize {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ColorScheme {
    }

    public SignInButton(Context context) {
        this(context, null);
    }

    public SignInButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SignInButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f167rA = null;
        zzb(context, attributeSet);
        setStyle(this.mSize, this.mColor, this.f168ry);
    }

    private static Button zza(Context context, int i, int i2, Scope[] scopeArr) {
        zzag zzagVar = new zzag(context);
        zzagVar.zza(context.getResources(), i, i2, scopeArr);
        return zzagVar;
    }

    private void zzb(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C0716R.styleable.SignInButton, 0, 0);
        try {
            this.mSize = typedArrayObtainStyledAttributes.getInt(C0716R.styleable.SignInButton_buttonSize, 0);
            this.mColor = typedArrayObtainStyledAttributes.getInt(C0716R.styleable.SignInButton_colorScheme, 2);
            String string = typedArrayObtainStyledAttributes.getString(C0716R.styleable.SignInButton_scopeUris);
            if (string == null) {
                this.f168ry = null;
            } else {
                String[] strArrSplit = string.trim().split("\\s+");
                this.f168ry = new Scope[strArrSplit.length];
                for (int i = 0; i < strArrSplit.length; i++) {
                    this.f168ry[i] = new Scope(strArrSplit[i].toString());
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private void zzca(Context context) {
        if (this.f169rz != null) {
            removeView(this.f169rz);
        }
        try {
            this.f169rz = zzaf.zzb(context, this.mSize, this.mColor, this.f168ry);
        } catch (zzg.zza e) {
            Log.w("SignInButton", "Sign in button not found, using placeholder instead");
            this.f169rz = zza(context, this.mSize, this.mColor, this.f168ry);
        }
        addView(this.f169rz);
        this.f169rz.setEnabled(isEnabled());
        this.f169rz.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f167rA == null || view != this.f169rz) {
            return;
        }
        this.f167rA.onClick(this);
    }

    public void setColorScheme(int i) {
        setStyle(this.mSize, i, this.f168ry);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f169rz.setEnabled(z);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f167rA = onClickListener;
        if (this.f169rz != null) {
            this.f169rz.setOnClickListener(this);
        }
    }

    public void setScopes(Scope[] scopeArr) {
        setStyle(this.mSize, this.mColor, scopeArr);
    }

    public void setSize(int i) {
        setStyle(i, this.mColor, this.f168ry);
    }

    public void setStyle(int i, int i2) {
        setStyle(i, i2, this.f168ry);
    }

    public void setStyle(int i, int i2, Scope[] scopeArr) {
        this.mSize = i;
        this.mColor = i2;
        this.f168ry = scopeArr;
        zzca(getContext());
    }
}
