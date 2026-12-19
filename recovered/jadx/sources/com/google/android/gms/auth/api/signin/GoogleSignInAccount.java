package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzab;
import com.google.android.gms.common.util.zze;
import com.google.android.gms.common.util.zzh;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new zza();

    /* JADX INFO: renamed from: dA */
    public static zze f125dA = zzh.zzavm();

    /* JADX INFO: renamed from: dJ */
    private static Comparator<Scope> f126dJ = new Comparator<Scope>() { // from class: com.google.android.gms.auth.api.signin.GoogleSignInAccount.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public int compare(Scope scope, Scope scope2) {
            return scope.zzaok().compareTo(scope2.zzaok());
        }
    };

    /* JADX INFO: renamed from: cY */
    private String f127cY;

    /* JADX INFO: renamed from: cs */
    List<Scope> f128cs;

    /* JADX INFO: renamed from: dB */
    private String f129dB;

    /* JADX INFO: renamed from: dC */
    private String f130dC;

    /* JADX INFO: renamed from: dD */
    private Uri f131dD;

    /* JADX INFO: renamed from: dE */
    private String f132dE;

    /* JADX INFO: renamed from: dF */
    private long f133dF;

    /* JADX INFO: renamed from: dG */
    private String f134dG;

    /* JADX INFO: renamed from: dH */
    private String f135dH;

    /* JADX INFO: renamed from: dI */
    private String f136dI;
    final int versionCode;
    private String zzbgg;

    GoogleSignInAccount(int i, String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, List<Scope> list, String str7, String str8) {
        this.versionCode = i;
        this.zzbgg = str;
        this.f127cY = str2;
        this.f129dB = str3;
        this.f130dC = str4;
        this.f131dD = uri;
        this.f132dE = str5;
        this.f133dF = j;
        this.f134dG = str6;
        this.f128cs = list;
        this.f135dH = str7;
        this.f136dI = str8;
    }

    public static GoogleSignInAccount zza(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Uri uri, @Nullable Long l, @NonNull String str7, @NonNull Set<Scope> set) {
        if (l == null) {
            l = Long.valueOf(f125dA.currentTimeMillis() / 1000);
        }
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l.longValue(), zzab.zzhr(str7), new ArrayList((Collection) zzab.zzy(set)), str5, str6);
    }

    private JSONObject zzafp() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (getId() != null) {
                jSONObject.put("id", getId());
            }
            if (getIdToken() != null) {
                jSONObject.put("tokenId", getIdToken());
            }
            if (getEmail() != null) {
                jSONObject.put("email", getEmail());
            }
            if (getDisplayName() != null) {
                jSONObject.put("displayName", getDisplayName());
            }
            if (getGivenName() != null) {
                jSONObject.put("givenName", getGivenName());
            }
            if (getFamilyName() != null) {
                jSONObject.put("familyName", getFamilyName());
            }
            if (getPhotoUrl() != null) {
                jSONObject.put("photoUrl", getPhotoUrl().toString());
            }
            if (getServerAuthCode() != null) {
                jSONObject.put("serverAuthCode", getServerAuthCode());
            }
            jSONObject.put("expirationTime", this.f133dF);
            jSONObject.put("obfuscatedIdentifier", zzafm());
            JSONArray jSONArray = new JSONArray();
            Collections.sort(this.f128cs, f126dJ);
            Iterator<Scope> it = this.f128cs.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().zzaok());
            }
            jSONObject.put("grantedScopes", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    @Nullable
    public static GoogleSignInAccount zzfo(@Nullable String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl", null);
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(jSONArray.getString(i)));
        }
        return zza(jSONObject.optString("id"), jSONObject.optString("tokenId", null), jSONObject.optString("email", null), jSONObject.optString("displayName", null), jSONObject.optString("givenName", null), jSONObject.optString("familyName", null), uri, Long.valueOf(j), jSONObject.getString("obfuscatedIdentifier"), hashSet).zzfp(jSONObject.optString("serverAuthCode", null));
    }

    public boolean equals(Object obj) {
        if (obj instanceof GoogleSignInAccount) {
            return ((GoogleSignInAccount) obj).zzafn().equals(zzafn());
        }
        return false;
    }

    @Nullable
    public String getDisplayName() {
        return this.f130dC;
    }

    @Nullable
    public String getEmail() {
        return this.f129dB;
    }

    @Nullable
    public String getFamilyName() {
        return this.f136dI;
    }

    @Nullable
    public String getGivenName() {
        return this.f135dH;
    }

    @NonNull
    public Set<Scope> getGrantedScopes() {
        return new HashSet(this.f128cs);
    }

    @Nullable
    public String getId() {
        return this.zzbgg;
    }

    @Nullable
    public String getIdToken() {
        return this.f127cY;
    }

    @Nullable
    public Uri getPhotoUrl() {
        return this.f131dD;
    }

    @Nullable
    public String getServerAuthCode() {
        return this.f132dE;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }

    public boolean zza() {
        return f125dA.currentTimeMillis() / 1000 >= this.f133dF - 300;
    }

    public long zzafl() {
        return this.f133dF;
    }

    @NonNull
    public String zzafm() {
        return this.f134dG;
    }

    public String zzafn() {
        return zzafp().toString();
    }

    public String zzafo() {
        JSONObject jSONObjectZzafp = zzafp();
        jSONObjectZzafp.remove("serverAuthCode");
        return jSONObjectZzafp.toString();
    }

    public GoogleSignInAccount zzfp(String str) {
        this.f132dE = str;
        return this;
    }
}
