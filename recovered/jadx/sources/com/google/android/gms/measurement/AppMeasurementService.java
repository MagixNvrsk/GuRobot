package com.google.android.gms.measurement;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.support.annotation.MainThread;
import com.google.android.gms.measurement.internal.zzae;

/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementService extends Service implements zzae.zza {
    private zzae ahI;

    private zzae zzbpq() {
        if (this.ahI == null) {
            this.ahI = new zzae(this);
        }
        return this.ahI;
    }

    @Override // com.google.android.gms.measurement.internal.zzae.zza
    public boolean callServiceStopSelfResult(int i) {
        return stopSelfResult(i);
    }

    @Override // com.google.android.gms.measurement.internal.zzae.zza
    public Context getContext() {
        return this;
    }

    @Override // android.app.Service
    @MainThread
    public IBinder onBind(Intent intent) {
        return zzbpq().onBind(intent);
    }

    @Override // android.app.Service
    @MainThread
    public void onCreate() {
        super.onCreate();
        zzbpq().onCreate();
    }

    @Override // android.app.Service
    @MainThread
    public void onDestroy() {
        zzbpq().onDestroy();
        super.onDestroy();
    }

    @Override // android.app.Service
    @MainThread
    public void onRebind(Intent intent) {
        zzbpq().onRebind(intent);
    }

    @Override // android.app.Service
    @MainThread
    public int onStartCommand(Intent intent, int i, int i2) {
        return zzbpq().onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    @MainThread
    public boolean onUnbind(Intent intent) {
        return zzbpq().onUnbind(intent);
    }
}
