package com.google.android.gms.common;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.common.internal.zzab;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class zza implements ServiceConnection {

    /* JADX INFO: renamed from: qZ */
    boolean f538qZ = false;

    /* JADX INFO: renamed from: ra */
    private final BlockingQueue<IBinder> f539ra = new LinkedBlockingQueue();

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f539ra.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    public IBinder zza(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        zzab.zzhj("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f538qZ) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f538qZ = true;
        IBinder iBinderPoll = this.f539ra.poll(j, timeUnit);
        if (iBinderPoll == null) {
            throw new TimeoutException("Timed out waiting for the service connection");
        }
        return iBinderPoll;
    }

    public IBinder zzanf() throws InterruptedException {
        zzab.zzhj("BlockingServiceConnection.getService() called on main thread");
        if (this.f538qZ) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f538qZ = true;
        return this.f539ra.take();
    }
}
