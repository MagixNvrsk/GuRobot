package com.google.android.gms.common.stats;

import com.google.android.gms.internal.zzqz;

/* JADX INFO: loaded from: classes.dex */
public final class zzc {

    /* JADX INFO: renamed from: Ar */
    public static zzqz<Integer> f493Ar = zzqz.zza("gms:common:stats:max_num_of_events", (Integer) 100);

    /* JADX INFO: renamed from: As */
    public static zzqz<Integer> f494As = zzqz.zza("gms:common:stats:max_chunk_size", (Integer) 100);

    public static final class zza {

        /* JADX INFO: renamed from: At */
        public static zzqz<Integer> f495At = zzqz.zza("gms:common:stats:connections:level", Integer.valueOf(zzd.LOG_LEVEL_OFF));

        /* JADX INFO: renamed from: Au */
        public static zzqz<String> f496Au = zzqz.zzab("gms:common:stats:connections:ignored_calling_processes", "");

        /* JADX INFO: renamed from: Av */
        public static zzqz<String> f497Av = zzqz.zzab("gms:common:stats:connections:ignored_calling_services", "");

        /* JADX INFO: renamed from: Aw */
        public static zzqz<String> f498Aw = zzqz.zzab("gms:common:stats:connections:ignored_target_processes", "");

        /* JADX INFO: renamed from: Ax */
        public static zzqz<String> f499Ax = zzqz.zzab("gms:common:stats:connections:ignored_target_services", "com.google.android.gms.auth.GetToken");

        /* JADX INFO: renamed from: Ay */
        public static zzqz<Long> f500Ay = zzqz.zza("gms:common:stats:connections:time_out_duration", (Long) 600000L);
    }

    public static final class zzb {

        /* JADX INFO: renamed from: At */
        public static zzqz<Integer> f501At = zzqz.zza("gms:common:stats:wakeLocks:level", Integer.valueOf(zzd.LOG_LEVEL_OFF));

        /* JADX INFO: renamed from: Ay */
        public static zzqz<Long> f502Ay = zzqz.zza("gms:common:stats:wakelocks:time_out_duration", (Long) 600000L);
    }
}
