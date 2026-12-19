package com.google.android.gms.gcm;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.CallSuper;
import android.support.v4.app.NotificationCompat;
import android.util.Log;
import com.google.android.gms.common.internal.zzab;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class Task implements Parcelable {
    public static final int EXTRAS_LIMIT_BYTES = 10240;
    public static final int NETWORK_STATE_ANY = 2;
    public static final int NETWORK_STATE_CONNECTED = 0;
    public static final int NETWORK_STATE_UNMETERED = 1;
    protected static final long UNINITIALIZED = -1;

    /* JADX INFO: renamed from: ZH */
    private final String f623ZH;

    /* JADX INFO: renamed from: ZI */
    private final boolean f624ZI;

    /* JADX INFO: renamed from: ZJ */
    private final boolean f625ZJ;

    /* JADX INFO: renamed from: ZK */
    private final int f626ZK;

    /* JADX INFO: renamed from: ZL */
    private final boolean f627ZL;

    /* JADX INFO: renamed from: ZM */
    private final zzc f628ZM;
    private final Bundle mExtras;
    private final String mTag;

    public static abstract class Builder {

        /* JADX INFO: renamed from: ZN */
        protected zzc f629ZN = zzc.f631ZC;
        protected Bundle extras;
        protected String gcmTaskService;
        protected boolean isPersisted;
        protected int requiredNetworkState;
        protected boolean requiresCharging;
        protected String tag;
        protected boolean updateCurrent;

        public abstract Task build();

        @CallSuper
        protected void checkConditions() {
            zzab.zzb(this.gcmTaskService != null, "Must provide an endpoint for this task by calling setService(ComponentName).");
            GcmNetworkManager.zzjx(this.tag);
            Task.zza(this.f629ZN);
            if (this.isPersisted) {
                Task.zzaj(this.extras);
            }
        }

        public abstract Builder setExtras(Bundle bundle);

        public abstract Builder setPersisted(boolean z);

        public abstract Builder setRequiredNetwork(int i);

        public abstract Builder setRequiresCharging(boolean z);

        public abstract Builder setService(Class<? extends GcmTaskService> cls);

        public abstract Builder setTag(String str);

        public abstract Builder setUpdateCurrent(boolean z);
    }

    @Deprecated
    Task(Parcel parcel) {
        Log.e("Task", "Constructing a Task object using a parcel.");
        this.f623ZH = parcel.readString();
        this.mTag = parcel.readString();
        this.f624ZI = parcel.readInt() == 1;
        this.f625ZJ = parcel.readInt() == 1;
        this.f626ZK = 2;
        this.f627ZL = false;
        this.f628ZM = zzc.f631ZC;
        this.mExtras = null;
    }

    Task(Builder builder) {
        this.f623ZH = builder.gcmTaskService;
        this.mTag = builder.tag;
        this.f624ZI = builder.updateCurrent;
        this.f625ZJ = builder.isPersisted;
        this.f626ZK = builder.requiredNetworkState;
        this.f627ZL = builder.requiresCharging;
        this.mExtras = builder.extras;
        this.f628ZM = builder.f629ZN != null ? builder.f629ZN : zzc.f631ZC;
    }

    public static void zza(zzc zzcVar) {
        if (zzcVar != null) {
            int iZzblj = zzcVar.zzblj();
            if (iZzblj != 1 && iZzblj != 0) {
                throw new IllegalArgumentException(new StringBuilder(45).append("Must provide a valid RetryPolicy: ").append(iZzblj).toString());
            }
            int iZzblk = zzcVar.zzblk();
            int iZzbll = zzcVar.zzbll();
            if (iZzblj == 0 && iZzblk < 0) {
                throw new IllegalArgumentException(new StringBuilder(52).append("InitialBackoffSeconds can't be negative: ").append(iZzblk).toString());
            }
            if (iZzblj == 1 && iZzblk < 10) {
                throw new IllegalArgumentException("RETRY_POLICY_LINEAR must have an initial backoff at least 10 seconds.");
            }
            if (iZzbll < iZzblk) {
                throw new IllegalArgumentException(new StringBuilder(77).append("MaximumBackoffSeconds must be greater than InitialBackoffSeconds: ").append(zzcVar.zzbll()).toString());
            }
        }
    }

    private static boolean zzad(Object obj) {
        return (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof String) || (obj instanceof Boolean);
    }

    public static void zzaj(Bundle bundle) {
        if (bundle != null) {
            Parcel parcelObtain = Parcel.obtain();
            bundle.writeToParcel(parcelObtain, 0);
            int iDataSize = parcelObtain.dataSize();
            if (iDataSize > 10240) {
                parcelObtain.recycle();
                String strValueOf = String.valueOf("Extras exceeding maximum size(10240 bytes): ");
                throw new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf).length() + 11).append(strValueOf).append(iDataSize).toString());
            }
            parcelObtain.recycle();
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                if (!zzad(bundle.get(it.next()))) {
                    throw new IllegalArgumentException("Only the following extra parameter types are supported: Integer, Long, Double, String, and Boolean. ");
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public int getRequiredNetwork() {
        return this.f626ZK;
    }

    public boolean getRequiresCharging() {
        return this.f627ZL;
    }

    public String getServiceName() {
        return this.f623ZH;
    }

    public String getTag() {
        return this.mTag;
    }

    public boolean isPersisted() {
        return this.f625ZJ;
    }

    public boolean isUpdateCurrent() {
        return this.f624ZI;
    }

    public void toBundle(Bundle bundle) {
        bundle.putString("tag", this.mTag);
        bundle.putBoolean("update_current", this.f624ZI);
        bundle.putBoolean("persisted", this.f625ZJ);
        bundle.putString(NotificationCompat.CATEGORY_SERVICE, this.f623ZH);
        bundle.putInt("requiredNetwork", this.f626ZK);
        bundle.putBoolean("requiresCharging", this.f627ZL);
        bundle.putBundle("retryStrategy", this.f628ZM.zzai(new Bundle()));
        bundle.putBundle("extras", this.mExtras);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f623ZH);
        parcel.writeString(this.mTag);
        parcel.writeInt(this.f624ZI ? 1 : 0);
        parcel.writeInt(this.f625ZJ ? 1 : 0);
    }
}
