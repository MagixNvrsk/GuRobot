package com.google.android.gms.internal;

import android.app.Dialog;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.MainThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzpn extends zzqj implements DialogInterface.OnCancelListener {
    protected boolean mStarted;

    /* JADX INFO: renamed from: sL */
    protected boolean f658sL;

    /* JADX INFO: renamed from: sM */
    private ConnectionResult f659sM;

    /* JADX INFO: renamed from: sN */
    private int f660sN;

    /* JADX INFO: renamed from: sO */
    private final Handler f661sO;

    /* JADX INFO: renamed from: sh */
    protected final GoogleApiAvailability f662sh;

    private class zza implements Runnable {
        private zza() {
        }

        @Override // java.lang.Runnable
        @MainThread
        public void run() {
            if (zzpn.this.mStarted) {
                if (zzpn.this.f659sM.hasResolution()) {
                    zzpn.this.f841vm.startActivityForResult(GoogleApiActivity.zzb(zzpn.this.getActivity(), zzpn.this.f659sM.getResolution(), zzpn.this.f660sN, false), 1);
                    return;
                }
                if (zzpn.this.f662sh.isUserResolvableError(zzpn.this.f659sM.getErrorCode())) {
                    zzpn.this.f662sh.zza(zzpn.this.getActivity(), zzpn.this.f841vm, zzpn.this.f659sM.getErrorCode(), 2, zzpn.this);
                } else if (zzpn.this.f659sM.getErrorCode() != 18) {
                    zzpn.this.zza(zzpn.this.f659sM, zzpn.this.f660sN);
                } else {
                    final Dialog dialogZza = zzpn.this.f662sh.zza(zzpn.this.getActivity(), zzpn.this);
                    zzpn.this.f662sh.zza(zzpn.this.getActivity().getApplicationContext(), new zzqe.zza() { // from class: com.google.android.gms.internal.zzpn.zza.1
                        @Override // com.google.android.gms.internal.zzqe.zza
                        public void zzaou() {
                            zzpn.this.zzaot();
                            if (dialogZza.isShowing()) {
                                dialogZza.dismiss();
                            }
                        }
                    });
                }
            }
        }
    }

    protected zzpn(zzqk zzqkVar) {
        this(zzqkVar, GoogleApiAvailability.getInstance());
    }

    zzpn(zzqk zzqkVar, GoogleApiAvailability googleApiAvailability) {
        super(zzqkVar);
        this.f660sN = -1;
        this.f661sO = new Handler(Looper.getMainLooper());
        this.f662sh = googleApiAvailability;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // com.google.android.gms.internal.zzqj
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean z = true;
        switch (i) {
            case 1:
                if (i2 != -1) {
                    if (i2 == 0) {
                        this.f659sM = new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null);
                    }
                    z = false;
                }
                if (!z) {
                    zza(this.f659sM, this.f660sN);
                } else {
                    zzaot();
                }
                break;
            case 2:
                int iIsGooglePlayServicesAvailable = this.f662sh.isGooglePlayServicesAvailable(getActivity());
                z = iIsGooglePlayServicesAvailable == 0;
                if (this.f659sM.getErrorCode() == 18 && iIsGooglePlayServicesAvailable == 18) {
                }
                if (!z) {
                    zza(this.f659sM, this.f660sN);
                } else {
                    zzaot();
                }
                break;
            default:
                z = false;
                if (!z) {
                    zza(this.f659sM, this.f660sN);
                } else {
                    zzaot();
                }
                break;
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        zza(new ConnectionResult(13, null), this.f660sN);
        zzaot();
    }

    @Override // com.google.android.gms.internal.zzqj
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f658sL = bundle.getBoolean("resolving_error", false);
            if (this.f658sL) {
                this.f660sN = bundle.getInt("failed_client_id", -1);
                this.f659sM = new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"));
            }
        }
    }

    @Override // com.google.android.gms.internal.zzqj
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("resolving_error", this.f658sL);
        if (this.f658sL) {
            bundle.putInt("failed_client_id", this.f660sN);
            bundle.putInt("failed_status", this.f659sM.getErrorCode());
            bundle.putParcelable("failed_resolution", this.f659sM.getResolution());
        }
    }

    @Override // com.google.android.gms.internal.zzqj
    public void onStart() {
        super.onStart();
        this.mStarted = true;
    }

    @Override // com.google.android.gms.internal.zzqj
    public void onStop() {
        super.onStop();
        this.mStarted = false;
    }

    protected abstract void zza(ConnectionResult connectionResult, int i);

    protected abstract void zzaoo();

    protected void zzaot() {
        this.f660sN = -1;
        this.f658sL = false;
        this.f659sM = null;
        zzaoo();
    }

    public void zzb(ConnectionResult connectionResult, int i) {
        if (this.f658sL) {
            return;
        }
        this.f658sL = true;
        this.f660sN = i;
        this.f659sM = connectionResult;
        this.f661sO.post(new zza());
    }
}
