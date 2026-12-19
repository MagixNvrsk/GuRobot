package com.google.firebase;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzab;
import com.google.android.gms.common.internal.zzai;
import com.google.android.gms.common.util.zzw;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseOptions {
    private final String aMG;
    private final String aMH;

    /* JADX INFO: renamed from: gp */
    private final String f967gp;

    /* JADX INFO: renamed from: ve */
    private final String f968ve;

    /* JADX INFO: renamed from: vh */
    private final String f969vh;

    /* JADX INFO: renamed from: vi */
    private final String f970vi;

    public static final class Builder {
        private String aMG;
        private String aMH;

        /* JADX INFO: renamed from: gp */
        private String f971gp;

        /* JADX INFO: renamed from: ve */
        private String f972ve;

        /* JADX INFO: renamed from: vh */
        private String f973vh;

        /* JADX INFO: renamed from: vi */
        private String f974vi;

        public Builder() {
        }

        public Builder(FirebaseOptions firebaseOptions) {
            this.f971gp = firebaseOptions.f967gp;
            this.f972ve = firebaseOptions.f968ve;
            this.aMG = firebaseOptions.aMG;
            this.aMH = firebaseOptions.aMH;
            this.f973vh = firebaseOptions.f969vh;
            this.f974vi = firebaseOptions.f970vi;
        }

        public FirebaseOptions build() {
            return new FirebaseOptions(this.f971gp, this.f972ve, this.aMG, this.aMH, this.f973vh, this.f974vi);
        }

        public Builder setApiKey(@NonNull String str) {
            this.f972ve = zzab.zzh(str, "ApiKey must be set.");
            return this;
        }

        public Builder setApplicationId(@NonNull String str) {
            this.f971gp = zzab.zzh(str, "ApplicationId must be set.");
            return this;
        }

        public Builder setDatabaseUrl(@Nullable String str) {
            this.aMG = str;
            return this;
        }

        public Builder setGcmSenderId(@Nullable String str) {
            this.f973vh = str;
            return this;
        }

        public Builder setStorageBucket(@Nullable String str) {
            this.f974vi = str;
            return this;
        }
    }

    private FirebaseOptions(@NonNull String str, @NonNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        zzab.zza(!zzw.zzib(str), "ApplicationId must be set.");
        this.f967gp = str;
        this.f968ve = str2;
        this.aMG = str3;
        this.aMH = str4;
        this.f969vh = str5;
        this.f970vi = str6;
    }

    public static FirebaseOptions fromResource(Context context) {
        zzai zzaiVar = new zzai(context);
        String string = zzaiVar.getString("google_app_id");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return new FirebaseOptions(string, zzaiVar.getString("google_api_key"), zzaiVar.getString("firebase_database_url"), zzaiVar.getString("ga_trackingId"), zzaiVar.getString("gcm_defaultSenderId"), zzaiVar.getString("google_storage_bucket"));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FirebaseOptions)) {
            return false;
        }
        FirebaseOptions firebaseOptions = (FirebaseOptions) obj;
        return zzaa.equal(this.f967gp, firebaseOptions.f967gp) && zzaa.equal(this.f968ve, firebaseOptions.f968ve) && zzaa.equal(this.aMG, firebaseOptions.aMG) && zzaa.equal(this.aMH, firebaseOptions.aMH) && zzaa.equal(this.f969vh, firebaseOptions.f969vh) && zzaa.equal(this.f970vi, firebaseOptions.f970vi);
    }

    public String getApiKey() {
        return this.f968ve;
    }

    public String getApplicationId() {
        return this.f967gp;
    }

    public String getDatabaseUrl() {
        return this.aMG;
    }

    public String getGcmSenderId() {
        return this.f969vh;
    }

    public String getStorageBucket() {
        return this.f970vi;
    }

    public int hashCode() {
        return zzaa.hashCode(this.f967gp, this.f968ve, this.aMG, this.aMH, this.f969vh, this.f970vi);
    }

    public String toString() {
        return zzaa.zzx(this).zzg("applicationId", this.f967gp).zzg("apiKey", this.f968ve).zzg("databaseUrl", this.aMG).zzg("gcmSenderId", this.f969vh).zzg("storageBucket", this.f970vi).toString();
    }
}
