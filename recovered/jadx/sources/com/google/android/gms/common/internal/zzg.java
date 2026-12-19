package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.view.View;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.zzvv;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zzg {

    /* JADX INFO: renamed from: aL */
    private final Account f383aL;

    /* JADX INFO: renamed from: bX */
    private final String f384bX;

    /* JADX INFO: renamed from: rX */
    private final Set<Scope> f385rX;

    /* JADX INFO: renamed from: rZ */
    private final int f386rZ;

    /* JADX INFO: renamed from: sa */
    private final View f387sa;

    /* JADX INFO: renamed from: sb */
    private final String f388sb;

    /* JADX INFO: renamed from: yj */
    private final Set<Scope> f389yj;

    /* JADX INFO: renamed from: yk */
    private final Map<Api<?>, zza> f390yk;

    /* JADX INFO: renamed from: yl */
    private final zzvv f391yl;

    /* JADX INFO: renamed from: ym */
    private Integer f392ym;

    public static final class zza {

        /* JADX INFO: renamed from: dT */
        public final Set<Scope> f393dT;

        /* JADX INFO: renamed from: yn */
        public final boolean f394yn;

        public zza(Set<Scope> set, boolean z) {
            zzab.zzy(set);
            this.f393dT = Collections.unmodifiableSet(set);
            this.f394yn = z;
        }
    }

    public zzg(Account account, Set<Scope> set, Map<Api<?>, zza> map, int i, View view, String str, String str2, zzvv zzvvVar) {
        this.f383aL = account;
        this.f385rX = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f390yk = map == null ? Collections.EMPTY_MAP : map;
        this.f387sa = view;
        this.f386rZ = i;
        this.f384bX = str;
        this.f388sb = str2;
        this.f391yl = zzvvVar;
        HashSet hashSet = new HashSet(this.f385rX);
        Iterator<zza> it = this.f390yk.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().f393dT);
        }
        this.f389yj = Collections.unmodifiableSet(hashSet);
    }

    public static zzg zzcd(Context context) {
        return new GoogleApiClient.Builder(context).zzaoh();
    }

    public Account getAccount() {
        return this.f383aL;
    }

    @Deprecated
    public String getAccountName() {
        if (this.f383aL != null) {
            return this.f383aL.name;
        }
        return null;
    }

    public Account zzary() {
        return this.f383aL != null ? this.f383aL : new Account("<<default account>>", "com.google");
    }

    public int zzasi() {
        return this.f386rZ;
    }

    public Set<Scope> zzasj() {
        return this.f385rX;
    }

    public Set<Scope> zzask() {
        return this.f389yj;
    }

    public Map<Api<?>, zza> zzasl() {
        return this.f390yk;
    }

    public String zzasm() {
        return this.f384bX;
    }

    public String zzasn() {
        return this.f388sb;
    }

    public View zzaso() {
        return this.f387sa;
    }

    public zzvv zzasp() {
        return this.f391yl;
    }

    public Integer zzasq() {
        return this.f392ym;
    }

    public Set<Scope> zzb(Api<?> api) {
        zza zzaVar = this.f390yk.get(api);
        if (zzaVar == null || zzaVar.f393dT.isEmpty()) {
            return this.f385rX;
        }
        HashSet hashSet = new HashSet(this.f385rX);
        hashSet.addAll(zzaVar.f393dT);
        return hashSet;
    }

    public void zzc(Integer num) {
        this.f392ym = num;
    }
}
