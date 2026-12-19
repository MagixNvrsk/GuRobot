package com.google.android.gms.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public class zzqp extends zzpn {

    /* JADX INFO: renamed from: sA */
    private TaskCompletionSource<Void> f850sA;

    private zzqp(zzqk zzqkVar) {
        super(zzqkVar);
        this.f850sA = new TaskCompletionSource<>();
        this.f841vm.zza("GmsAvailabilityHelper", this);
    }

    public static zzqp zzu(Activity activity) {
        zzqk zzqkVarZzs = zzs(activity);
        zzqp zzqpVar = (zzqp) zzqkVarZzs.zza("GmsAvailabilityHelper", zzqp.class);
        if (zzqpVar == null) {
            return new zzqp(zzqkVarZzs);
        }
        if (!zzqpVar.f850sA.getTask().isComplete()) {
            return zzqpVar;
        }
        zzqpVar.f850sA = new TaskCompletionSource<>();
        return zzqpVar;
    }

    public Task<Void> getTask() {
        return this.f850sA.getTask();
    }

    @Override // com.google.android.gms.internal.zzpn, com.google.android.gms.internal.zzqj
    public void onStop() {
        super.onStop();
        this.f850sA.setException(new CancellationException());
    }

    @Override // com.google.android.gms.internal.zzpn
    protected void zza(ConnectionResult connectionResult, int i) {
        this.f850sA.setException(new Exception());
    }

    @Override // com.google.android.gms.internal.zzpn
    protected void zzaoo() {
        int iIsGooglePlayServicesAvailable = this.f662sh.isGooglePlayServicesAvailable(this.f841vm.zzaqt());
        if (iIsGooglePlayServicesAvailable == 0) {
            this.f850sA.setResult(null);
        } else {
            zzk(new ConnectionResult(iIsGooglePlayServicesAvailable, null));
        }
    }

    public void zzk(ConnectionResult connectionResult) {
        zzb(connectionResult, 0);
    }
}
