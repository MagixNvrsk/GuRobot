package com.google.android.gms.common.server.response;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzab;
import com.google.android.gms.common.server.converter.ConverterWrapper;
import com.google.android.gms.common.util.zzp;
import com.google.android.gms.common.util.zzq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class FastJsonResponse {

    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final com.google.android.gms.common.server.response.zza CREATOR = new com.google.android.gms.common.server.response.zza();
        private final int mVersionCode;

        /* JADX INFO: renamed from: zF */
        protected final int f440zF;

        /* JADX INFO: renamed from: zG */
        protected final boolean f441zG;

        /* JADX INFO: renamed from: zH */
        protected final int f442zH;

        /* JADX INFO: renamed from: zI */
        protected final boolean f443zI;

        /* JADX INFO: renamed from: zJ */
        protected final String f444zJ;

        /* JADX INFO: renamed from: zK */
        protected final int f445zK;

        /* JADX INFO: renamed from: zL */
        protected final Class<? extends FastJsonResponse> f446zL;

        /* JADX INFO: renamed from: zM */
        protected final String f447zM;

        /* JADX INFO: renamed from: zN */
        private FieldMappingDictionary f448zN;

        /* JADX INFO: renamed from: zO */
        private zza<I, O> f449zO;

        Field(int i, int i2, boolean z, int i3, boolean z2, String str, int i4, String str2, ConverterWrapper converterWrapper) {
            this.mVersionCode = i;
            this.f440zF = i2;
            this.f441zG = z;
            this.f442zH = i3;
            this.f443zI = z2;
            this.f444zJ = str;
            this.f445zK = i4;
            if (str2 == null) {
                this.f446zL = null;
                this.f447zM = null;
            } else {
                this.f446zL = SafeParcelResponse.class;
                this.f447zM = str2;
            }
            if (converterWrapper == null) {
                this.f449zO = null;
            } else {
                this.f449zO = (zza<I, O>) converterWrapper.zzatr();
            }
        }

        protected Field(int i, boolean z, int i2, boolean z2, String str, int i3, Class<? extends FastJsonResponse> cls, zza<I, O> zzaVar) {
            this.mVersionCode = 1;
            this.f440zF = i;
            this.f441zG = z;
            this.f442zH = i2;
            this.f443zI = z2;
            this.f444zJ = str;
            this.f445zK = i3;
            this.f446zL = cls;
            if (cls == null) {
                this.f447zM = null;
            } else {
                this.f447zM = cls.getCanonicalName();
            }
            this.f449zO = zzaVar;
        }

        public static Field zza(String str, int i, zza<?, ?> zzaVar, boolean z) {
            return new Field(zzaVar.zzatt(), z, zzaVar.zzatu(), false, str, i, null, zzaVar);
        }

        public static <T extends FastJsonResponse> Field<T, T> zza(String str, int i, Class<T> cls) {
            return new Field<>(11, false, 11, false, str, i, cls, null);
        }

        public static <T extends FastJsonResponse> Field<ArrayList<T>, ArrayList<T>> zzb(String str, int i, Class<T> cls) {
            return new Field<>(11, true, 11, true, str, i, cls, null);
        }

        public static Field<Integer, Integer> zzj(String str, int i) {
            return new Field<>(0, false, 0, false, str, i, null, null);
        }

        public static Field<Boolean, Boolean> zzk(String str, int i) {
            return new Field<>(6, false, 6, false, str, i, null, null);
        }

        public static Field<String, String> zzl(String str, int i) {
            return new Field<>(7, false, 7, false, str, i, null, null);
        }

        public I convertBack(O o) {
            return this.f449zO.convertBack(o);
        }

        public int getVersionCode() {
            return this.mVersionCode;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Field\n");
            sb.append("            versionCode=").append(this.mVersionCode).append('\n');
            sb.append("                 typeIn=").append(this.f440zF).append('\n');
            sb.append("            typeInArray=").append(this.f441zG).append('\n');
            sb.append("                typeOut=").append(this.f442zH).append('\n');
            sb.append("           typeOutArray=").append(this.f443zI).append('\n');
            sb.append("        outputFieldName=").append(this.f444zJ).append('\n');
            sb.append("      safeParcelFieldId=").append(this.f445zK).append('\n');
            sb.append("       concreteTypeName=").append(zzaud()).append('\n');
            if (zzauc() != null) {
                sb.append("     concreteType.class=").append(zzauc().getCanonicalName()).append('\n');
            }
            sb.append("          converterName=").append(this.f449zO == null ? "null" : this.f449zO.getClass().getCanonicalName()).append('\n');
            return sb.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            com.google.android.gms.common.server.response.zza zzaVar = CREATOR;
            com.google.android.gms.common.server.response.zza.zza(this, parcel, i);
        }

        public void zza(FieldMappingDictionary fieldMappingDictionary) {
            this.f448zN = fieldMappingDictionary;
        }

        public int zzatt() {
            return this.f440zF;
        }

        public int zzatu() {
            return this.f442zH;
        }

        public boolean zzaty() {
            return this.f441zG;
        }

        public boolean zzatz() {
            return this.f443zI;
        }

        public String zzaua() {
            return this.f444zJ;
        }

        public int zzaub() {
            return this.f445zK;
        }

        public Class<? extends FastJsonResponse> zzauc() {
            return this.f446zL;
        }

        String zzaud() {
            if (this.f447zM == null) {
                return null;
            }
            return this.f447zM;
        }

        public boolean zzaue() {
            return this.f449zO != null;
        }

        ConverterWrapper zzauf() {
            if (this.f449zO == null) {
                return null;
            }
            return ConverterWrapper.zza(this.f449zO);
        }

        public Map<String, Field<?, ?>> zzaug() {
            zzab.zzy(this.f447zM);
            zzab.zzy(this.f448zN);
            return this.f448zN.zzhw(this.f447zM);
        }
    }

    public interface zza<I, O> {
        I convertBack(O o);

        int zzatt();

        int zzatu();
    }

    private void zza(StringBuilder sb, Field field, Object obj) {
        if (field.zzatt() == 11) {
            sb.append(field.zzauc().cast(obj).toString());
        } else {
            if (field.zzatt() != 7) {
                sb.append(obj);
                return;
            }
            sb.append("\"");
            sb.append(zzp.zzia((String) obj));
            sb.append("\"");
        }
    }

    private void zza(StringBuilder sb, Field field, ArrayList<Object> arrayList) {
        sb.append("[");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(",");
            }
            Object obj = arrayList.get(i);
            if (obj != null) {
                zza(sb, field, obj);
            }
        }
        sb.append("]");
    }

    public String toString() {
        Map<String, Field<?, ?>> mapZzatv = zzatv();
        StringBuilder sb = new StringBuilder(100);
        for (String str : mapZzatv.keySet()) {
            Field<?, ?> field = mapZzatv.get(str);
            if (zza(field)) {
                Object objZza = zza(field, zzb(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"").append(str).append("\":");
                if (objZza != null) {
                    switch (field.zzatu()) {
                        case 8:
                            sb.append("\"").append(com.google.android.gms.common.util.zzc.zzp((byte[]) objZza)).append("\"");
                            break;
                        case 9:
                            sb.append("\"").append(com.google.android.gms.common.util.zzc.zzq((byte[]) objZza)).append("\"");
                            break;
                        case 10:
                            zzq.zza(sb, (HashMap) objZza);
                            break;
                        default:
                            if (field.zzaty()) {
                                zza(sb, (Field) field, (ArrayList<Object>) objZza);
                            } else {
                                zza(sb, field, objZza);
                            }
                            break;
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        if (sb.length() > 0) {
            sb.append("}");
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected <O, I> I zza(Field<I, O> field, Object obj) {
        return ((Field) field).f449zO != null ? field.convertBack(obj) : obj;
    }

    protected boolean zza(Field field) {
        if (field.zzatu() == 11) {
            return field.zzatz() ? zzhv(field.zzaua()) : zzhu(field.zzaua());
        }
        return zzht(field.zzaua());
    }

    public abstract Map<String, Field<?, ?>> zzatv();

    public HashMap<String, Object> zzatw() {
        return null;
    }

    public HashMap<String, Object> zzatx() {
        return null;
    }

    protected Object zzb(Field field) {
        String strZzaua = field.zzaua();
        if (field.zzauc() == null) {
            return zzhs(field.zzaua());
        }
        zzab.zza(zzhs(field.zzaua()) == null, "Concrete field shouldn't be value object: %s", field.zzaua());
        HashMap<String, Object> mapZzatx = field.zzatz() ? zzatx() : zzatw();
        if (mapZzatx != null) {
            return mapZzatx.get(strZzaua);
        }
        try {
            char upperCase = Character.toUpperCase(strZzaua.charAt(0));
            String strValueOf = String.valueOf(strZzaua.substring(1));
            return getClass().getMethod(new StringBuilder(String.valueOf(strValueOf).length() + 4).append("get").append(upperCase).append(strValueOf).toString(), new Class[0]).invoke(this, new Object[0]);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    protected abstract Object zzhs(String str);

    protected abstract boolean zzht(String str);

    protected boolean zzhu(String str) {
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    protected boolean zzhv(String str) {
        throw new UnsupportedOperationException("Concrete type arrays not supported");
    }
}
