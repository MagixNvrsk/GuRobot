package com.google.android.gms.internal;

import android.support.annotation.Nullable;
import com.google.android.gms.common.api.Api;

/* JADX INFO: loaded from: classes.dex */
public final class zzvv implements Api.ApiOptions.Optional {
    public static final zzvv atR = new zza().zzbzt();
    private final boolean atS;
    private final boolean atT;
    private final Long atU;
    private final Long atV;

    /* JADX INFO: renamed from: dO */
    private final boolean f938dO;

    /* JADX INFO: renamed from: dQ */
    private final boolean f939dQ;

    /* JADX INFO: renamed from: dR */
    private final String f940dR;

    /* JADX INFO: renamed from: dS */
    private final String f941dS;

    public static final class zza {
        /* JADX WARN: Multi-variable type inference failed */
        public zzvv zzbzt() {
            boolean z = false;
            return new zzvv(z, z, null, z, 0 == true ? 1 : 0, z, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
        }
    }

    private zzvv(boolean z, boolean z2, String str, boolean z3, String str2, boolean z4, Long l, Long l2) {
        this.atS = z;
        this.f938dO = z2;
        this.f940dR = str;
        this.f939dQ = z3;
        this.atT = z4;
        this.f941dS = str2;
        this.atU = l;
        this.atV = l2;
    }

    public boolean zzafr() {
        return this.f938dO;
    }

    public boolean zzaft() {
        return this.f939dQ;
    }

    public String zzafu() {
        return this.f940dR;
    }

    @Nullable
    public String zzafv() {
        return this.f941dS;
    }

    public boolean zzbzp() {
        return this.atS;
    }

    public boolean zzbzq() {
        return this.atT;
    }

    @Nullable
    public Long zzbzr() {
        return this.atU;
    }

    @Nullable
    public Long zzbzs() {
        return this.atV;
    }
}
