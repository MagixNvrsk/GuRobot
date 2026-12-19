package com.google.android.gms.measurement.internal;

import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import com.google.android.gms.internal.zzuf;
import com.google.android.gms.internal.zzuh;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
class zzc extends zzaa {
    zzc(zzx zzxVar) {
        super(zzxVar);
    }

    private Boolean zza(zzuf.zzb zzbVar, zzuh.zzb zzbVar2, long j) {
        if (zzbVar.amH != null) {
            Boolean boolZzbk = new zzs(zzbVar.amH).zzbk(j);
            if (boolZzbk == null) {
                return null;
            }
            if (!boolZzbk.booleanValue()) {
                return false;
            }
        }
        HashSet hashSet = new HashSet();
        for (zzuf.zzc zzcVar : zzbVar.amF) {
            if (TextUtils.isEmpty(zzcVar.amM)) {
                zzbsd().zzbsx().zzj("null or empty param name in filter. event", zzbVar2.name);
                return null;
            }
            hashSet.add(zzcVar.amM);
        }
        ArrayMap arrayMap = new ArrayMap();
        for (zzuh.zzc zzcVar2 : zzbVar2.ann) {
            if (hashSet.contains(zzcVar2.name)) {
                if (zzcVar2.anr != null) {
                    arrayMap.put(zzcVar2.name, zzcVar2.anr);
                } else if (zzcVar2.amw != null) {
                    arrayMap.put(zzcVar2.name, zzcVar2.amw);
                } else {
                    if (zzcVar2.f931zD == null) {
                        zzbsd().zzbsx().zze("Unknown value for param. event, param", zzbVar2.name, zzcVar2.name);
                        return null;
                    }
                    arrayMap.put(zzcVar2.name, zzcVar2.f931zD);
                }
            }
        }
        for (zzuf.zzc zzcVar3 : zzbVar.amF) {
            boolean zEquals = Boolean.TRUE.equals(zzcVar3.amL);
            String str = zzcVar3.amM;
            if (TextUtils.isEmpty(str)) {
                zzbsd().zzbsx().zzj("Event has empty param name. event", zzbVar2.name);
                return null;
            }
            Object obj = arrayMap.get(str);
            if (obj instanceof Long) {
                if (zzcVar3.amK == null) {
                    zzbsd().zzbsx().zze("No number filter for long param. event, param", zzbVar2.name, str);
                    return null;
                }
                Boolean boolZzbk2 = new zzs(zzcVar3.amK).zzbk(((Long) obj).longValue());
                if (boolZzbk2 == null) {
                    return null;
                }
                if ((!boolZzbk2.booleanValue()) ^ zEquals) {
                    return false;
                }
            } else if (obj instanceof Double) {
                if (zzcVar3.amK == null) {
                    zzbsd().zzbsx().zze("No number filter for double param. event, param", zzbVar2.name, str);
                    return null;
                }
                Boolean boolZzj = new zzs(zzcVar3.amK).zzj(((Double) obj).doubleValue());
                if (boolZzj == null) {
                    return null;
                }
                if ((!boolZzj.booleanValue()) ^ zEquals) {
                    return false;
                }
            } else {
                if (!(obj instanceof String)) {
                    if (obj == null) {
                        zzbsd().zzbtc().zze("Missing param for filter. event, param", zzbVar2.name, str);
                        return false;
                    }
                    zzbsd().zzbsx().zze("Unknown param type. event, param", zzbVar2.name, str);
                    return null;
                }
                if (zzcVar3.amJ == null) {
                    zzbsd().zzbsx().zze("No string filter for String param. event, param", zzbVar2.name, str);
                    return null;
                }
                Boolean boolZzmi = new zzag(zzcVar3.amJ).zzmi((String) obj);
                if (boolZzmi == null) {
                    return null;
                }
                if ((!boolZzmi.booleanValue()) ^ zEquals) {
                    return false;
                }
            }
        }
        return true;
    }

