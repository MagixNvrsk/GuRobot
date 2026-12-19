package com.google.android.gms.common.internal;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public abstract class DowngradeableSafeParcel extends AbstractSafeParcelable implements ReflectedParcelable {

    /* JADX INFO: renamed from: yq */
    private static final Object f294yq = new Object();

    /* JADX INFO: renamed from: yr */
    private static ClassLoader f295yr = null;

    /* JADX INFO: renamed from: ys */
    private static Integer f296ys = null;

    /* JADX INFO: renamed from: yt */
    private boolean f297yt = false;

    protected static ClassLoader zzass() {
        synchronized (f294yq) {
        }
        return null;
    }

    protected static Integer zzast() {
        synchronized (f294yq) {
        }
        return null;
    }

    private static boolean zzd(Class<?> cls) {
        try {
            return SafeParcelable.NULL.equals(cls.getField("NULL").get(null));
        } catch (IllegalAccessException e) {
            return false;
        } catch (NoSuchFieldException e2) {
            return false;
        }
    }

    protected static boolean zzhk(String str) {
        ClassLoader classLoaderZzass = zzass();
        if (classLoaderZzass == null) {
            return true;
        }
        try {
            return zzd(classLoaderZzass.loadClass(str));
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean zzasu() {
        return false;
    }
}
