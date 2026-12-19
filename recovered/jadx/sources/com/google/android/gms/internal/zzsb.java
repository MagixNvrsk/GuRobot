package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class zzsb {

    /* JADX INFO: renamed from: KG */
    private static zzsc f915KG;

    /* JADX INFO: renamed from: KH */
    private static final zzb.zza f916KH = new zzb.zza() { // from class: com.google.android.gms.internal.zzsb.1
        @Override // com.google.android.gms.internal.zzsb.zzb.zza
        public int zzd(Context context, String str, boolean z) {
            return zzsb.zzd(context, str, z);
        }

        @Override // com.google.android.gms.internal.zzsb.zzb.zza
        public int zzt(Context context, String str) {
            return zzsb.zzt(context, str);
        }
    };

    /* JADX INFO: renamed from: KI */
    public static final zzb f917KI = new zzb() { // from class: com.google.android.gms.internal.zzsb.2
        @Override // com.google.android.gms.internal.zzsb.zzb
        public zzb.C1069zzb zza(Context context, String str, zzb.zza zzaVar) {
            zzb.C1069zzb c1069zzb = new zzb.C1069zzb();
            c1069zzb.f925KQ = zzaVar.zzd(context, str, true);
            if (c1069zzb.f925KQ != 0) {
                c1069zzb.f926KR = 1;
            } else {
                c1069zzb.f924KP = zzaVar.zzt(context, str);
                if (c1069zzb.f924KP != 0) {
                    c1069zzb.f926KR = -1;
                }
            }
            return c1069zzb;
        }
    };

    /* JADX INFO: renamed from: KJ */
    public static final zzb f918KJ = new zzb() { // from class: com.google.android.gms.internal.zzsb.3
        @Override // com.google.android.gms.internal.zzsb.zzb
        public zzb.C1069zzb zza(Context context, String str, zzb.zza zzaVar) {
            zzb.C1069zzb c1069zzb = new zzb.C1069zzb();
            c1069zzb.f924KP = zzaVar.zzt(context, str);
            if (c1069zzb.f924KP != 0) {
                c1069zzb.f926KR = -1;
            } else {
                c1069zzb.f925KQ = zzaVar.zzd(context, str, true);
                if (c1069zzb.f925KQ != 0) {
                    c1069zzb.f926KR = 1;
                }
            }
            return c1069zzb;
        }
    };

    /* JADX INFO: renamed from: KK */
    public static final zzb f919KK = new zzb() { // from class: com.google.android.gms.internal.zzsb.4
        @Override // com.google.android.gms.internal.zzsb.zzb
        public zzb.C1069zzb zza(Context context, String str, zzb.zza zzaVar) {
            zzb.C1069zzb c1069zzb = new zzb.C1069zzb();
            c1069zzb.f924KP = zzaVar.zzt(context, str);
            c1069zzb.f925KQ = zzaVar.zzd(context, str, true);
            if (c1069zzb.f924KP == 0 && c1069zzb.f925KQ == 0) {
                c1069zzb.f926KR = 0;
            } else if (c1069zzb.f924KP >= c1069zzb.f925KQ) {
                c1069zzb.f926KR = -1;
            } else {
                c1069zzb.f926KR = 1;
            }
            return c1069zzb;
        }
    };

    /* JADX INFO: renamed from: KL */
    public static final zzb f920KL = new zzb() { // from class: com.google.android.gms.internal.zzsb.5
        @Override // com.google.android.gms.internal.zzsb.zzb
        public zzb.C1069zzb zza(Context context, String str, zzb.zza zzaVar) {
            zzb.C1069zzb c1069zzb = new zzb.C1069zzb();
            c1069zzb.f924KP = zzaVar.zzt(context, str);
            c1069zzb.f925KQ = zzaVar.zzd(context, str, true);
            if (c1069zzb.f924KP == 0 && c1069zzb.f925KQ == 0) {
                c1069zzb.f926KR = 0;
            } else if (c1069zzb.f925KQ >= c1069zzb.f924KP) {
                c1069zzb.f926KR = 1;
            } else {
                c1069zzb.f926KR = -1;
            }
            return c1069zzb;
        }
    };

    /* JADX INFO: renamed from: KM */
    public static final zzb f921KM = new zzb() { // from class: com.google.android.gms.internal.zzsb.6
        @Override // com.google.android.gms.internal.zzsb.zzb
        public zzb.C1069zzb zza(Context context, String str, zzb.zza zzaVar) {
            zzb.C1069zzb c1069zzb = new zzb.C1069zzb();
            c1069zzb.f924KP = zzaVar.zzt(context, str);
            if (c1069zzb.f924KP != 0) {
                c1069zzb.f925KQ = zzaVar.zzd(context, str, false);
            } else {
                c1069zzb.f925KQ = zzaVar.zzd(context, str, true);
            }
            if (c1069zzb.f924KP == 0 && c1069zzb.f925KQ == 0) {
                c1069zzb.f926KR = 0;
            } else if (c1069zzb.f925KQ >= c1069zzb.f924KP) {
                c1069zzb.f926KR = 1;
            } else {
                c1069zzb.f926KR = -1;
            }
            return c1069zzb;
        }
    };

    /* JADX INFO: renamed from: KN */
    private final Context f922KN;

    public static class zza extends Exception {
        private zza(String str) {
            super(str);
        }

        private zza(String str, Throwable th) {
            super(str, th);
        }
    }

    public interface zzb {

        public interface zza {
            int zzd(Context context, String str, boolean z);

            int zzt(Context context, String str);
        }

        /* JADX INFO: renamed from: com.google.android.gms.internal.zzsb$zzb$zzb, reason: collision with other inner class name */
        public static class C1069zzb {

            /* JADX INFO: renamed from: KP */
            public int f924KP = 0;

            /* JADX INFO: renamed from: KQ */
            public int f925KQ = 0;

            /* JADX INFO: renamed from: KR */
            public int f926KR = 0;
        }

        C1069zzb zza(Context context, String str, zza zzaVar);
    }

    private zzsb(Context context) {
        this.f922KN = (Context) com.google.android.gms.common.internal.zzab.zzy(context);
    }

    public static zzsb zza(Context context, zzb zzbVar, String str) throws zza {
        zzb.C1069zzb c1069zzbZza = zzbVar.zza(context, str, f916KH);
        Log.i("DynamiteModule", new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(str).length()).append("Considering local module ").append(str).append(":").append(c1069zzbZza.f924KP).append(" and remote module ").append(str).append(":").append(c1069zzbZza.f925KQ).toString());
        if (c1069zzbZza.f926KR == 0 || ((c1069zzbZza.f926KR == -1 && c1069zzbZza.f924KP == 0) || (c1069zzbZza.f926KR == 1 && c1069zzbZza.f925KQ == 0))) {
            throw new zza(new StringBuilder(91).append("No acceptable module found. Local version is ").append(c1069zzbZza.f924KP).append(" and remote version is ").append(c1069zzbZza.f925KQ).append(".").toString());
        }
        if (c1069zzbZza.f926KR == -1) {
            return zzv(context, str);
        }
        if (c1069zzbZza.f926KR != 1) {
            throw new zza(new StringBuilder(47).append("VersionPolicy returned invalid code:").append(c1069zzbZza.f926KR).toString());
        }
        try {
            return zza(context, str, c1069zzbZza.f925KQ);
        } catch (zza e) {
            String strValueOf = String.valueOf(e.getMessage());
            Log.w("DynamiteModule", strValueOf.length() != 0 ? "Failed to load remote module: ".concat(strValueOf) : new String("Failed to load remote module: "));
            if (c1069zzbZza.f924KP != 0) {
                final int i = c1069zzbZza.f924KP;
                if (zzbVar.zza(context, str, new zzb.zza() { // from class: com.google.android.gms.internal.zzsb.7
                    @Override // com.google.android.gms.internal.zzsb.zzb.zza
                    public int zzd(Context context2, String str2, boolean z) {
                        return 0;
                    }

                    @Override // com.google.android.gms.internal.zzsb.zzb.zza
                    public int zzt(Context context2, String str2) {
                        return i;
                    }
                }).f926KR == -1) {
                    return zzv(context, str);
                }
            }
            throw new zza("Remote load failed. No local fallback found.", e);
        }
    }

    private static zzsb zza(Context context, String str, int i) throws zza {
        Log.i("DynamiteModule", new StringBuilder(String.valueOf(str).length() + 51).append("Selected remote version of ").append(str).append(", version >= ").append(i).toString());
        zzsc zzscVarZzcs = zzcs(context);
        if (zzscVarZzcs == null) {
            throw new zza("Failed to create IDynamiteLoader.");
        }
        try {
            com.google.android.gms.dynamic.zzd zzdVarZza = zzscVarZzcs.zza(com.google.android.gms.dynamic.zze.zzac(context), str, i);
            if (com.google.android.gms.dynamic.zze.zzad(zzdVarZza) == null) {
                throw new zza("Failed to load remote module.");
            }
            return new zzsb((Context) com.google.android.gms.dynamic.zze.zzad(zzdVarZza));
        } catch (RemoteException e) {
            throw new zza("Failed to load remote module.", e);
        }
    }

    private static zzsc zzcs(Context context) {
        synchronized (zzsb.class) {
            if (f915KG != null) {
                return f915KG;
            }
            if (com.google.android.gms.common.zzc.zzang().isGooglePlayServicesAvailable(context) != 0) {
                return null;
            }
            try {
                zzsc zzscVarZzfd = zzsc.zza.zzfd((IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance());
                if (zzscVarZzfd != null) {
                    f915KG = zzscVarZzfd;
                    return zzscVarZzfd;
                }
            } catch (Exception e) {
                String strValueOf = String.valueOf(e.getMessage());
                Log.e("DynamiteModule", strValueOf.length() != 0 ? "Failed to load IDynamiteLoader from GmsCore: ".concat(strValueOf) : new String("Failed to load IDynamiteLoader from GmsCore: "));
            }
            return null;
        }
    }

    public static int zzd(Context context, String str, boolean z) {
        zzsc zzscVarZzcs = zzcs(context);
        if (zzscVarZzcs == null) {
            return 0;
        }
        try {
            return zzscVarZzcs.zza(com.google.android.gms.dynamic.zze.zzac(context), str, z);
        } catch (RemoteException e) {
            String strValueOf = String.valueOf(e.getMessage());
            Log.w("DynamiteModule", strValueOf.length() != 0 ? "Failed to retrieve remote module version: ".concat(strValueOf) : new String("Failed to retrieve remote module version: "));
            return 0;
        }
    }

    public static int zzt(Context context, String str) {
        int i;
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            String strValueOf = String.valueOf("com.google.android.gms.dynamite.descriptors.");
            String strValueOf2 = String.valueOf("ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(str).length() + String.valueOf(strValueOf2).length()).append(strValueOf).append(str).append(".").append(strValueOf2).toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (declaredField.get(null).equals(str)) {
                i = declaredField2.getInt(null);
            } else {
                String strValueOf3 = String.valueOf(declaredField.get(null));
                Log.e("DynamiteModule", new StringBuilder(String.valueOf(strValueOf3).length() + 51 + String.valueOf(str).length()).append("Module descriptor id '").append(strValueOf3).append("' didn't match expected id '").append(str).append("'").toString());
                i = 0;
            }
            return i;
        } catch (ClassNotFoundException e) {
            Log.w("DynamiteModule", new StringBuilder(String.valueOf(str).length() + 45).append("Local module descriptor class for ").append(str).append(" not found.").toString());
            return 0;
        } catch (Exception e2) {
            String strValueOf4 = String.valueOf(e2.getMessage());
            Log.e("DynamiteModule", strValueOf4.length() != 0 ? "Failed to load module descriptor class: ".concat(strValueOf4) : new String("Failed to load module descriptor class: "));
            return 0;
        }
    }

    public static int zzu(Context context, String str) {
        return zzd(context, str, false);
    }

    private static zzsb zzv(Context context, String str) {
        String strValueOf = String.valueOf(str);
        Log.i("DynamiteModule", strValueOf.length() != 0 ? "Selected local version of ".concat(strValueOf) : new String("Selected local version of "));
        return new zzsb(context.getApplicationContext());
    }

    public Context zzbby() {
        return this.f922KN;
    }

    public IBinder zziu(String str) throws zza {
        try {
            return (IBinder) this.f922KN.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            String strValueOf = String.valueOf(str);
            throw new zza(strValueOf.length() != 0 ? "Failed to instantiate module class: ".concat(strValueOf) : new String("Failed to instantiate module class: "), e);
        }
    }
}
