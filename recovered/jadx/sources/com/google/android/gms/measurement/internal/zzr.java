package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.annotation.MainThread;
import android.support.annotation.WorkerThread;

/* JADX INFO: loaded from: classes.dex */
class zzr extends BroadcastReceiver {

    /* JADX INFO: renamed from: Z */
    static final String f953Z = zzr.class.getName();

    /* JADX INFO: renamed from: aa */
    private boolean f954aa;

    /* JADX INFO: renamed from: ab */
    private boolean f955ab;
    private final zzx ahD;

    zzr(zzx zzxVar) {
        com.google.android.gms.common.internal.zzab.zzy(zzxVar);
        this.ahD = zzxVar;
    }

    private Context getContext() {
        return this.ahD.getContext();
    }

    private zzp zzbsd() {
        return this.ahD.zzbsd();
    }

    @WorkerThread
    public boolean isRegistered() {
        this.ahD.zzwu();
        return this.f954aa;
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public void onReceive(Context context, Intent intent) {
        this.ahD.zzzg();
        String action = intent.getAction();
        zzbsd().zzbtc().zzj("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            zzbsd().zzbsx().zzj("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        final boolean zZzadj = this.ahD.zzbts().zzadj();
        if (this.f955ab != zZzadj) {
            this.f955ab = zZzadj;
            this.ahD.zzbsc().zzm(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzr.1
                @Override // java.lang.Runnable
                public void run() {
                    zzr.this.ahD.zzas(zZzadj);
                }
            });
        }
    }

    @WorkerThread
    public void unregister() {
        this.ahD.zzzg();
        this.ahD.zzwu();
        if (isRegistered()) {
            zzbsd().zzbtc().log("Unregistering connectivity change receiver");
            this.f954aa = false;
            this.f955ab = false;
            try {
                getContext().unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                zzbsd().zzbsv().zzj("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    @WorkerThread
    public void zzadg() {
        this.ahD.zzzg();
        this.ahD.zzwu();
        if (this.f954aa) {
            return;
        }
        getContext().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f955ab = this.ahD.zzbts().zzadj();
        zzbsd().zzbtc().zzj("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f955ab));
        this.f954aa = true;
    }
}
