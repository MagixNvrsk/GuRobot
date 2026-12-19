package com.google.android.gms.internal;

import android.support.annotation.NonNull;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public class zzpk extends zzpn {

    /* JADX INFO: renamed from: sC */
    private final SparseArray<zza> f648sC;

    private class zza implements GoogleApiClient.OnConnectionFailedListener {

        /* JADX INFO: renamed from: sD */
        public final int f649sD;

        /* JADX INFO: renamed from: sE */
        public final GoogleApiClient f650sE;

        /* JADX INFO: renamed from: sF */
        public final GoogleApiClient.OnConnectionFailedListener f651sF;

        public zza(int i, GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            this.f649sD = i;
            this.f650sE = googleApiClient;
            this.f651sF = onConnectionFailedListener;
            googleApiClient.registerConnectionFailedListener(this);
        }

        public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.append((CharSequence) str).append("GoogleApiClient #").print(this.f649sD);
            printWriter.println(":");
            this.f650sE.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            String strValueOf = String.valueOf(connectionResult);
            Log.d("AutoManageHelper", new StringBuilder(String.valueOf(strValueOf).length() + 27).append("beginFailureResolution for ").append(strValueOf).toString());
            zzpk.this.zzb(connectionResult, this.f649sD);
        }

        public void zzaop() {
            this.f650sE.unregisterConnectionFailedListener(this);
            this.f650sE.disconnect();
        }
    }

    private zzpk(zzqk zzqkVar) {
        super(zzqkVar);
        this.f648sC = new SparseArray<>();
        this.f841vm.zza("AutoManageHelper", this);
    }

    public static zzpk zza(zzqi zzqiVar) {
        zzqk zzqkVarZzc = zzc(zzqiVar);
        zzpk zzpkVar = (zzpk) zzqkVarZzc.zza("AutoManageHelper", zzpk.class);
        return zzpkVar != null ? zzpkVar : new zzpk(zzqkVarZzc);
    }

    @Override // com.google.android.gms.internal.zzqj
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.f648sC.size()) {
                return;
            }
            this.f648sC.valueAt(i2).dump(str, fileDescriptor, printWriter, strArr);
            i = i2 + 1;
        }
    }

    @Override // com.google.android.gms.internal.zzpn, com.google.android.gms.internal.zzqj
    public void onStart() {
        super.onStart();
        boolean z = this.mStarted;
        String strValueOf = String.valueOf(this.f648sC);
        Log.d("AutoManageHelper", new StringBuilder(String.valueOf(strValueOf).length() + 14).append("onStart ").append(z).append(" ").append(strValueOf).toString());
        if (this.f658sL) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.f648sC.size()) {
                return;
            }
            this.f648sC.valueAt(i2).f650sE.connect();
            i = i2 + 1;
        }
    }

    @Override // com.google.android.gms.internal.zzpn, com.google.android.gms.internal.zzqj
    public void onStop() {
        super.onStop();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.f648sC.size()) {
                return;
            }
            this.f648sC.valueAt(i2).f650sE.disconnect();
            i = i2 + 1;
        }
    }

    public void zza(int i, GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        com.google.android.gms.common.internal.zzab.zzb(googleApiClient, "GoogleApiClient instance cannot be null");
        com.google.android.gms.common.internal.zzab.zza(this.f648sC.indexOfKey(i) < 0, new StringBuilder(54).append("Already managing a GoogleApiClient with id ").append(i).toString());
        Log.d("AutoManageHelper", new StringBuilder(54).append("starting AutoManage for client ").append(i).append(" ").append(this.mStarted).append(" ").append(this.f658sL).toString());
        this.f648sC.put(i, new zza(i, googleApiClient, onConnectionFailedListener));
        if (!this.mStarted || this.f658sL) {
            return;
        }
        String strValueOf = String.valueOf(googleApiClient);
        Log.d("AutoManageHelper", new StringBuilder(String.valueOf(strValueOf).length() + 11).append("connecting ").append(strValueOf).toString());
        googleApiClient.connect();
    }

    @Override // com.google.android.gms.internal.zzpn
    protected void zza(ConnectionResult connectionResult, int i) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        zza zzaVar = this.f648sC.get(i);
        if (zzaVar != null) {
            zzfh(i);
            GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = zzaVar.f651sF;
            if (onConnectionFailedListener != null) {
                onConnectionFailedListener.onConnectionFailed(connectionResult);
            }
        }
    }

    @Override // com.google.android.gms.internal.zzpn
    protected void zzaoo() {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.f648sC.size()) {
                return;
            }
            this.f648sC.valueAt(i2).f650sE.connect();
            i = i2 + 1;
        }
    }

    public void zzfh(int i) {
        zza zzaVar = this.f648sC.get(i);
        this.f648sC.remove(i);
        if (zzaVar != null) {
            zzaVar.zzaop();
        }
    }
}
