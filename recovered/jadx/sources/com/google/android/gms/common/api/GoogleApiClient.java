package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.FragmentActivity;
import android.support.v4.util.ArrayMap;
import android.view.View;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.internal.zzab;
import com.google.android.gms.common.internal.zzah;
import com.google.android.gms.common.internal.zzg;
import com.google.android.gms.internal.zzpk;
import com.google.android.gms.internal.zzpm;
import com.google.android.gms.internal.zzpp;
import com.google.android.gms.internal.zzpy;
import com.google.android.gms.internal.zzqi;
import com.google.android.gms.internal.zzqn;
import com.google.android.gms.internal.zzqt;
import com.google.android.gms.internal.zzqx;
import com.google.android.gms.internal.zzvt;
import com.google.android.gms.internal.zzvu;
import com.google.android.gms.internal.zzvv;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class GoogleApiClient {
    public static final int SIGN_IN_MODE_OPTIONAL = 2;
    public static final int SIGN_IN_MODE_REQUIRED = 1;

    /* JADX INFO: renamed from: rW */
    private static final Set<GoogleApiClient> f187rW = Collections.newSetFromMap(new WeakHashMap());

    public static final class Builder {

        /* JADX INFO: renamed from: aL */
        private Account f188aL;

        /* JADX INFO: renamed from: bX */
        private String f189bX;
        private final Context mContext;

        /* JADX INFO: renamed from: rX */
        private final Set<Scope> f190rX;

        /* JADX INFO: renamed from: rY */
        private final Set<Scope> f191rY;

        /* JADX INFO: renamed from: rZ */
        private int f192rZ;

        /* JADX INFO: renamed from: sa */
        private View f193sa;

        /* JADX INFO: renamed from: sb */
        private String f194sb;

        /* JADX INFO: renamed from: sc */
        private final Map<Api<?>, zzg.zza> f195sc;

        /* JADX INFO: renamed from: sd */
        private final Map<Api<?>, Api.ApiOptions> f196sd;

        /* JADX INFO: renamed from: se */
        private zzqi f197se;

        /* JADX INFO: renamed from: sf */
        private int f198sf;

        /* JADX INFO: renamed from: sg */
        private OnConnectionFailedListener f199sg;

        /* JADX INFO: renamed from: sh */
        private GoogleApiAvailability f200sh;

        /* JADX INFO: renamed from: si */
        private Api.zza<? extends zzvu, zzvv> f201si;

        /* JADX INFO: renamed from: sj */
        private final ArrayList<ConnectionCallbacks> f202sj;

        /* JADX INFO: renamed from: sk */
        private final ArrayList<OnConnectionFailedListener> f203sk;
        private Looper zzahv;

        public Builder(@NonNull Context context) {
            this.f190rX = new HashSet();
            this.f191rY = new HashSet();
            this.f195sc = new ArrayMap();
            this.f196sd = new ArrayMap();
            this.f198sf = -1;
            this.f200sh = GoogleApiAvailability.getInstance();
            this.f201si = zzvt.f935bK;
            this.f202sj = new ArrayList<>();
            this.f203sk = new ArrayList<>();
            this.mContext = context;
            this.zzahv = context.getMainLooper();
            this.f189bX = context.getPackageName();
            this.f194sb = context.getClass().getName();
        }

        public Builder(@NonNull Context context, @NonNull ConnectionCallbacks connectionCallbacks, @NonNull OnConnectionFailedListener onConnectionFailedListener) {
            this(context);
            zzab.zzb(connectionCallbacks, "Must provide a connected listener");
            this.f202sj.add(connectionCallbacks);
            zzab.zzb(onConnectionFailedListener, "Must provide a connection failed listener");
            this.f203sk.add(onConnectionFailedListener);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static <C extends Api.zze, O> C zza(Api.zza<C, O> zzaVar, Object obj, Context context, Looper looper, zzg zzgVar, ConnectionCallbacks connectionCallbacks, OnConnectionFailedListener onConnectionFailedListener) {
            return (C) zzaVar.zza(context, looper, zzgVar, obj, connectionCallbacks, onConnectionFailedListener);
        }

        private Builder zza(@NonNull zzqi zzqiVar, int i, @Nullable OnConnectionFailedListener onConnectionFailedListener) {
            zzab.zzb(i >= 0, "clientId must be non-negative");
            this.f198sf = i;
            this.f199sg = onConnectionFailedListener;
            this.f197se = zzqiVar;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static <C extends Api.zzg, O> zzah zza(Api.zzh<C, O> zzhVar, Object obj, Context context, Looper looper, zzg zzgVar, ConnectionCallbacks connectionCallbacks, OnConnectionFailedListener onConnectionFailedListener) {
            return new zzah(context, looper, zzhVar.zzanw(), connectionCallbacks, onConnectionFailedListener, zzgVar, zzhVar.zzr(obj));
        }

        private <O extends Api.ApiOptions> void zza(Api<O> api, O o, int i, Scope... scopeArr) {
            boolean z = true;
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalArgumentException(new StringBuilder(90).append("Invalid resolution mode: '").append(i).append("', use a constant from GoogleApiClient.ResolutionMode").toString());
                }
                z = false;
            }
            HashSet hashSet = new HashSet(api.zzanp().zzp(o));
            for (Scope scope : scopeArr) {
                hashSet.add(scope);
            }
            this.f195sc.put(api, new zzg.zza(hashSet, z));
        }

        private GoogleApiClient zzaoi() {
            Api.zze zzeVarZza;
            Api<?> api;
            zzg zzgVarZzaoh = zzaoh();
            Api<?> api2 = null;
            Map<Api<?>, zzg.zza> mapZzasl = zzgVarZzaoh.zzasl();
            ArrayMap arrayMap = new ArrayMap();
            ArrayMap arrayMap2 = new ArrayMap();
            ArrayList arrayList = new ArrayList();
            Api<?> api3 = null;
            for (Api<?> api4 : this.f196sd.keySet()) {
                Api.ApiOptions apiOptions = this.f196sd.get(api4);
                int i = mapZzasl.get(api4) != null ? mapZzasl.get(api4).f394yn ? 1 : 2 : 0;
                arrayMap.put(api4, Integer.valueOf(i));
                zzpp zzppVar = new zzpp(api4, i);
                arrayList.add(zzppVar);
                if (api4.zzant()) {
                    Api.zzh<?, O> zzhVarZzanr = api4.zzanr();
                    Api<?> api5 = zzhVarZzanr.getPriority() == 1 ? api4 : api3;
                    zzeVarZza = zza(zzhVarZzanr, apiOptions, this.mContext, this.zzahv, zzgVarZzaoh, zzppVar, zzppVar);
                    api = api5;
                } else {
                    Api.zza<?, O> zzaVarZzanq = api4.zzanq();
                    Api<?> api6 = zzaVarZzanq.getPriority() == 1 ? api4 : api3;
                    zzeVarZza = zza((Api.zza<Api.zze, O>) zzaVarZzanq, (Object) apiOptions, this.mContext, this.zzahv, zzgVarZzaoh, (ConnectionCallbacks) zzppVar, (OnConnectionFailedListener) zzppVar);
                    api = api6;
                }
                arrayMap2.put(api4.zzans(), zzeVarZza);
                if (!zzeVarZza.zzafz()) {
                    api4 = api2;
                } else if (api2 != null) {
                    String strValueOf = String.valueOf(api4.getName());
                    String strValueOf2 = String.valueOf(api2.getName());
                    throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 21 + String.valueOf(strValueOf2).length()).append(strValueOf).append(" cannot be used with ").append(strValueOf2).toString());
                }
                api3 = api;
                api2 = api4;
            }
            if (api2 != null) {
                if (api3 != null) {
                    String strValueOf3 = String.valueOf(api2.getName());
                    String strValueOf4 = String.valueOf(api3.getName());
                    throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf3).length() + 21 + String.valueOf(strValueOf4).length()).append(strValueOf3).append(" cannot be used with ").append(strValueOf4).toString());
                }
                zzab.zza(this.f188aL == null, "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead", api2.getName());
                zzab.zza(this.f190rX.equals(this.f191rY), "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", api2.getName());
            }
            return new zzpy(this.mContext, new ReentrantLock(), this.zzahv, zzgVarZzaoh, this.f200sh, this.f201si, arrayMap, this.f202sj, this.f203sk, arrayMap2, this.f198sf, zzpy.zza(arrayMap2.values(), true), arrayList);
        }

        private void zzf(GoogleApiClient googleApiClient) {
            zzpk.zza(this.f197se).zza(this.f198sf, googleApiClient, this.f199sg);
        }

        public Builder addApi(@NonNull Api<? extends Api.ApiOptions.NotRequiredOptions> api) {
            zzab.zzb(api, "Api must not be null");
            this.f196sd.put(api, null);
            List<Scope> listZzp = api.zzanp().zzp(null);
            this.f191rY.addAll(listZzp);
            this.f190rX.addAll(listZzp);
            return this;
        }

        public <O extends Api.ApiOptions.HasOptions> Builder addApi(@NonNull Api<O> api, @NonNull O o) {
            zzab.zzb(api, "Api must not be null");
            zzab.zzb(o, "Null options are not permitted for this Api");
            this.f196sd.put(api, o);
            List<Scope> listZzp = api.zzanp().zzp(o);
            this.f191rY.addAll(listZzp);
            this.f190rX.addAll(listZzp);
            return this;
        }

        public <O extends Api.ApiOptions.HasOptions> Builder addApiIfAvailable(@NonNull Api<O> api, @NonNull O o, Scope... scopeArr) {
            zzab.zzb(api, "Api must not be null");
            zzab.zzb(o, "Null options are not permitted for this Api");
            this.f196sd.put(api, o);
            zza(api, o, 1, scopeArr);
            return this;
        }

        public Builder addApiIfAvailable(@NonNull Api<? extends Api.ApiOptions.NotRequiredOptions> api, Scope... scopeArr) {
            zzab.zzb(api, "Api must not be null");
            this.f196sd.put(api, null);
            zza(api, null, 1, scopeArr);
            return this;
        }

        public Builder addConnectionCallbacks(@NonNull ConnectionCallbacks connectionCallbacks) {
            zzab.zzb(connectionCallbacks, "Listener must not be null");
            this.f202sj.add(connectionCallbacks);
            return this;
        }

        public Builder addOnConnectionFailedListener(@NonNull OnConnectionFailedListener onConnectionFailedListener) {
            zzab.zzb(onConnectionFailedListener, "Listener must not be null");
            this.f203sk.add(onConnectionFailedListener);
            return this;
        }

        public Builder addScope(@NonNull Scope scope) {
            zzab.zzb(scope, "Scope must not be null");
            this.f190rX.add(scope);
            return this;
        }

        public GoogleApiClient build() {
            zzab.zzb(!this.f196sd.isEmpty(), "must call addApi() to add at least one API");
            GoogleApiClient googleApiClientZzaoi = zzaoi();
            synchronized (GoogleApiClient.f187rW) {
                GoogleApiClient.f187rW.add(googleApiClientZzaoi);
            }
            if (this.f198sf >= 0) {
                zzf(googleApiClientZzaoi);
            }
            return googleApiClientZzaoi;
        }

        public Builder enableAutoManage(@NonNull FragmentActivity fragmentActivity, int i, @Nullable OnConnectionFailedListener onConnectionFailedListener) {
            return zza(new zzqi(fragmentActivity), i, onConnectionFailedListener);
        }

        public Builder enableAutoManage(@NonNull FragmentActivity fragmentActivity, @Nullable OnConnectionFailedListener onConnectionFailedListener) {
            return enableAutoManage(fragmentActivity, 0, onConnectionFailedListener);
        }

        public Builder setAccountName(String str) {
            this.f188aL = str == null ? null : new Account(str, "com.google");
            return this;
        }

        public Builder setGravityForPopups(int i) {
            this.f192rZ = i;
            return this;
        }

        public Builder setHandler(@NonNull Handler handler) {
            zzab.zzb(handler, "Handler must not be null");
            this.zzahv = handler.getLooper();
            return this;
        }

        public Builder setViewForPopups(@NonNull View view) {
            zzab.zzb(view, "View must not be null");
            this.f193sa = view;
            return this;
        }

        public Builder useDefaultAccount() {
            return setAccountName("<<default account>>");
        }

        public zzg zzaoh() {
            zzvv zzvvVar = zzvv.atR;
            if (this.f196sd.containsKey(zzvt.API)) {
                zzvvVar = (zzvv) this.f196sd.get(zzvt.API);
            }
            return new zzg(this.f188aL, this.f190rX, this.f195sc, this.f192rZ, this.f193sa, this.f189bX, this.f194sb, zzvvVar);
        }
    }

    public interface ConnectionCallbacks {
        public static final int CAUSE_NETWORK_LOST = 2;
        public static final int CAUSE_SERVICE_DISCONNECTED = 1;

        void onConnected(@Nullable Bundle bundle);

        void onConnectionSuspended(int i);
    }

    public interface OnConnectionFailedListener {
        void onConnectionFailed(@NonNull ConnectionResult connectionResult);
    }

    public static void dumpAll(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        synchronized (f187rW) {
            String strConcat = String.valueOf(str).concat("  ");
            int i = 0;
            for (GoogleApiClient googleApiClient : f187rW) {
                printWriter.append((CharSequence) str).append("GoogleApiClient#").println(i);
                googleApiClient.dump(strConcat, fileDescriptor, printWriter, strArr);
                i++;
            }
        }
    }

    public static Set<GoogleApiClient> zzaoe() {
        Set<GoogleApiClient> set;
        synchronized (f187rW) {
            set = f187rW;
        }
        return set;
    }

    public abstract ConnectionResult blockingConnect();

    public abstract ConnectionResult blockingConnect(long j, @NonNull TimeUnit timeUnit);

    public abstract PendingResult<Status> clearDefaultAccountAndReconnect();

    public abstract void connect();

    public void connect(int i) {
        throw new UnsupportedOperationException();
    }

    public abstract void disconnect();

    public abstract void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    @NonNull
    public abstract ConnectionResult getConnectionResult(@NonNull Api<?> api);

    public Context getContext() {
        throw new UnsupportedOperationException();
    }

    public Looper getLooper() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean hasConnectedApi(@NonNull Api<?> api);

    public abstract boolean isConnected();

    public abstract boolean isConnecting();

    public abstract boolean isConnectionCallbacksRegistered(@NonNull ConnectionCallbacks connectionCallbacks);

    public abstract boolean isConnectionFailedListenerRegistered(@NonNull OnConnectionFailedListener onConnectionFailedListener);

    public abstract void reconnect();

    public abstract void registerConnectionCallbacks(@NonNull ConnectionCallbacks connectionCallbacks);

    public abstract void registerConnectionFailedListener(@NonNull OnConnectionFailedListener onConnectionFailedListener);

    public abstract void stopAutoManage(@NonNull FragmentActivity fragmentActivity);

    public abstract void unregisterConnectionCallbacks(@NonNull ConnectionCallbacks connectionCallbacks);

    public abstract void unregisterConnectionFailedListener(@NonNull OnConnectionFailedListener onConnectionFailedListener);

    @NonNull
    public <C extends Api.zze> C zza(@NonNull Api.zzc<C> zzcVar) {
        throw new UnsupportedOperationException();
    }

    public void zza(zzqx zzqxVar) {
        throw new UnsupportedOperationException();
    }

    public boolean zza(@NonNull Api<?> api) {
        throw new UnsupportedOperationException();
    }

    public boolean zza(zzqt zzqtVar) {
        throw new UnsupportedOperationException();
    }

    public void zzaof() {
        throw new UnsupportedOperationException();
    }

    public void zzb(zzqx zzqxVar) {
        throw new UnsupportedOperationException();
    }

    public <A extends Api.zzb, R extends Result, T extends zzpm.zza<R, A>> T zzc(@NonNull T t) {
        throw new UnsupportedOperationException();
    }

    public <A extends Api.zzb, T extends zzpm.zza<? extends Result, A>> T zzd(@NonNull T t) {
        throw new UnsupportedOperationException();
    }

    public <L> zzqn<L> zzs(@NonNull L l) {
        throw new UnsupportedOperationException();
    }
}