    private Boolean zza(zzuf.zze zzeVar, zzuh.zzg zzgVar) {
        Boolean boolZza = null;
        zzuf.zzc zzcVar = zzeVar.amU;
        if (zzcVar == null) {
            zzbsd().zzbsx().zzj("Missing property filter. property", zzgVar.name);
            return null;
        }
        boolean zEquals = Boolean.TRUE.equals(zzcVar.amL);
        if (zzgVar.anr != null) {
            if (zzcVar.amK != null) {
                return zza(new zzs(zzcVar.amK).zzbk(zzgVar.anr.longValue()), zEquals);
            }
            zzbsd().zzbsx().zzj("No number filter for long property. property", zzgVar.name);
            return null;
        }
        if (zzgVar.amw != null) {
            if (zzcVar.amK != null) {
                return zza(new zzs(zzcVar.amK).zzj(zzgVar.amw.doubleValue()), zEquals);
            }
            zzbsd().zzbsx().zzj("No number filter for double property. property", zzgVar.name);
            return null;
        }
        if (zzgVar.f932zD == null) {
            zzbsd().zzbsx().zzj("User property has no value, property", zzgVar.name);
            return null;
        }
        if (zzcVar.amJ != null) {
            return zza(new zzag(zzcVar.amJ).zzmi(zzgVar.f932zD), zEquals);
        }
        if (zzcVar.amK == null) {
            zzbsd().zzbsx().zzj("No string or number filter defined. property", zzgVar.name);
            return null;
        }
        zzs zzsVar = new zzs(zzcVar.amK);
        if (zzcVar.amK.amO == null || !zzcVar.amK.amO.booleanValue()) {
            if (!zzld(zzgVar.f932zD)) {
                zzbsd().zzbsx().zze("Invalid user property value for Long number filter. property, value", zzgVar.name, zzgVar.f932zD);
                return null;
            }
            try {
                return zza(zzsVar.zzbk(Long.parseLong(zzgVar.f932zD)), zEquals);
            } catch (NumberFormatException e) {
                zzbsd().zzbsx().zze("User property value exceeded Long value range. property, value", zzgVar.name, zzgVar.f932zD);
                return null;
            }
        }
        if (!zzle(zzgVar.f932zD)) {
            zzbsd().zzbsx().zze("Invalid user property value for Double number filter. property, value", zzgVar.name, zzgVar.f932zD);
            return null;
        }
        try {
            double d = Double.parseDouble(zzgVar.f932zD);
            if (Double.isInfinite(d)) {
                zzbsd().zzbsx().zze("User property value exceeded Double value range. property, value", zzgVar.name, zzgVar.f932zD);
            } else {
                boolZza = zza(zzsVar.zzj(d), zEquals);
            }
            return boolZza;
        } catch (NumberFormatException e2) {
            zzbsd().zzbsx().zze("User property value exceeded Double value range. property, value", zzgVar.name, zzgVar.f932zD);
            return boolZza;
        }
    }

