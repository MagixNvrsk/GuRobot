package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.android.gms.internal.zzapo;
import com.google.android.gms.internal.zzuf;
import com.google.android.gms.internal.zzuh;
import com.google.android.gms.measurement.AppMeasurement;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.BitSet;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class zzal extends zzz {
    zzal(zzx zzxVar) {
        super(zzxVar);
    }

    private Object zza(int i, Object obj, boolean z) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return zza(String.valueOf(obj), i, z);
        }
        return null;
    }

    public static String zza(zzuf.zzb zzbVar) {
        if (zzbVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        zza(sb, 0, "filter_id", zzbVar.amD);
        zza(sb, 0, "event_name", zzbVar.amE);
        zza(sb, 1, "event_count_filter", zzbVar.amH);
        sb.append("  filters {\n");
        for (zzuf.zzc zzcVar : zzbVar.amF) {
            zza(sb, 2, zzcVar);
        }
        zza(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    public static String zza(zzuf.zze zzeVar) {
        if (zzeVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        zza(sb, 0, "filter_id", zzeVar.amD);
        zza(sb, 0, "property_name", zzeVar.amT);
        zza(sb, 1, zzeVar.amU);
        sb.append("}\n");
        return sb.toString();
    }

    private static void zza(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    private static void zza(StringBuilder sb, int i, zzuf.zzc zzcVar) {
        if (zzcVar == null) {
            return;
        }
        zza(sb, i);
        sb.append("filter {\n");
        zza(sb, i, "complement", zzcVar.amL);
        zza(sb, i, "param_name", zzcVar.amM);
        zza(sb, i + 1, "string_filter", zzcVar.amJ);
        zza(sb, i + 1, "number_filter", zzcVar.amK);
        zza(sb, i);
        sb.append("}\n");
    }

    private static void zza(StringBuilder sb, int i, zzuh.zze zzeVar) {
        if (zzeVar == null) {
            return;
        }
        zza(sb, i);
        sb.append("bundle {\n");
        zza(sb, i, "protocol_version", zzeVar.anu);
        zza(sb, i, "platform", zzeVar.anC);
        zza(sb, i, "gmp_version", zzeVar.anG);
        zza(sb, i, "uploading_gmp_version", zzeVar.anH);
        zza(sb, i, "gmp_app_id", zzeVar.aic);
        zza(sb, i, "app_id", zzeVar.zzck);
        zza(sb, i, "app_version", zzeVar.aav);
        zza(sb, i, "app_version_major", zzeVar.anP);
        zza(sb, i, "firebase_instance_id", zzeVar.aik);
        zza(sb, i, "dev_cert_hash", zzeVar.anL);
        zza(sb, i, "app_store", zzeVar.aid);
        zza(sb, i, "upload_timestamp_millis", zzeVar.anx);
        zza(sb, i, "start_timestamp_millis", zzeVar.any);
        zza(sb, i, "end_timestamp_millis", zzeVar.anz);
        zza(sb, i, "previous_bundle_start_timestamp_millis", zzeVar.anA);
        zza(sb, i, "previous_bundle_end_timestamp_millis", zzeVar.anB);
        zza(sb, i, "app_instance_id", zzeVar.anK);
        zza(sb, i, "resettable_device_id", zzeVar.anI);
        zza(sb, i, "device_id", zzeVar.anS);
        zza(sb, i, "limited_ad_tracking", zzeVar.anJ);
        zza(sb, i, "os_version", zzeVar.zzct);
        zza(sb, i, "device_model", zzeVar.anD);
        zza(sb, i, "user_default_language", zzeVar.anE);
        zza(sb, i, "time_zone_offset_minutes", zzeVar.anF);
        zza(sb, i, "bundle_sequential_index", zzeVar.anM);
        zza(sb, i, "service_upload", zzeVar.anN);
        zza(sb, i, "health_monitor", zzeVar.aig);
        zza(sb, i, zzeVar.anw);
        zza(sb, i, zzeVar.anO);
        zza(sb, i, zzeVar.anv);
        zza(sb, i);
        sb.append("}\n");
    }

    private static void zza(StringBuilder sb, int i, String str, zzuf.zzd zzdVar) {
        if (zzdVar == null) {
            return;
        }
        zza(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (zzdVar.amN != null) {
            String str2 = "UNKNOWN_COMPARISON_TYPE";
            switch (zzdVar.amN.intValue()) {
                case 1:
                    str2 = "LESS_THAN";
                    break;
                case 2:
                    str2 = "GREATER_THAN";
                    break;
                case 3:
                    str2 = "EQUAL";
                    break;
                case 4:
                    str2 = "BETWEEN";
                    break;
            }
            zza(sb, i, "comparison_type", str2);
        }
        zza(sb, i, "match_as_float", zzdVar.amO);
        zza(sb, i, "comparison_value", zzdVar.amP);
        zza(sb, i, "min_comparison_value", zzdVar.amQ);
        zza(sb, i, "max_comparison_value", zzdVar.amR);
        zza(sb, i);
        sb.append("}\n");
    }

    private static void zza(StringBuilder sb, int i, String str, zzuf.zzf zzfVar) {
        if (zzfVar == null) {
            return;
        }
        zza(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (zzfVar.amV != null) {
            String str2 = "UNKNOWN_MATCH_TYPE";
            switch (zzfVar.amV.intValue()) {
                case 1:
                    str2 = "REGEXP";
                    break;
                case 2:
                    str2 = "BEGINS_WITH";
                    break;
                case 3:
                    str2 = "ENDS_WITH";
                    break;
                case 4:
                    str2 = "PARTIAL";
                    break;
                case 5:
                    str2 = "EXACT";
                    break;
                case 6:
                    str2 = "IN_LIST";
                    break;
            }
            zza(sb, i, "match_type", str2);
        }
        zza(sb, i, "expression", zzfVar.amW);
        zza(sb, i, "case_sensitive", zzfVar.amX);
        if (zzfVar.amY.length > 0) {
            zza(sb, i + 1);
            sb.append("expression_list {\n");
            for (String str3 : zzfVar.amY) {
                zza(sb, i + 2);
                sb.append(str3);
                sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
            sb.append("}\n");
        }
        zza(sb, i);
        sb.append("}\n");
    }

    private static void zza(StringBuilder sb, int i, String str, zzuh.zzf zzfVar) {
        int i2 = 0;
        if (zzfVar == null) {
            return;
        }
        int i3 = i + 1;
        zza(sb, i3);
        sb.append(str);
        sb.append(" {\n");
        if (zzfVar.anU != null) {
            zza(sb, i3 + 1);
            sb.append("results: ");
            long[] jArr = zzfVar.anU;
            int length = jArr.length;
            int i4 = 0;
            int i5 = 0;
            while (i4 < length) {
                Long lValueOf = Long.valueOf(jArr[i4]);
                int i6 = i5 + 1;
                if (i5 != 0) {
                    sb.append(", ");
                }
                sb.append(lValueOf);
                i4++;
                i5 = i6;
            }
            sb.append('\n');
        }
        if (zzfVar.anT != null) {
            zza(sb, i3 + 1);
            sb.append("status: ");
            long[] jArr2 = zzfVar.anT;
            int length2 = jArr2.length;
            int i7 = 0;
            while (i2 < length2) {
                Long lValueOf2 = Long.valueOf(jArr2[i2]);
                int i8 = i7 + 1;
                if (i7 != 0) {
                    sb.append(", ");
                }
                sb.append(lValueOf2);
                i2++;
                i7 = i8;
            }
            sb.append('\n');
        }
        zza(sb, i3);
        sb.append("}\n");
    }

    private static void zza(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        zza(sb, i + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    private static void zza(StringBuilder sb, int i, zzuh.zza[] zzaVarArr) {
        if (zzaVarArr == null) {
            return;
        }
        int i2 = i + 1;
        for (zzuh.zza zzaVar : zzaVarArr) {
            if (zzaVar != null) {
                zza(sb, i2);
                sb.append("audience_membership {\n");
                zza(sb, i2, "audience_id", zzaVar.amz);
                zza(sb, i2, "new_audience", zzaVar.anl);
                zza(sb, i2, "current_data", zzaVar.anj);
                zza(sb, i2, "previous_data", zzaVar.ank);
                zza(sb, i2);
                sb.append("}\n");
            }
        }
    }

    private static void zza(StringBuilder sb, int i, zzuh.zzb[] zzbVarArr) {
        if (zzbVarArr == null) {
            return;
        }
        int i2 = i + 1;
        for (zzuh.zzb zzbVar : zzbVarArr) {
            if (zzbVar != null) {
                zza(sb, i2);
                sb.append("event {\n");
                zza(sb, i2, "name", zzbVar.name);
                zza(sb, i2, "timestamp_millis", zzbVar.ano);
                zza(sb, i2, "previous_timestamp_millis", zzbVar.anp);
                zza(sb, i2, "count", zzbVar.count);
                zza(sb, i2, zzbVar.ann);
                zza(sb, i2);
                sb.append("}\n");
            }
        }
    }

    private static void zza(StringBuilder sb, int i, zzuh.zzc[] zzcVarArr) {
        if (zzcVarArr == null) {
            return;
        }
        int i2 = i + 1;
        for (zzuh.zzc zzcVar : zzcVarArr) {
            if (zzcVar != null) {
                zza(sb, i2);
                sb.append("param {\n");
                zza(sb, i2, "name", zzcVar.name);
                zza(sb, i2, "string_value", zzcVar.f931zD);
                zza(sb, i2, "int_value", zzcVar.anr);
                zza(sb, i2, "double_value", zzcVar.amw);
                zza(sb, i2);
                sb.append("}\n");
            }
        }
    }

    private static void zza(StringBuilder sb, int i, zzuh.zzg[] zzgVarArr) {
        if (zzgVarArr == null) {
            return;
        }
        int i2 = i + 1;
        for (zzuh.zzg zzgVar : zzgVarArr) {
            if (zzgVar != null) {
                zza(sb, i2);
                sb.append("user_property {\n");
                zza(sb, i2, "set_timestamp_millis", zzgVar.anW);
                zza(sb, i2, "name", zzgVar.name);
                zza(sb, i2, "string_value", zzgVar.f932zD);
                zza(sb, i2, "int_value", zzgVar.anr);
                zza(sb, i2, "double_value", zzgVar.amw);
                zza(sb, i2);
                sb.append("}\n");
            }
        }
    }

    public static boolean zza(long[] jArr, int i) {
        return i < jArr.length * 64 && (jArr[i / 64] & (1 << (i % 64))) != 0;
    }

    public static long[] zza(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = 0;
            for (int i2 = 0; i2 < 64 && (i * 64) + i2 < bitSet.length(); i2++) {
                if (bitSet.get((i * 64) + i2)) {
                    jArr[i] = jArr[i] | (1 << i2);
                }
            }
        }
        return jArr;
    }

    public static boolean zzam(Bundle bundle) {
        return bundle.getLong("_c") == 1;
    }

    public static String zzb(zzuh.zzd zzdVar) {
        if (zzdVar == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        if (zzdVar.ans != null) {
            for (zzuh.zze zzeVar : zzdVar.ans) {
                if (zzeVar != null) {
                    zza(sb, 1, zzeVar);
                }
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    public static boolean zzb(Context context, String str, boolean z) {
        try {
            ActivityInfo receiverInfo = context.getPackageManager().getReceiverInfo(new ComponentName(context, str), 2);
            return receiverInfo != null && receiverInfo.enabled && (!z || receiverInfo.exported);
        } catch (PackageManager.NameNotFoundException e) {
        }
    }

    public static boolean zzbb(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return str.equals(str2);
    }

    static MessageDigest zzfa(String str) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= 2) {
                return null;
            }
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str);
                if (messageDigest != null) {
                    return messageDigest;
                }
                i = i2 + 1;
            } catch (NoSuchAlgorithmException e) {
            }
        }
    }

    public static boolean zzj(Context context, String str) {
        try {
            ServiceInfo serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context, str), 4);
            return serviceInfo != null && serviceInfo.enabled;
        } catch (PackageManager.NameNotFoundException e) {
        }
    }

    static boolean zzmj(String str) {
        com.google.android.gms.common.internal.zzab.zzhr(str);
        return str.charAt(0) != '_';
    }

    private int zzms(String str) {
        return "_ldl".equals(str) ? zzbsf().zzbqt() : zzbsf().zzbqs();
    }

    public static boolean zzmt(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    static long zzx(byte[] bArr) {
        int i = 0;
        com.google.android.gms.common.internal.zzab.zzy(bArr);
        com.google.android.gms.common.internal.zzab.zzbn(bArr.length > 0);
        long j = 0;
        for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
            j += (((long) bArr[length]) & 255) << i;
            i += 8;
        }
        return j;
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    public Bundle zza(String str, Bundle bundle, @Nullable List<String> list, boolean z) {
        int iZzmo;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = new Bundle(bundle);
        int iZzbqm = zzbsf().zzbqm();
        int i = 0;
        for (String str2 : bundle.keySet()) {
            if (list == null || !list.contains(str2)) {
                iZzmo = z ? zzmo(str2) : 0;
                if (iZzmo == 0) {
                    iZzmo = zzmp(str2);
                }
            } else {
                iZzmo = 0;
            }
            if (iZzmo != 0) {
                if (zzd(bundle2, iZzmo)) {
                    bundle2.putString("_ev", zza(str2, zzbsf().zzbqp(), true));
                }
                bundle2.remove(str2);
            } else if (!zzk(str2, bundle.get(str2)) && !"_ev".equals(str2)) {
                if (zzd(bundle2, 4)) {
                    bundle2.putString("_ev", zza(str2, zzbsf().zzbqp(), true));
                }
                bundle2.remove(str2);
            } else if (!zzmj(str2) || (i = i + 1) <= iZzbqm) {
                i = i;
            } else {
                zzbsd().zzbsv().zze(new StringBuilder(48).append("Event can't contain more then ").append(iZzbqm).append(" params").toString(), str, bundle);
                zzd(bundle2, 5);
                bundle2.remove(str2);
            }
        }
        return bundle2;
    }

    public String zza(String str, int i, boolean z) {
        if (str.length() <= i) {
            return str;
        }
        if (z) {
            return String.valueOf(str.substring(0, i)).concat("...");
        }
        return null;
    }

    public void zza(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
        } else if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (str != null) {
            zzbsd().zzbsz().zze("Not putting event parameter. Invalid value type. name, type", str, obj != null ? obj.getClass().getSimpleName() : null);
        }
    }

    public void zza(zzuh.zzc zzcVar, Object obj) {
        com.google.android.gms.common.internal.zzab.zzy(obj);
        zzcVar.f931zD = null;
        zzcVar.anr = null;
        zzcVar.amw = null;
        if (obj instanceof String) {
            zzcVar.f931zD = (String) obj;
            return;
        }
        if (obj instanceof Long) {
            zzcVar.anr = (Long) obj;
        } else if (obj instanceof Double) {
            zzcVar.amw = (Double) obj;
        } else {
            zzbsd().zzbsv().zzj("Ignoring invalid (type) event param value", obj);
        }
    }

    public void zza(zzuh.zzg zzgVar, Object obj) {
        com.google.android.gms.common.internal.zzab.zzy(obj);
        zzgVar.f932zD = null;
        zzgVar.anr = null;
        zzgVar.amw = null;
        if (obj instanceof String) {
            zzgVar.f932zD = (String) obj;
            return;
        }
        if (obj instanceof Long) {
            zzgVar.anr = (Long) obj;
        } else if (obj instanceof Double) {
            zzgVar.amw = (Double) obj;
        } else {
            zzbsd().zzbsv().zzj("Ignoring invalid (type) user attribute value", obj);
        }
    }

    boolean zza(String str, String str2, int i, Object obj) {
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
            return false;
        }
        String strValueOf = String.valueOf(obj);
        if (strValueOf.length() <= i) {
            return true;
        }
        zzbsd().zzbsx().zzd("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(strValueOf.length()));
        return false;
    }

    public byte[] zza(zzuh.zzd zzdVar) {
        try {
            byte[] bArr = new byte[zzdVar.m174aM()];
            zzapo zzapoVarZzbe = zzapo.zzbe(bArr);
            zzdVar.zza(zzapoVarZzbe);
            zzapoVarZzbe.m161az();
            return bArr;
        } catch (IOException e) {
            zzbsd().zzbsv().zzj("Data loss. Failed to serialize batch", e);
            return null;
        }
    }

    boolean zzaz(String str, String str2) {
        if (str2 == null) {
            zzbsd().zzbsv().zzj("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            zzbsd().zzbsv().zzj("Name is required and can't be empty. Type", str);
            return false;
        }
        if (!Character.isLetter(str2.charAt(0))) {
            zzbsd().zzbsv().zze("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        for (int i = 1; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if (cCharAt != '_' && !Character.isLetterOrDigit(cCharAt)) {
                zzbsd().zzbsv().zze("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
        }
        return true;
    }

    boolean zzba(String str, String str2) {
        if (str2 == null) {
            zzbsd().zzbsv().zzj("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            zzbsd().zzbsv().zzj("Name is required and can't be empty. Type", str);
            return false;
        }
        char cCharAt = str2.charAt(0);
        if (!Character.isLetter(cCharAt) && cCharAt != '_') {
            zzbsd().zzbsv().zze("Name must start with a letter or _ (underscores). Type, name", str, str2);
            return false;
        }
        for (int i = 1; i < str2.length(); i++) {
            char cCharAt2 = str2.charAt(i);
            if (cCharAt2 != '_' && !Character.isLetterOrDigit(cCharAt2)) {
                zzbsd().zzbsv().zze("Name must start with a letter or _ (underscores). Type, name", str, str2);
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ void zzbrs() {
        super.zzbrs();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzc zzbrt() {
        return super.zzbrt();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzac zzbru() {
        return super.zzbru();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzn zzbrv() {
        return super.zzbrv();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzg zzbrw() {
        return super.zzbrw();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzad zzbrx() {
        return super.zzbrx();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zze zzbry() {
        return super.zzbry();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzal zzbrz() {
        return super.zzbrz();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzv zzbsa() {
        return super.zzbsa();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzaf zzbsb() {
        return super.zzbsb();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzw zzbsc() {
        return super.zzbsc();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzp zzbsd() {
        return super.zzbsd();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzt zzbse() {
        return super.zzbse();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzd zzbsf() {
        return super.zzbsf();
    }

    boolean zzc(String str, int i, String str2) {
        if (str2 == null) {
            zzbsd().zzbsv().zzj("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() <= i) {
            return true;
        }
        zzbsd().zzbsv().zzd("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
        return false;
    }

    boolean zzc(String str, Map<String, String> map, String str2) {
        if (str2 == null) {
            zzbsd().zzbsv().zzj("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.startsWith("firebase_")) {
            zzbsd().zzbsv().zze("Name starts with reserved prefix. Type, name", str, str2);
            return false;
        }
        if (map == null || !map.containsKey(str2)) {
            return true;
        }
        zzbsd().zzbsv().zze("Name is reserved. Type, name", str, str2);
        return false;
    }

    public boolean zzd(Bundle bundle, int i) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    public void zze(int i, String str, String str2) {
        Bundle bundle = new Bundle();
        zzd(bundle, i);
        if (!TextUtils.isEmpty(str)) {
            bundle.putString(str, str2);
        }
        this.ahD.zzbru().zze("auto", "_err", bundle);
    }

    @WorkerThread
    public boolean zzeo(String str) {
        zzwu();
        if (getContext().checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        zzbsd().zzbtb().zzj("Permission not granted", str);
        return false;
    }

    public boolean zzg(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(zzyw().currentTimeMillis() - j) > j2;
    }

    public byte[] zzj(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            zzbsd().zzbsv().zzj("Failed to gzip content", e);
            throw e;
        }
    }

    public boolean zzk(String str, Object obj) {
        return zzmt(str) ? zza("param", str, zzbsf().zzbqr(), obj) : zza("param", str, zzbsf().zzbqq(), obj);
    }

    public Object zzl(String str, Object obj) {
        if ("_ev".equals(str)) {
            return zza(zzbsf().zzbqr(), obj, true);
        }
        return zza(zzmt(str) ? zzbsf().zzbqr() : zzbsf().zzbqq(), obj, false);
    }

    public int zzm(String str, Object obj) {
        return "_ldl".equals(str) ? zza("user property referrer", str, zzms(str), obj) : zza("user property", str, zzms(str), obj) ? 0 : 7;
    }

    public int zzmk(String str) {
        if (!zzaz(NotificationCompat.CATEGORY_EVENT, str)) {
            return 2;
        }
        if (zzc(NotificationCompat.CATEGORY_EVENT, AppMeasurement.zza.ahE, str)) {
            return zzc(NotificationCompat.CATEGORY_EVENT, zzbsf().zzbqn(), str) ? 0 : 2;
        }
        return 13;
    }

    public int zzml(String str) {
        if (!zzba(NotificationCompat.CATEGORY_EVENT, str)) {
            return 2;
        }
        if (zzc(NotificationCompat.CATEGORY_EVENT, AppMeasurement.zza.ahE, str)) {
            return zzc(NotificationCompat.CATEGORY_EVENT, zzbsf().zzbqn(), str) ? 0 : 2;
        }
        return 13;
    }

    public int zzmm(String str) {
        if (!zzaz("user property", str)) {
            return 6;
        }
        if (zzc("user property", AppMeasurement.zze.ahG, str)) {
            return zzc("user property", zzbsf().zzbqo(), str) ? 0 : 6;
        }
        return 15;
    }

    public int zzmn(String str) {
        if (!zzba("user property", str)) {
            return 6;
        }
        if (zzc("user property", AppMeasurement.zze.ahG, str)) {
            return zzc("user property", zzbsf().zzbqo(), str) ? 0 : 6;
        }
        return 15;
    }

    public int zzmo(String str) {
        if (!zzaz("event param", str)) {
            return 3;
        }
        if (zzc("event param", (Map<String, String>) null, str)) {
            return zzc("event param", zzbsf().zzbqp(), str) ? 0 : 3;
        }
        return 14;
    }

    public int zzmp(String str) {
        if (!zzba("event param", str)) {
            return 3;
        }
        if (zzc("event param", (Map<String, String>) null, str)) {
            return zzc("event param", zzbsf().zzbqp(), str) ? 0 : 3;
        }
        return 14;
    }

    public boolean zzmq(String str) {
        if (TextUtils.isEmpty(str)) {
            zzbsd().zzbsv().log("Measurement Service called without google_app_id");
            return false;
        }
        if (!str.startsWith("1:")) {
            zzbsd().zzbsx().zzj("Measurement Service called with unknown id version", str);
            return true;
        }
        if (zzmr(str)) {
            return true;
        }
        zzbsd().zzbsv().zzj("Invalid google_app_id. Firebase Analytics disabled. See", "https://goo.gl/FZRIUV");
        return false;
    }

    boolean zzmr(String str) {
        com.google.android.gms.common.internal.zzab.zzy(str);
        return str.matches("^1:\\d+:android:[a-f0-9]+$");
    }

    public Object zzn(String str, Object obj) {
        return "_ldl".equals(str) ? zza(zzms(str), obj, true) : zza(zzms(str), obj, false);
    }

    public byte[] zzw(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i = gZIPInputStream.read(bArr2);
                if (i <= 0) {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, i);
            }
        } catch (IOException e) {
            zzbsd().zzbsv().zzj("Failed to ungzip content", e);
            throw e;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ void zzwu() {
        super.zzwu();
    }

    public long zzy(byte[] bArr) {
        com.google.android.gms.common.internal.zzab.zzy(bArr);
        MessageDigest messageDigestZzfa = zzfa("MD5");
        if (messageDigestZzfa != null) {
            return zzx(messageDigestZzfa.digest(bArr));
        }
        zzbsd().zzbsv().log("Failed to get MD5");
        return 0L;
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ void zzyv() {
        super.zzyv();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ com.google.android.gms.common.util.zze zzyw() {
        return super.zzyw();
    }
}
