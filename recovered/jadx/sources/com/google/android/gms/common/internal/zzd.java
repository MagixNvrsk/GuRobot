package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.support.annotation.BinderThread;
import android.support.annotation.CallSuper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzd<T extends IInterface> {

    /* JADX INFO: renamed from: xE */
    public static final String[] f327xE = {"service_esmobile", "service_googleme"};
    private final Context mContext;
    final Handler mHandler;

    /* JADX INFO: renamed from: tz */
    private final com.google.android.gms.common.zzc f328tz;

    /* JADX INFO: renamed from: xA */
    private final zzc f329xA;

    /* JADX INFO: renamed from: xB */
    private final int f330xB;

    /* JADX INFO: renamed from: xC */
    private final String f331xC;

    /* JADX INFO: renamed from: xD */
    protected AtomicInteger f332xD;

    /* JADX INFO: renamed from: xm */
    private int f333xm;

    /* JADX INFO: renamed from: xn */
    private long f334xn;

    /* JADX INFO: renamed from: xo */
    private long f335xo;

    /* JADX INFO: renamed from: xp */
    private int f336xp;

    /* JADX INFO: renamed from: xq */
    private long f337xq;

    /* JADX INFO: renamed from: xr */
    private final zzm f338xr;

    /* JADX INFO: renamed from: xs */
    private final Object f339xs;

    /* JADX INFO: renamed from: xt */
    private zzu f340xt;

    /* JADX INFO: renamed from: xu */
    private zzf f341xu;

    /* JADX INFO: renamed from: xv */
    private T f342xv;

    /* JADX INFO: renamed from: xw */
    private final ArrayList<zze<?>> f343xw;

    /* JADX INFO: renamed from: xx */
    private zzh f344xx;

    /* JADX INFO: renamed from: xy */
    private int f345xy;

    /* JADX INFO: renamed from: xz */
    private final zzb f346xz;
    private final Looper zzahv;
    private final Object zzail;

    private abstract class zza extends zze<Boolean> {
        public final int statusCode;

        /* JADX INFO: renamed from: xF */
        public final Bundle f347xF;

        @BinderThread
        protected zza(int i, Bundle bundle) {
            super(true);
            this.statusCode = i;
            this.f347xF = bundle;
        }

        protected abstract boolean zzasd();

        @Override // com.google.android.gms.common.internal.zzd.zze
        protected void zzase() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.internal.zzd.zze
        /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
        public void zzv(Boolean bool) {
            if (bool == null) {
                zzd.this.zzb(1, null);
                return;
            }
            switch (this.statusCode) {
                case 0:
                    if (zzasd()) {
                        return;
                    }
                    zzd.this.zzb(1, null);
                    zzl(new ConnectionResult(8, null));
                    return;
                case 10:
                    zzd.this.zzb(1, null);
                    throw new IllegalStateException("A fatal developer error has occurred. Check the logs for further information.");
                default:
                    zzd.this.zzb(1, null);
                    zzl(new ConnectionResult(this.statusCode, this.f347xF != null ? (PendingIntent) this.f347xF.getParcelable("pendingIntent") : null));
                    return;
            }
        }

        protected abstract void zzl(ConnectionResult connectionResult);
    }

    public interface zzb {
        void onConnected(@Nullable Bundle bundle);

        void onConnectionSuspended(int i);
    }

    public interface zzc {
        void onConnectionFailed(@NonNull ConnectionResult connectionResult);
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.zzd$zzd, reason: collision with other inner class name */
    final class HandlerC1044zzd extends Handler {
        public HandlerC1044zzd(Looper looper) {
            super(looper);
        }

        private void zza(Message message) {
            zze zzeVar = (zze) message.obj;
            zzeVar.zzase();
            zzeVar.unregister();
        }

        private boolean zzb(Message message) {
            return message.what == 2 || message.what == 1 || message.what == 5;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (zzd.this.f332xD.get() != message.arg1) {
                if (zzb(message)) {
                    zza(message);
                    return;
                }
                return;
            }
            if ((message.what == 1 || message.what == 5) && !zzd.this.isConnecting()) {
                zza(message);
                return;
            }
            if (message.what == 3) {
                ConnectionResult connectionResult = new ConnectionResult(message.arg2, message.obj instanceof PendingIntent ? (PendingIntent) message.obj : null);
                zzd.this.f341xu.zzh(connectionResult);
                zzd.this.onConnectionFailed(connectionResult);
                return;
            }
            if (message.what == 4) {
                zzd.this.zzb(4, null);
                if (zzd.this.f346xz != null) {
                    zzd.this.f346xz.onConnectionSuspended(message.arg2);
                }
                zzd.this.onConnectionSuspended(message.arg2);
                zzd.this.zza(4, 1, (IInterface) null);
                return;
            }
            if (message.what == 2 && !zzd.this.isConnected()) {
                zza(message);
            } else if (zzb(message)) {
                ((zze) message.obj).zzasf();
            } else {
                Log.wtf("GmsClient", new StringBuilder(45).append("Don't know how to handle message: ").append(message.what).toString(), new Exception());
            }
        }
    }

    protected abstract class zze<TListener> {
        private TListener mListener;

        /* JADX INFO: renamed from: xH */
        private boolean f351xH = false;

        public zze(TListener tlistener) {
            this.mListener = tlistener;
        }

        public void unregister() {
            zzasg();
            synchronized (zzd.this.f343xw) {
                zzd.this.f343xw.remove(this);
            }
        }

        protected abstract void zzase();

        public void zzasf() {
            TListener tlistener;
            synchronized (this) {
                tlistener = this.mListener;
                if (this.f351xH) {
                    String strValueOf = String.valueOf(this);
                    Log.w("GmsClient", new StringBuilder(String.valueOf(strValueOf).length() + 47).append("Callback proxy ").append(strValueOf).append(" being reused. This is not safe.").toString());
                }
            }
            if (tlistener != null) {
                try {
                    zzv(tlistener);
                } catch (RuntimeException e) {
                    zzase();
                    throw e;
                }
            } else {
                zzase();
            }
            synchronized (this) {
                this.f351xH = true;
            }
            unregister();
        }

        public void zzasg() {
            synchronized (this) {
                this.mListener = null;
            }
        }

        protected abstract void zzv(TListener tlistener);
    }

    public interface zzf {
        void zzh(@NonNull ConnectionResult connectionResult);
    }

    public static final class zzg extends zzt.zza {

        /* JADX INFO: renamed from: xI */
        private zzd f352xI;

        /* JADX INFO: renamed from: xJ */
        private final int f353xJ;

        public zzg(@NonNull zzd zzdVar, int i) {
            this.f352xI = zzdVar;
            this.f353xJ = i;
        }

        private void zzash() {
            this.f352xI = null;
        }

        @Override // com.google.android.gms.common.internal.zzt
        @BinderThread
        public void zza(int i, @NonNull IBinder iBinder, @Nullable Bundle bundle) {
            zzab.zzb(this.f352xI, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f352xI.zza(i, iBinder, bundle, this.f353xJ);
            zzash();
        }

        @Override // com.google.android.gms.common.internal.zzt
        @BinderThread
        public void zzb(int i, @Nullable Bundle bundle) {
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        }
    }

    public final class zzh implements ServiceConnection {

        /* JADX INFO: renamed from: xJ */
        private final int f355xJ;

        public zzh(int i) {
            this.f355xJ = i;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            zzab.zzb(iBinder, "Expecting a valid IBinder");
            synchronized (zzd.this.f339xs) {
                zzd.this.f340xt = zzu.zza.zzdt(iBinder);
            }
            zzd.this.zza(0, (Bundle) null, this.f355xJ);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (zzd.this.f339xs) {
                zzd.this.f340xt = null;
            }
            zzd.this.mHandler.sendMessage(zzd.this.mHandler.obtainMessage(4, this.f355xJ, 1));
        }
    }

    protected class zzi implements zzf {
        public zzi() {
        }

        @Override // com.google.android.gms.common.internal.zzd.zzf
        public void zzh(@NonNull ConnectionResult connectionResult) {
            if (connectionResult.isSuccess()) {
                zzd.this.zza((zzq) null, zzd.this.zzasc());
            } else if (zzd.this.f329xA != null) {
                zzd.this.f329xA.onConnectionFailed(connectionResult);
            }
        }
    }

    protected final class zzj extends zza {

        /* JADX INFO: renamed from: xK */
        public final IBinder f358xK;

        @BinderThread
        public zzj(int i, IBinder iBinder, Bundle bundle) {
            super(i, bundle);
            this.f358xK = iBinder;
        }

        @Override // com.google.android.gms.common.internal.zzd.zza
        protected boolean zzasd() {
            try {
                String interfaceDescriptor = this.f358xK.getInterfaceDescriptor();
                if (!zzd.this.zzra().equals(interfaceDescriptor)) {
                    String strValueOf = String.valueOf(zzd.this.zzra());
                    Log.e("GmsClient", new StringBuilder(String.valueOf(strValueOf).length() + 34 + String.valueOf(interfaceDescriptor).length()).append("service descriptor mismatch: ").append(strValueOf).append(" vs. ").append(interfaceDescriptor).toString());
                    return false;
                }
                IInterface iInterfaceZzbb = zzd.this.zzbb(this.f358xK);
                if (iInterfaceZzbb == null || !zzd.this.zza(2, 3, iInterfaceZzbb)) {
                    return false;
                }
                Bundle bundleZzamh = zzd.this.zzamh();
                if (zzd.this.f346xz != null) {
                    zzd.this.f346xz.onConnected(bundleZzamh);
                }
                return true;
            } catch (RemoteException e) {
                Log.w("GmsClient", "service probably died");
                return false;
            }
        }

        @Override // com.google.android.gms.common.internal.zzd.zza
        protected void zzl(ConnectionResult connectionResult) {
            if (zzd.this.f329xA != null) {
                zzd.this.f329xA.onConnectionFailed(connectionResult);
            }
            zzd.this.onConnectionFailed(connectionResult);
        }
    }

    protected final class zzk extends zza {
        @BinderThread
        public zzk(int i, @Nullable Bundle bundle) {
            super(i, bundle);
        }

        @Override // com.google.android.gms.common.internal.zzd.zza
        protected boolean zzasd() {
            zzd.this.f341xu.zzh(ConnectionResult.f161rb);
            return true;
        }

        @Override // com.google.android.gms.common.internal.zzd.zza
        protected void zzl(ConnectionResult connectionResult) {
            zzd.this.f341xu.zzh(connectionResult);
            zzd.this.onConnectionFailed(connectionResult);
        }
    }

    protected zzd(Context context, Looper looper, int i, zzb zzbVar, zzc zzcVar, String str) {
        this(context, looper, zzm.zzce(context), com.google.android.gms.common.zzc.zzang(), i, (zzb) zzab.zzy(zzbVar), (zzc) zzab.zzy(zzcVar), str);
    }

    protected zzd(Context context, Looper looper, zzm zzmVar, com.google.android.gms.common.zzc zzcVar, int i, zzb zzbVar, zzc zzcVar2, String str) {
        this.zzail = new Object();
        this.f339xs = new Object();
        this.f343xw = new ArrayList<>();
        this.f345xy = 1;
        this.f332xD = new AtomicInteger(0);
        this.mContext = (Context) zzab.zzb(context, "Context must not be null");
        this.zzahv = (Looper) zzab.zzb(looper, "Looper must not be null");
        this.f338xr = (zzm) zzab.zzb(zzmVar, "Supervisor must not be null");
        this.f328tz = (com.google.android.gms.common.zzc) zzab.zzb(zzcVar, "API availability must not be null");
        this.mHandler = new HandlerC1044zzd(looper);
        this.f330xB = i;
        this.f346xz = zzbVar;
        this.f329xA = zzcVar2;
        this.f331xC = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean zza(int i, int i2, T t) {
        boolean z;
        synchronized (this.zzail) {
            if (this.f345xy != i) {
                z = false;
            } else {
                zzb(i2, t);
                z = true;
            }
        }
        return z;
    }

    private void zzarv() {
        if (this.f344xx != null) {
            String strValueOf = String.valueOf(zzqz());
            String strValueOf2 = String.valueOf(zzart());
            Log.e("GmsClient", new StringBuilder(String.valueOf(strValueOf).length() + 70 + String.valueOf(strValueOf2).length()).append("Calling connect() while still connected, missing disconnect() for ").append(strValueOf).append(" on ").append(strValueOf2).toString());
            this.f338xr.zzb(zzqz(), zzart(), this.f344xx, zzaru());
            this.f332xD.incrementAndGet();
        }
        this.f344xx = new zzh(this.f332xD.get());
        if (this.f338xr.zza(zzqz(), zzart(), this.f344xx, zzaru())) {
            return;
        }
        String strValueOf3 = String.valueOf(zzqz());
        String strValueOf4 = String.valueOf(zzart());
        Log.e("GmsClient", new StringBuilder(String.valueOf(strValueOf3).length() + 34 + String.valueOf(strValueOf4).length()).append("unable to connect to service: ").append(strValueOf3).append(" on ").append(strValueOf4).toString());
        zza(16, (Bundle) null, this.f332xD.get());
    }

    private void zzarw() {
        if (this.f344xx != null) {
            this.f338xr.zzb(zzqz(), zzart(), this.f344xx, zzaru());
            this.f344xx = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzb(int i, T t) {
        zzab.zzbo((i == 3) == (t != null));
        synchronized (this.zzail) {
            this.f345xy = i;
            this.f342xv = t;
            zzc(i, t);
            switch (i) {
                case 1:
                    zzarw();
                    break;
                case 2:
                    zzarv();
                    break;
                case 3:
                    zza(t);
                    break;
            }
        }
    }

    public void disconnect() {
        this.f332xD.incrementAndGet();
        synchronized (this.f343xw) {
            int size = this.f343xw.size();
            for (int i = 0; i < size; i++) {
                this.f343xw.get(i).zzasg();
            }
            this.f343xw.clear();
        }
        synchronized (this.f339xs) {
            this.f340xt = null;
        }
        zzb(1, null);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i;
        T t;
        synchronized (this.zzail) {
            i = this.f345xy;
            t = this.f342xv;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        switch (i) {
            case 1:
                printWriter.print("DISCONNECTED");
                break;
            case 2:
                printWriter.print("CONNECTING");
                break;
            case 3:
                printWriter.print("CONNECTED");
                break;
            case 4:
                printWriter.print("DISCONNECTING");
                break;
            default:
                printWriter.print("UNKNOWN");
                break;
        }
        printWriter.append(" mService=");
        if (t == null) {
            printWriter.println("null");
        } else {
            printWriter.append((CharSequence) zzra()).append("@").println(Integer.toHexString(System.identityHashCode(t.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.f335xo > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j = this.f335xo;
            String strValueOf = String.valueOf(simpleDateFormat.format(new Date(this.f335xo)));
            printWriterAppend.println(new StringBuilder(String.valueOf(strValueOf).length() + 21).append(j).append(" ").append(strValueOf).toString());
        }
        if (this.f334xn > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            switch (this.f333xm) {
                case 1:
                    printWriter.append("CAUSE_SERVICE_DISCONNECTED");
                    break;
                case 2:
                    printWriter.append("CAUSE_NETWORK_LOST");
                    break;
                default:
                    printWriter.append((CharSequence) String.valueOf(this.f333xm));
                    break;
            }
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j2 = this.f334xn;
            String strValueOf2 = String.valueOf(simpleDateFormat.format(new Date(this.f334xn)));
            printWriterAppend2.println(new StringBuilder(String.valueOf(strValueOf2).length() + 21).append(j2).append(" ").append(strValueOf2).toString());
        }
        if (this.f337xq > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) CommonStatusCodes.getStatusCodeString(this.f336xp));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j3 = this.f337xq;
            String strValueOf3 = String.valueOf(simpleDateFormat.format(new Date(this.f337xq)));
            printWriterAppend3.println(new StringBuilder(String.valueOf(strValueOf3).length() + 21).append(j3).append(" ").append(strValueOf3).toString());
        }
    }

    public Account getAccount() {
        return null;
    }

    public final Context getContext() {
        return this.mContext;
    }

    public final Looper getLooper() {
        return this.zzahv;
    }

    public boolean isConnected() {
        boolean z;
        synchronized (this.zzail) {
            z = this.f345xy == 3;
        }
        return z;
    }

    public boolean isConnecting() {
        boolean z;
        synchronized (this.zzail) {
            z = this.f345xy == 2;
        }
        return z;
    }

    @CallSuper
    protected void onConnectionFailed(ConnectionResult connectionResult) {
        this.f336xp = connectionResult.getErrorCode();
        this.f337xq = System.currentTimeMillis();
    }

    @CallSuper
    protected void onConnectionSuspended(int i) {
        this.f333xm = i;
        this.f334xn = System.currentTimeMillis();
    }

    protected void zza(int i, @Nullable Bundle bundle, int i2) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(5, i2, -1, new zzk(i, bundle)));
    }

    @BinderThread
    protected void zza(int i, IBinder iBinder, Bundle bundle, int i2) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, i2, -1, new zzj(i, iBinder, bundle)));
    }

    @CallSuper
    protected void zza(@NonNull T t) {
        this.f335xo = System.currentTimeMillis();
    }

    public void zza(@NonNull zzf zzfVar) {
        this.f341xu = (zzf) zzab.zzb(zzfVar, "Connection progress callbacks cannot be null.");
        zzb(2, null);
    }

    public void zza(zzf zzfVar, ConnectionResult connectionResult) {
        this.f341xu = (zzf) zzab.zzb(zzfVar, "Connection progress callbacks cannot be null.");
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3, this.f332xD.get(), connectionResult.getErrorCode(), connectionResult.getResolution()));
    }

    @WorkerThread
    public void zza(zzq zzqVar, Set<Scope> set) {
        try {
            GetServiceRequest getServiceRequestZzn = new GetServiceRequest(this.f330xB).zzhl(this.mContext.getPackageName()).zzn(zzaeu());
            if (set != null) {
                getServiceRequestZzn.zzf(set);
            }
            if (zzafk()) {
                getServiceRequestZzn.zzd(zzary()).zzb(zzqVar);
            } else if (zzasb()) {
                getServiceRequestZzn.zzd(getAccount());
            }
            synchronized (this.f339xs) {
                try {
                    if (this.f340xt != null) {
                        this.f340xt.zza(new zzg(this, this.f332xD.get()), getServiceRequestZzn);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "service died");
            zzgc(1);
        } catch (RemoteException e2) {
            Log.w("GmsClient", "Remote exception occurred", e2);
        }
    }

    protected Bundle zzaeu() {
        return new Bundle();
    }

    public boolean zzafk() {
        return false;
    }

    public boolean zzafz() {
        return false;
    }

    public Intent zzaga() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public Bundle zzamh() {
        return null;
    }

    public boolean zzanu() {
        return true;
    }

    @Nullable
    public IBinder zzanv() {
        IBinder iBinderAsBinder;
        synchronized (this.f339xs) {
            iBinderAsBinder = this.f340xt == null ? null : this.f340xt.asBinder();
        }
        return iBinderAsBinder;
    }

    protected String zzart() {
        return "com.google.android.gms";
    }

    @Nullable
    protected final String zzaru() {
        return this.f331xC == null ? this.mContext.getClass().getName() : this.f331xC;
    }

    public void zzarx() {
        int iIsGooglePlayServicesAvailable = this.f328tz.isGooglePlayServicesAvailable(this.mContext);
        if (iIsGooglePlayServicesAvailable == 0) {
            zza(new zzi());
            return;
        }
        zzb(1, null);
        this.f341xu = new zzi();
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3, this.f332xD.get(), iIsGooglePlayServicesAvailable));
    }

    public final Account zzary() {
        return getAccount() != null ? getAccount() : new Account("<<default account>>", "com.google");
    }

    protected final void zzarz() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public final T zzasa() throws DeadObjectException {
        T t;
        synchronized (this.zzail) {
            if (this.f345xy == 4) {
                throw new DeadObjectException();
            }
            zzarz();
            zzab.zza(this.f342xv != null, "Client is connected but service is null");
            t = this.f342xv;
        }
        return t;
    }

    public boolean zzasb() {
        return false;
    }

    protected Set<Scope> zzasc() {
        return Collections.EMPTY_SET;
    }

    @Nullable
    protected abstract T zzbb(IBinder iBinder);

    void zzc(int i, T t) {
    }

    public void zzgc(int i) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(4, this.f332xD.get(), i));
    }

    @NonNull
    protected abstract String zzqz();

    @NonNull
    protected abstract String zzra();
}
