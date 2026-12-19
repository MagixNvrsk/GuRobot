package com.google.android.gms.common.stats;

import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {
    public abstract int getEventType();

    public abstract long getTimeMillis();

    public String toString() {
        long timeMillis = getTimeMillis();
        String strValueOf = String.valueOf("\t");
        int eventType = getEventType();
        String strValueOf2 = String.valueOf("\t");
        long jZzaut = zzaut();
        String strValueOf3 = String.valueOf(zzauw());
        return new StringBuilder(String.valueOf(strValueOf).length() + 51 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length()).append(timeMillis).append(strValueOf).append(eventType).append(strValueOf2).append(jZzaut).append(strValueOf3).toString();
    }

    public abstract long zzaut();

    public abstract String zzauw();
}