    static Boolean zza(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() ^ z);
    }

    @WorkerThread
    void zza(String str, zzuf.zza[] zzaVarArr) {
        com.google.android.gms.common.internal.zzab.zzy(zzaVarArr);
        for (zzuf.zza zzaVar : zzaVarArr) {
            for (zzuf.zzb zzbVar : zzaVar.amB) {
                String str2 = AppMeasurement.zza.ahE.get(zzbVar.amE);
                if (str2 != null) {
                    zzbVar.amE = str2;
                }
                zzuf.zzc[] zzcVarArr = zzbVar.amF;
                for (zzuf.zzc zzcVar : zzcVarArr) {
                    String str3 = AppMeasurement.zzd.ahF.get(zzcVar.amM);
                    if (str3 != null) {
                        zzcVar.amM = str3;
                    }
                }
            }
            for (zzuf.zze zzeVar : zzaVar.amA) {
                String str4 = AppMeasurement.zze.ahG.get(zzeVar.amT);
                if (str4 != null) {
                    zzeVar.amT = str4;
                }
            }
        }
        zzbry().zzb(str, zzaVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @WorkerThread
    zzuh.zza[] zza(String str, zzuh.zzb[] zzbVarArr, zzuh.zzg[] zzgVarArr) {
        Map<Integer, List<zzuf.zze>> map;
        zzi zziVarZzbsr;
        Map<Integer, List<zzuf.zzb>> map2;
        com.google.android.gms.common.internal.zzab.zzhr(str);
        HashSet hashSet = new HashSet();
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        ArrayMap arrayMap3 = new ArrayMap();
        Map<Integer, zzuh.zzf> mapZzlr = zzbry().zzlr(str);
        if (mapZzlr != null) {
            Iterator<Integer> it = mapZzlr.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                zzuh.zzf zzfVar = mapZzlr.get(Integer.valueOf(iIntValue));
                BitSet bitSet = (BitSet) arrayMap2.get(Integer.valueOf(iIntValue));
                BitSet bitSet2 = (BitSet) arrayMap3.get(Integer.valueOf(iIntValue));
                if (bitSet == null) {
                    bitSet = new BitSet();
                    arrayMap2.put(Integer.valueOf(iIntValue), bitSet);
                    bitSet2 = new BitSet();
                    arrayMap3.put(Integer.valueOf(iIntValue), bitSet2);
                }
                for (int i = 0; i < zzfVar.anT.length * 64; i++) {
                    if (zzal.zza(zzfVar.anT, i)) {
                        zzbsd().zzbtc().zze("Filter already evaluated. audience ID, filter ID", Integer.valueOf(iIntValue), Integer.valueOf(i));
                        bitSet2.set(i);
                        if (zzal.zza(zzfVar.anU, i)) {
                            bitSet.set(i);
                        }
                    }
                }
                zzuh.zza zzaVar = new zzuh.zza();
                arrayMap.put(Integer.valueOf(iIntValue), zzaVar);
                zzaVar.anl = false;
                zzaVar.ank = zzfVar;
                zzaVar.anj = new zzuh.zzf();
                zzaVar.anj.anU = zzal.zza(bitSet);
                zzaVar.anj.anT = zzal.zza(bitSet2);
            }
        }
        if (zzbVarArr != null) {
            ArrayMap arrayMap4 = new ArrayMap();
            int length = zzbVarArr.length;
            int i2 = 0;
            while (true) {
                int i3 = i2;
                if (i3 >= length) {
                    break;
                }
                zzuh.zzb zzbVar = zzbVarArr[i3];
                zzi zziVarZzaq = zzbry().zzaq(str, zzbVar.name);
                if (zziVarZzaq == null) {
                    zzbsd().zzbsx().zzj("Event aggregate wasn't created during raw event logging. event", zzbVar.name);
                    zziVarZzbsr = new zzi(str, zzbVar.name, 1L, 1L, zzbVar.ano.longValue());
                } else {
                    zziVarZzbsr = zziVarZzaq.zzbsr();
                }
                zzbry().zza(zziVarZzbsr);
                long j = zziVarZzbsr.aiC;
                Map<Integer, List<zzuf.zzb>> map3 = (Map) arrayMap4.get(zzbVar.name);
                if (map3 == null) {
                    Map<Integer, List<zzuf.zzb>> mapZzat = zzbry().zzat(str, zzbVar.name);
                    if (mapZzat == null) {
                        mapZzat = new ArrayMap<>();
                    }
                    arrayMap4.put(zzbVar.name, mapZzat);
                    map2 = mapZzat;
                } else {
                    map2 = map3;
                }
                zzbsd().zzbtc().zze("event, affected audience count", zzbVar.name, Integer.valueOf(map2.size()));
                Iterator<Integer> it2 = map2.keySet().iterator();
                while (it2.hasNext()) {
                    int iIntValue2 = it2.next().intValue();
                    if (hashSet.contains(Integer.valueOf(iIntValue2))) {
                        zzbsd().zzbtc().zzj("Skipping failed audience ID", Integer.valueOf(iIntValue2));
                    } else {
                        zzuh.zza zzaVar2 = (zzuh.zza) arrayMap.get(Integer.valueOf(iIntValue2));
                        BitSet bitSet3 = (BitSet) arrayMap2.get(Integer.valueOf(iIntValue2));
                        BitSet bitSet4 = (BitSet) arrayMap3.get(Integer.valueOf(iIntValue2));
                        if (zzaVar2 == null) {
                            zzuh.zza zzaVar3 = new zzuh.zza();
                            arrayMap.put(Integer.valueOf(iIntValue2), zzaVar3);
                            zzaVar3.anl = true;
                            bitSet3 = new BitSet();
                            arrayMap2.put(Integer.valueOf(iIntValue2), bitSet3);
                            bitSet4 = new BitSet();
                            arrayMap3.put(Integer.valueOf(iIntValue2), bitSet4);
                        }
                        for (zzuf.zzb zzbVar2 : map2.get(Integer.valueOf(iIntValue2))) {
                            if (zzbsd().zzaz(2)) {
                                zzbsd().zzbtc().zzd("Evaluating filter. audience, filter, event", Integer.valueOf(iIntValue2), zzbVar2.amD, zzbVar2.amE);
                                zzbsd().zzbtc().zzj("Filter definition", zzal.zza(zzbVar2));
                            }
                            if (zzbVar2.amD == null || zzbVar2.amD.intValue() > 256) {
                                zzbsd().zzbsx().zzj("Invalid event filter ID. id", String.valueOf(zzbVar2.amD));
                            } else if (bitSet3.get(zzbVar2.amD.intValue())) {
                                zzbsd().zzbtc().zze("Event filter already evaluated true. audience ID, filter ID", Integer.valueOf(iIntValue2), zzbVar2.amD);
                            } else {
                                Boolean boolZza = zza(zzbVar2, zzbVar, j);
                                zzbsd().zzbtc().zzj("Event filter result", boolZza == null ? "null" : boolZza);
                                if (boolZza == null) {
                                    hashSet.add(Integer.valueOf(iIntValue2));
                                } else {
                                    bitSet4.set(zzbVar2.amD.intValue());
                                    if (boolZza.booleanValue()) {
                                        bitSet3.set(zzbVar2.amD.intValue());
                                    }
                                }
                            }
                        }
                    }
                }
                i2 = i3 + 1;
            }
        }
        if (zzgVarArr != null) {
            ArrayMap arrayMap5 = new ArrayMap();
            for (zzuh.zzg zzgVar : zzgVarArr) {
                Map<Integer, List<zzuf.zze>> map4 = (Map) arrayMap5.get(zzgVar.name);
                if (map4 == null) {
                    Map<Integer, List<zzuf.zze>> mapZzau = zzbry().zzau(str, zzgVar.name);
                    if (mapZzau == null) {
                        mapZzau = new ArrayMap<>();
                    }
                    arrayMap5.put(zzgVar.name, mapZzau);
                    map = mapZzau;
                } else {
                    map = map4;
                }
                zzbsd().zzbtc().zze("property, affected audience count", zzgVar.name, Integer.valueOf(map.size()));
                Iterator<Integer> it3 = map.keySet().iterator();
                while (it3.hasNext()) {
                    int iIntValue3 = it3.next().intValue();
                    if (hashSet.contains(Integer.valueOf(iIntValue3))) {
                        zzbsd().zzbtc().zzj("Skipping failed audience ID", Integer.valueOf(iIntValue3));
                    } else {
                        zzuh.zza zzaVar4 = (zzuh.zza) arrayMap.get(Integer.valueOf(iIntValue3));
                        BitSet bitSet5 = (BitSet) arrayMap2.get(Integer.valueOf(iIntValue3));
                        BitSet bitSet6 = (BitSet) arrayMap3.get(Integer.valueOf(iIntValue3));
                        if (zzaVar4 == null) {
                            zzuh.zza zzaVar5 = new zzuh.zza();
                            arrayMap.put(Integer.valueOf(iIntValue3), zzaVar5);
                            zzaVar5.anl = true;
                            bitSet5 = new BitSet();
                            arrayMap2.put(Integer.valueOf(iIntValue3), bitSet5);
                            bitSet6 = new BitSet();
                            arrayMap3.put(Integer.valueOf(iIntValue3), bitSet6);
                        }
                        for (zzuf.zze zzeVar : map.get(Integer.valueOf(iIntValue3))) {
                            if (zzbsd().zzaz(2)) {
                                zzbsd().zzbtc().zzd("Evaluating filter. audience, filter, property", Integer.valueOf(iIntValue3), zzeVar.amD, zzeVar.amT);
                                zzbsd().zzbtc().zzj("Filter definition", zzal.zza(zzeVar));
                            }
                            if (zzeVar.amD == null || zzeVar.amD.intValue() > 256) {
                                zzbsd().zzbsx().zzj("Invalid property filter ID. id", String.valueOf(zzeVar.amD));
                                hashSet.add(Integer.valueOf(iIntValue3));
                                break;
                            }
                            if (bitSet5.get(zzeVar.amD.intValue())) {
                                zzbsd().zzbtc().zze("Property filter already evaluated true. audience ID, filter ID", Integer.valueOf(iIntValue3), zzeVar.amD);
                            } else {
                                Boolean boolZza2 = zza(zzeVar, zzgVar);
                                zzbsd().zzbtc().zzj("Property filter result", boolZza2 == null ? "null" : boolZza2);
                                if (boolZza2 == null) {
                                    hashSet.add(Integer.valueOf(iIntValue3));
                                } else {
                                    bitSet6.set(zzeVar.amD.intValue());
                                    if (boolZza2.booleanValue()) {
                                        bitSet5.set(zzeVar.amD.intValue());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        zzuh.zza[] zzaVarArr = new zzuh.zza[arrayMap2.size()];
        Iterator it4 = arrayMap2.keySet().iterator();
        int i4 = 0;
        while (it4.hasNext()) {
            int iIntValue4 = ((Integer) it4.next()).intValue();
            if (!hashSet.contains(Integer.valueOf(iIntValue4))) {
                zzuh.zza zzaVar6 = (zzuh.zza) arrayMap.get(Integer.valueOf(iIntValue4));
                if (zzaVar6 == null) {
                    zzaVar6 = new zzuh.zza();
                }
                zzuh.zza zzaVar7 = zzaVar6;
                zzaVarArr[i4] = zzaVar7;
                zzaVar7.amz = Integer.valueOf(iIntValue4);
                zzaVar7.anj = new zzuh.zzf();
                zzaVar7.anj.anU = zzal.zza((BitSet) arrayMap2.get(Integer.valueOf(iIntValue4)));
                zzaVar7.anj.anT = zzal.zza((BitSet) arrayMap3.get(Integer.valueOf(iIntValue4)));
                zzbry().zza(str, iIntValue4, zzaVar7.anj);
                i4++;
            }
        }
        return (zzuh.zza[]) Arrays.copyOf(zzaVarArr, i4);
    }

    boolean zzld(String str) {
        return Pattern.matches("[+-]?[0-9]+", str);
    }

    boolean zzle(String str) {
        return Pattern.matches("[+-]?(([0-9]+\\.?)|([0-9]*\\.[0-9]+))", str);
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    protected void zzwv() {
    }
}
