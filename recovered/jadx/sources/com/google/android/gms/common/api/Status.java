package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzaa;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements Result, ReflectedParcelable {
    private final PendingIntent mPendingIntent;
    private final int mVersionCode;

    /* JADX INFO: renamed from: ok */
    private final int f215ok;

    /* JADX INFO: renamed from: rc */
    private final String f216rc;

    /* JADX INFO: renamed from: sq */
    public static final Status f208sq = new Status(0);

    /* JADX INFO: renamed from: sr */
    public static final Status f209sr = new Status(14);

    /* JADX INFO: renamed from: ss */
    public static final Status f210ss = new Status(8);

    /* JADX INFO: renamed from: st */
    public static final Status f211st = new Status(15);

    /* JADX INFO: renamed from: su */
    public static final Status f212su = new Status(16);

    /* JADX INFO: renamed from: sv */
    public static final Status f213sv = new Status(17);

    /* JADX INFO: renamed from: sw */
    public static final Status f214sw = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new zzf();

    public Status(int i) {
        this(i, null);
    }

    Status(int i, int i2, String str, PendingIntent pendingIntent) {
        this.mVersionCode = i;
        this.f215ok = i2;
        this.f216rc = str;
        this.mPendingIntent = pendingIntent;
    }

    public Status(int i, String str) {
        this(1, i, str, null);
    }

    public Status(int i, String str, PendingIntent pendingIntent) {
        this(1, i, str, pendingIntent);
    }

    private String zzaom() {
        return this.f216rc != null ? this.f216rc : CommonStatusCodes.getStatusCodeString(this.f215ok);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.mVersionCode == status.mVersionCode && this.f215ok == status.f215ok && zzaa.equal(this.f216rc, status.f216rc) && zzaa.equal(this.mPendingIntent, status.mPendingIntent);
    }

    public PendingIntent getResolution() {
        return this.mPendingIntent;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this;
    }

    public int getStatusCode() {
        return this.f215ok;
    }

    @Nullable
    public String getStatusMessage() {
        return this.f216rc;
    }

    int getVersionCode() {
        return this.mVersionCode;
    }

    public boolean hasResolution() {
        return this.mPendingIntent != null;
    }

    public int hashCode() {
        return zzaa.hashCode(Integer.valueOf(this.mVersionCode), Integer.valueOf(this.f215ok), this.f216rc, this.mPendingIntent);
    }

    public boolean isCanceled() {
        return this.f215ok == 16;
    }

    public boolean isInterrupted() {
        return this.f215ok == 14;
    }

    public boolean isSuccess() {
        return this.f215ok <= 0;
    }

    public void startResolutionForResult(Activity activity, int i) throws IntentSender.SendIntentException {
        if (hasResolution()) {
            activity.startIntentSenderForResult(this.mPendingIntent.getIntentSender(), i, null, 0, 0, 0);
        }
    }

    public String toString() {
        return zzaa.zzx(this).zzg("statusCode", zzaom()).zzg("resolution", this.mPendingIntent).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzf.zza(this, parcel, i);
    }

    PendingIntent zzaol() {
        return this.mPendingIntent;
    }
}
