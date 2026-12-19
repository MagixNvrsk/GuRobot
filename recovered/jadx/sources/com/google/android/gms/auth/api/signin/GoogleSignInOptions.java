package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.internal.zze;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzab;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class GoogleSignInOptions extends AbstractSafeParcelable implements Api.ApiOptions.Optional, ReflectedParcelable {

    /* JADX INFO: renamed from: aL */
    private Account f141aL;

    /* JADX INFO: renamed from: dN */
    private final ArrayList<Scope> f142dN;

    /* JADX INFO: renamed from: dO */
    private boolean f143dO;

    /* JADX INFO: renamed from: dP */
    private final boolean f144dP;

    /* JADX INFO: renamed from: dQ */
    private final boolean f145dQ;

    /* JADX INFO: renamed from: dR */
    private String f146dR;

    /* JADX INFO: renamed from: dS */
    private String f147dS;
    final int versionCode;

    /* JADX INFO: renamed from: dK */
    public static final Scope f138dK = new Scope(Scopes.PROFILE);

    /* JADX INFO: renamed from: dL */
    public static final Scope f139dL = new Scope("email");

    /* JADX INFO: renamed from: dM */
    public static final Scope f140dM = new Scope("openid");
    public static final GoogleSignInOptions DEFAULT_SIGN_IN = new Builder().requestId().requestProfile().build();
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR = new zzb();

    /* JADX INFO: renamed from: dJ */
    private static Comparator<Scope> f137dJ = new Comparator<Scope>() { // from class: com.google.android.gms.auth.api.signin.GoogleSignInOptions.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public int compare(Scope scope, Scope scope2) {
            return scope.zzaok().compareTo(scope2.zzaok());
        }
    };

    public static final class Builder {

        /* JADX INFO: renamed from: aL */
        private Account f148aL;

        /* JADX INFO: renamed from: dO */
        private boolean f149dO;

        /* JADX INFO: renamed from: dP */
        private boolean f150dP;

        /* JADX INFO: renamed from: dQ */
        private boolean f151dQ;

        /* JADX INFO: renamed from: dR */
        private String f152dR;

        /* JADX INFO: renamed from: dS */
        private String f153dS;

        /* JADX INFO: renamed from: dT */
        private Set<Scope> f154dT;

        public Builder() {
            this.f154dT = new HashSet();
        }

        public Builder(@NonNull GoogleSignInOptions googleSignInOptions) {
            this.f154dT = new HashSet();
            zzab.zzy(googleSignInOptions);
            this.f154dT = new HashSet(googleSignInOptions.f142dN);
            this.f150dP = googleSignInOptions.f144dP;
            this.f151dQ = googleSignInOptions.f145dQ;
            this.f149dO = googleSignInOptions.f143dO;
            this.f152dR = googleSignInOptions.f146dR;
            this.f148aL = googleSignInOptions.f141aL;
            this.f153dS = googleSignInOptions.f147dS;
        }

        private String zzfr(String str) {
            zzab.zzhr(str);
            zzab.zzb(this.f152dR == null || this.f152dR.equals(str), "two different server client ids provided");
            return str;
        }

        public GoogleSignInOptions build() {
            if (this.f149dO && (this.f148aL == null || !this.f154dT.isEmpty())) {
                requestId();
            }
            return new GoogleSignInOptions(this.f154dT, this.f148aL, this.f149dO, this.f150dP, this.f151dQ, this.f152dR, this.f153dS);
        }

        public Builder requestEmail() {
            this.f154dT.add(GoogleSignInOptions.f139dL);
            return this;
        }

        public Builder requestId() {
            this.f154dT.add(GoogleSignInOptions.f140dM);
            return this;
        }

        public Builder requestIdToken(String str) {
            this.f149dO = true;
            this.f152dR = zzfr(str);
            return this;
        }

        public Builder requestProfile() {
            this.f154dT.add(GoogleSignInOptions.f138dK);
            return this;
        }

        public Builder requestScopes(Scope scope, Scope... scopeArr) {
            this.f154dT.add(scope);
            this.f154dT.addAll(Arrays.asList(scopeArr));
            return this;
        }

        public Builder requestServerAuthCode(String str) {
            return requestServerAuthCode(str, false);
        }

        public Builder requestServerAuthCode(String str, boolean z) {
            this.f150dP = true;
            this.f152dR = zzfr(str);
            this.f151dQ = z;
            return this;
        }

        public Builder setAccountName(String str) {
            this.f148aL = new Account(zzab.zzhr(str), "com.google");
            return this;
        }

        public Builder setHostedDomain(String str) {
            this.f153dS = zzab.zzhr(str);
            return this;
        }
    }

    GoogleSignInOptions(int i, ArrayList<Scope> arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2) {
        this.versionCode = i;
        this.f142dN = arrayList;
        this.f141aL = account;
        this.f143dO = z;
        this.f144dP = z2;
        this.f145dQ = z3;
        this.f146dR = str;
        this.f147dS = str2;
    }

    private GoogleSignInOptions(Set<Scope> set, Account account, boolean z, boolean z2, boolean z3, String str, String str2) {
        this(2, (ArrayList<Scope>) new ArrayList(set), account, z, z2, z3, str, str2);
    }

    private JSONObject zzafp() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Collections.sort(this.f142dN, f137dJ);
            Iterator<Scope> it = this.f142dN.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().zzaok());
            }
            jSONObject.put("scopes", jSONArray);
            if (this.f141aL != null) {
                jSONObject.put("accountName", this.f141aL.name);
            }
            jSONObject.put("idTokenRequested", this.f143dO);
            jSONObject.put("forceCodeForRefreshToken", this.f145dQ);
            jSONObject.put("serverAuthRequested", this.f144dP);
            if (!TextUtils.isEmpty(this.f146dR)) {
                jSONObject.put("serverClientId", this.f146dR);
            }
            if (!TextUtils.isEmpty(this.f147dS)) {
                jSONObject.put("hostedDomain", this.f147dS);
            }
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    @Nullable
    public static GoogleSignInOptions zzfq(@Nullable String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(jSONArray.getString(i)));
        }
        String strOptString = jSONObject.optString("accountName", null);
        return new GoogleSignInOptions(hashSet, !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.optString("serverClientId", null), jSONObject.optString("hostedDomain", null));
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            if (this.f142dN.size() != googleSignInOptions.zzafq().size() || !this.f142dN.containsAll(googleSignInOptions.zzafq())) {
                return false;
            }
            if (this.f141aL == null) {
                if (googleSignInOptions.getAccount() != null) {
                    return false;
                }
            } else if (!this.f141aL.equals(googleSignInOptions.getAccount())) {
                return false;
            }
            if (TextUtils.isEmpty(this.f146dR)) {
                if (!TextUtils.isEmpty(googleSignInOptions.zzafu())) {
                    return false;
                }
            } else if (!this.f146dR.equals(googleSignInOptions.zzafu())) {
                return false;
            }
            return this.f145dQ == googleSignInOptions.zzaft() && this.f143dO == googleSignInOptions.zzafr() && this.f144dP == googleSignInOptions.zzafs();
        } catch (ClassCastException e) {
            return false;
        }
    }

    public Account getAccount() {
        return this.f141aL;
    }

    public Scope[] getScopeArray() {
        return (Scope[]) this.f142dN.toArray(new Scope[this.f142dN.size()]);
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        Iterator<Scope> it = this.f142dN.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().zzaok());
        }
        Collections.sort(arrayList);
        return new zze().zzq(arrayList).zzq(this.f141aL).zzq(this.f146dR).zzba(this.f145dQ).zzba(this.f143dO).zzba(this.f144dP).zzagc();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }

    public String zzafn() {
        return zzafp().toString();
    }

    public ArrayList<Scope> zzafq() {
        return new ArrayList<>(this.f142dN);
    }

    public boolean zzafr() {
        return this.f143dO;
    }

    public boolean zzafs() {
        return this.f144dP;
    }

    public boolean zzaft() {
        return this.f145dQ;
    }

    public String zzafu() {
        return this.f146dR;
    }

    public String zzafv() {
        return this.f147dS;
    }
}
