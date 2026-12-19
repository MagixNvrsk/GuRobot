package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.support.annotation.BinderThread;
import android.support.annotation.NonNull;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.signin.internal.SignInResponse;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public class zzpw implements zzpz {
    private final Context mContext;

    /* JADX INFO: renamed from: si */
    private final Api.zza<? extends zzvu, zzvv> f706si;

    /* JADX INFO: renamed from: tA */
    private ConnectionResult f707tA;

    /* JADX INFO: renamed from: tB */
    private int f708tB;

    /* JADX INFO: renamed from: tD */
    private int f710tD;

    /* JADX INFO: renamed from: tG */
    private zzvu f713tG;

    /* JADX INFO: renamed from: tH */
    private int f714tH;

    /* JADX INFO: renamed from: tI */
    private boolean f715tI;

    /* JADX INFO: renamed from: tJ */
    private boolean f716tJ;

    /* JADX INFO: renamed from: tK */
    private com.google.android.gms.common.internal.zzq f717tK;

    /* JADX INFO: renamed from: tL */
    private boolean f718tL;

    /* JADX INFO: renamed from: tM */
    private boolean f719tM;

    /* JADX INFO: renamed from: tN */
    private final com.google.android.gms.common.internal.zzg f720tN;

    /* JADX INFO: renamed from: tO */
    private final Map<Api<?>, Integer> f721tO;

    /* JADX INFO: renamed from: tr */
    private final Lock f723tr;

    /* JADX INFO: renamed from: tw */
    private final zzqa f724tw;

    /* JADX INFO: renamed from: tz */
    private final com.google.android.gms.common.zzc f725tz;

    /* JADX INFO: renamed from: tC */
    private int f709tC = 0;

    /* JADX INFO: renamed from: tE */
    private final Bundle f711tE = new Bundle();

    /* JADX INFO: renamed from: tF */
    private final Set<Api.zzc> f712tF = new HashSet();

    /* JADX INFO: renamed from: tP */
    private ArrayList<Future<?>> f722tP = new ArrayList<>();

    private static class zza implements com.google.android.gms.common.internal.zzd.zzf {

        /* JADX INFO: renamed from: pN */
        private final Api<?> f727pN;

        /* JADX INFO: renamed from: tR */
        private final WeakReference<zzpw> f728tR;

        /* JADX INFO: renamed from: tf */
        private final int f729tf;

        public zza(zzpw zzpwVar, Api<?> api, int i) {
            this.f728tR = new WeakReference<>(zzpwVar);
            this.f727pN = api;
            this.f729tf = i;
        }

        @Override // com.google.android.gms.common.internal.zzd.zzf
        public void zzh(@NonNull ConnectionResult connectionResult) {
            zzpw zzpwVar = this.f728tR.get();
            if (zzpwVar == null) {
                return;
            }
            com.google.android.gms.common.internal.zzab.zza(Looper.myLooper() == zzpwVar.f724tw.f782th.getLooper(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
            zzpwVar.f723tr.lock();
            try {
                if (zzpwVar.zzfi(0)) {
                    if (!connectionResult.isSuccess()) {
                        zzpwVar.zzb(connectionResult, this.f727pN, this.f729tf);
                    }
                    if (zzpwVar.zzapm()) {
                        zzpwVar.zzapn();
                    }
                }
            } finally {
                zzpwVar.f723tr.unlock();
            }
        }
    }

    private class zzb extends zzf {

        /* JADX INFO: renamed from: tS */
        private final Map<Api.zze, zza> f731tS;

        public zzb(Map<Api.zze, zza> map) {
            super();
            this.f731tS = map;
        }

        @Override // com.google.android.gms.internal.zzpw.zzf
        @WorkerThread
        public void zzapl() {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4 = true;
            Iterator<Api.zze> it = this.f731tS.keySet().iterator();
            boolean z5 = true;
            boolean z6 = false;
            while (true) {
                if (!it.hasNext()) {
                    z4 = z6;
                    z = false;
                    break;
                }
                Api.zze next = it.next();
                if (!next.zzanu()) {
                    z2 = false;
                    z3 = z6;
                } else if (this.f731tS.get(next).f729tf == 0) {
                    z = true;
                    break;
                } else {
                    z2 = z5;
                    z3 = true;
                }
                z6 = z3;
                z5 = z2;
            }
            int iIsGooglePlayServicesAvailable = z4 ? zzpw.this.f725tz.isGooglePlayServicesAvailable(zzpw.this.mContext) : 0;
            if (iIsGooglePlayServicesAvailable != 0 && (z || z5)) {
                final ConnectionResult connectionResult = new ConnectionResult(iIsGooglePlayServicesAvailable, null);
                zzpw.this.f724tw.zza(new zzqa.zza(zzpw.this) { // from class: com.google.android.gms.internal.zzpw.zzb.1
                    @Override // com.google.android.gms.internal.zzqa.zza
                    public void zzapl() {
                        zzpw.this.zzg(connectionResult);
                    }
                });
                return;
            }
            if (zzpw.this.f715tI) {
                zzpw.this.f713tG.connect();
            }
            for (Api.zze zzeVar : this.f731tS.keySet()) {
                final zza zzaVar = this.f731tS.get(zzeVar);
                if (!zzeVar.zzanu() || iIsGooglePlayServicesAvailable == 0) {
                    zzeVar.zza(zzaVar);
                } else {
                    zzpw.this.f724tw.zza(new zzqa.zza(zzpw.this) { // from class: com.google.android.gms.internal.zzpw.zzb.2
                        @Override // com.google.android.gms.internal.zzqa.zza
                        public void zzapl() {
                            zzaVar.zzh(new ConnectionResult(16, null));
                        }
                    });
                }
            }
        }
    }

    private class zzc extends zzf {

        /* JADX INFO: renamed from: tW */
        private final ArrayList<Api.zze> f737tW;

        public zzc(ArrayList<Api.zze> arrayList) {
            super();
            this.f737tW = arrayList;
        }

        @Override // com.google.android.gms.internal.zzpw.zzf
        @WorkerThread
        public void zzapl() {
            zzpw.this.f724tw.f782th.f760uj = zzpw.this.zzaps();
            Iterator<Api.zze> it = this.f737tW.iterator();
            while (it.hasNext()) {
                it.next().zza(zzpw.this.f717tK, zzpw.this.f724tw.f782th.f760uj);
            }
        }
    }

    private static class zzd extends com.google.android.gms.signin.internal.zzb {

        /* JADX INFO: renamed from: tR */
        private final WeakReference<zzpw> f738tR;

        zzd(zzpw zzpwVar) {
            this.f738tR = new WeakReference<>(zzpwVar);
        }

        @Override // com.google.android.gms.signin.internal.zzb, com.google.android.gms.signin.internal.zzd
        @BinderThread
        public void zzb(final SignInResponse signInResponse) {
            final zzpw zzpwVar = this.f738tR.get();
            if (zzpwVar == null) {
                return;
            }
            zzpwVar.f724tw.zza(new zzqa.zza(zzpwVar) { // from class: com.google.android.gms.internal.zzpw.zzd.1
                @Override // com.google.android.gms.internal.zzqa.zza
                public void zzapl() {
                    zzpwVar.zza(signInResponse);
                }
            });
        }
    }

    private class zze implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
        private zze() {
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnected(Bundle bundle) {
            zzpw.this.f713tG.zza(new zzd(zzpw.this));
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            zzpw.this.f723tr.lock();
            try {
                if (zzpw.this.zzf(connectionResult)) {
                    zzpw.this.zzapq();
                    zzpw.this.zzapn();
                } else {
                    zzpw.this.zzg(connectionResult);
                }
            } finally {
                zzpw.this.f723tr.unlock();
            }
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnectionSuspended(int i) {
        }
    }

    private abstract class zzf implements Runnable {
        private zzf() {
        }

        @Override // java.lang.Runnable
        @WorkerThread
        public void run() {
            zzpw.this.f723tr.lock();
            try {
                if (Thread.interrupted()) {
                    return;
                }
                zzapl();
                return;
            } catch (RuntimeException e) {
                zzpw.this.f724tw.zza(e);
                return;
            } finally {
                zzpw.this.f723tr.unlock();
            }
            zzpw.this.f723tr.unlock();
        }

        @WorkerThread
        protected abstract void zzapl();
    }

    public zzpw(zzqa zzqaVar, com.google.android.gms.common.internal.zzg zzgVar, Map<Api<?>, Integer> map, com.google.android.gms.common.zzc zzcVar, Api.zza<? extends zzvu, zzvv> zzaVar, Lock lock, Context context) {
        this.f724tw = zzqaVar;
        this.f720tN = zzgVar;
        this.f721tO = map;
        this.f725tz = zzcVar;
        this.f706si = zzaVar;
        this.f723tr = lock;
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zza(SignInResponse signInResponse) {
        if (zzfi(0)) {
            ConnectionResult connectionResultZzath = signInResponse.zzath();
            if (!connectionResultZzath.isSuccess()) {
                if (!zzf(connectionResultZzath)) {
                    zzg(connectionResultZzath);
                    return;
                } else {
                    zzapq();
                    zzapn();
                    return;
                }
            }
            ResolveAccountResponse resolveAccountResponseZzbzz = signInResponse.zzbzz();
            ConnectionResult connectionResultZzath2 = resolveAccountResponseZzbzz.zzath();
            if (!connectionResultZzath2.isSuccess()) {
                String strValueOf = String.valueOf(connectionResultZzath2);
                Log.wtf("GoogleApiClientConnecting", new StringBuilder(String.valueOf(strValueOf).length() + 48).append("Sign-in succeeded with resolve account failure: ").append(strValueOf).toString(), new Exception());
                zzg(connectionResultZzath2);
            } else {
                this.f716tJ = true;
                this.f717tK = resolveAccountResponseZzbzz.zzatg();
                this.f718tL = resolveAccountResponseZzbzz.zzati();
                this.f719tM = resolveAccountResponseZzbzz.zzatj();
                zzapn();
            }
        }
    }

    private boolean zza(int i, int i2, ConnectionResult connectionResult) {
        if (i2 != 1 || zze(connectionResult)) {
            return this.f707tA == null || i < this.f708tB;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean zzapm() {
        this.f710tD--;
        if (this.f710tD > 0) {
            return false;
        }
        if (this.f710tD < 0) {
            Log.w("GoogleApiClientConnecting", this.f724tw.f782th.zzapy());
            Log.wtf("GoogleApiClientConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            zzg(new ConnectionResult(8, null));
            return false;
        }
        if (this.f707tA == null) {
            return true;
        }
        this.f724tw.f785uA = this.f708tB;
        zzg(this.f707tA);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzapn() {
        if (this.f710tD != 0) {
            return;
        }
        if (!this.f715tI || this.f716tJ) {
            zzapo();
        }
    }

    private void zzapo() {
        ArrayList arrayList = new ArrayList();
        this.f709tC = 1;
        this.f710tD = this.f724tw.f787ui.size();
        for (Api.zzc<?> zzcVar : this.f724tw.f787ui.keySet()) {
            if (!this.f724tw.f790ux.containsKey(zzcVar)) {
                arrayList.add(this.f724tw.f787ui.get(zzcVar));
            } else if (zzapm()) {
                zzapp();
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f722tP.add(zzqb.zzaqc().submit(new zzc(arrayList)));
    }

    private void zzapp() {
        this.f724tw.zzaqa();
        zzqb.zzaqc().execute(new Runnable() { // from class: com.google.android.gms.internal.zzpw.1
            @Override // java.lang.Runnable
            public void run() {
                zzpw.this.f725tz.zzbp(zzpw.this.mContext);
            }
        });
        if (this.f713tG != null) {
            if (this.f718tL) {
                this.f713tG.zza(this.f717tK, this.f719tM);
            }
            zzbm(false);
        }
        Iterator<Api.zzc<?>> it = this.f724tw.f790ux.keySet().iterator();
        while (it.hasNext()) {
            this.f724tw.f787ui.get(it.next()).disconnect();
        }
        this.f724tw.f786uB.zzm(this.f711tE.isEmpty() ? null : this.f711tE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzapq() {
        this.f715tI = false;
        this.f724tw.f782th.f760uj = Collections.emptySet();
        for (Api.zzc<?> zzcVar : this.f712tF) {
            if (!this.f724tw.f790ux.containsKey(zzcVar)) {
                this.f724tw.f790ux.put(zzcVar, new ConnectionResult(17, null));
            }
        }
    }

    private void zzapr() {
        Iterator<Future<?>> it = this.f722tP.iterator();
        while (it.hasNext()) {
            it.next().cancel(true);
        }
        this.f722tP.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Set<Scope> zzaps() {
        if (this.f720tN == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(this.f720tN.zzasj());
        Map<Api<?>, com.google.android.gms.common.internal.zzg.zza> mapZzasl = this.f720tN.zzasl();
        for (Api<?> api : mapZzasl.keySet()) {
            if (!this.f724tw.f790ux.containsKey(api.zzans())) {
                hashSet.addAll(mapZzasl.get(api).f393dT);
            }
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzb(ConnectionResult connectionResult, Api<?> api, int i) {
        if (i != 2) {
            int priority = api.zzanp().getPriority();
            if (zza(priority, i, connectionResult)) {
                this.f707tA = connectionResult;
                this.f708tB = priority;
            }
        }
        this.f724tw.f790ux.put(api.zzans(), connectionResult);
    }

    private void zzbm(boolean z) {
        if (this.f713tG != null) {
            if (this.f713tG.isConnected() && z) {
                this.f713tG.zzbzo();
            }
            this.f713tG.disconnect();
            this.f717tK = null;
        }
    }

    private boolean zze(ConnectionResult connectionResult) {
        return connectionResult.hasResolution() || this.f725tz.zzfc(connectionResult.getErrorCode()) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean zzf(ConnectionResult connectionResult) {
        if (this.f714tH != 2) {
            return this.f714tH == 1 && !connectionResult.hasResolution();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean zzfi(int i) {
        if (this.f709tC == i) {
            return true;
        }
        Log.w("GoogleApiClientConnecting", this.f724tw.f782th.zzapy());
        String strValueOf = String.valueOf(this);
        Log.w("GoogleApiClientConnecting", new StringBuilder(String.valueOf(strValueOf).length() + 23).append("Unexpected callback in ").append(strValueOf).toString());
        Log.w("GoogleApiClientConnecting", new StringBuilder(33).append("mRemainingConnections=").append(this.f710tD).toString());
        String strValueOf2 = String.valueOf(zzfj(this.f709tC));
        String strValueOf3 = String.valueOf(zzfj(i));
        Log.wtf("GoogleApiClientConnecting", new StringBuilder(String.valueOf(strValueOf2).length() + 70 + String.valueOf(strValueOf3).length()).append("GoogleApiClient connecting is in step ").append(strValueOf2).append(" but received callback for step ").append(strValueOf3).toString(), new Exception());
        zzg(new ConnectionResult(8, null));
        return false;
    }

    private String zzfj(int i) {
        switch (i) {
            case 0:
                return "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
            case 1:
                return "STEP_GETTING_REMOTE_SERVICE";
            default:
                return "UNKNOWN";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzg(ConnectionResult connectionResult) {
        zzapr();
        zzbm(!connectionResult.hasResolution());
        this.f724tw.zzi(connectionResult);
        this.f724tw.f786uB.zzd(connectionResult);
    }

    @Override // com.google.android.gms.internal.zzpz
    public void begin() {
        this.f724tw.f790ux.clear();
        this.f715tI = false;
        this.f707tA = null;
        this.f709tC = 0;
        this.f714tH = 2;
        this.f716tJ = false;
        this.f718tL = false;
        HashMap map = new HashMap();
        boolean z = false;
        for (Api<?> api : this.f721tO.keySet()) {
            Api.zze zzeVar = this.f724tw.f787ui.get(api.zzans());
            int iIntValue = this.f721tO.get(api).intValue();
            boolean z2 = (api.zzanp().getPriority() == 1) | z;
            if (zzeVar.zzafk()) {
                this.f715tI = true;
                if (iIntValue < this.f714tH) {
                    this.f714tH = iIntValue;
                }
                if (iIntValue != 0) {
                    this.f712tF.add(api.zzans());
                }
            }
            map.put(zzeVar, new zza(this, api, iIntValue));
            z = z2;
        }
        if (z) {
            this.f715tI = false;
        }
        if (this.f715tI) {
            this.f720tN.zzc(Integer.valueOf(this.f724tw.f782th.getSessionId()));
            zze zzeVar2 = new zze();
            this.f713tG = (zzvu) this.f706si.zza(this.mContext, this.f724tw.f782th.getLooper(), this.f720tN, this.f720tN.zzasp(), zzeVar2, zzeVar2);
        }
        this.f710tD = this.f724tw.f787ui.size();
        this.f722tP.add(zzqb.zzaqc().submit(new zzb(map)));
    }

    @Override // com.google.android.gms.internal.zzpz
    public void connect() {
    }

    @Override // com.google.android.gms.internal.zzpz
    public boolean disconnect() {
        zzapr();
        zzbm(true);
        this.f724tw.zzi(null);
        return true;
    }

    @Override // com.google.android.gms.internal.zzpz
    public void onConnected(Bundle bundle) {
        if (zzfi(1)) {
            if (bundle != null) {
                this.f711tE.putAll(bundle);
            }
            if (zzapm()) {
                zzapp();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzpz
    public void onConnectionSuspended(int i) {
        zzg(new ConnectionResult(8, null));
    }

    @Override // com.google.android.gms.internal.zzpz
    public void zza(ConnectionResult connectionResult, Api<?> api, int i) {
        if (zzfi(1)) {
            zzb(connectionResult, api, i);
            if (zzapm()) {
                zzapp();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzpz
    public <A extends Api.zzb, R extends Result, T extends zzpm.zza<R, A>> T zzc(T t) {
        this.f724tw.f782th.f753uc.add(t);
        return t;
    }

    @Override // com.google.android.gms.internal.zzpz
    public <A extends Api.zzb, T extends zzpm.zza<? extends Result, A>> T zzd(T t) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }
}
