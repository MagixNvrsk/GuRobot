package com.google.firebase.auth;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class UserProfileChangeRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<UserProfileChangeRequest> CREATOR = new zza();

    /* JADX INFO: renamed from: JF */
    private String f976JF;
    private boolean aNe;
    private boolean aNf;
    private Uri aNg;

    /* JADX INFO: renamed from: dC */
    private String f977dC;
    public final int mVersionCode;

    public static class Builder {
        private boolean aNe;
        private boolean aNf;
        private Uri aNg;

        /* JADX INFO: renamed from: dC */
        private String f978dC;

        public UserProfileChangeRequest build() {
            return new UserProfileChangeRequest(1, this.f978dC, this.aNg == null ? null : this.aNg.toString(), this.aNe, this.aNf);
        }

        public Builder setDisplayName(@Nullable String str) {
            if (str == null) {
                this.aNe = true;
            } else {
                this.f978dC = str;
            }
            return this;
        }

        public Builder setPhotoUri(@Nullable Uri uri) {
            if (uri == null) {
                this.aNf = true;
            } else {
                this.aNg = uri;
            }
            return this;
        }
    }

    UserProfileChangeRequest(int i, String str, String str2, boolean z, boolean z2) {
        this.mVersionCode = i;
        this.f977dC = str;
        this.f976JF = str2;
        this.aNe = z;
        this.aNf = z2;
        this.aNg = TextUtils.isEmpty(str2) ? null : Uri.parse(str2);
    }

    @Nullable
    public String getDisplayName() {
        return this.f977dC;
    }

    @Nullable
    public Uri getPhotoUri() {
        return this.aNg;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }

    public String zzckv() {
        return this.f976JF;
    }

    public boolean zzckw() {
        return this.aNe;
    }

    public boolean zzckx() {
        return this.aNf;
    }
}
