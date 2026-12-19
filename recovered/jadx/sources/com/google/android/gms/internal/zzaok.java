package com.google.android.gms.internal;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class zzaok {
    public static final zzanh<Class> bfX = new zzanh<Class>() { // from class: com.google.android.gms.internal.zzaok.1
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Class cls) throws IOException {
            if (cls == null) {
                zzaooVar.mo125l();
            } else {
                String strValueOf = String.valueOf(cls.getName());
                throw new UnsupportedOperationException(new StringBuilder(String.valueOf(strValueOf).length() + 76).append("Attempted to serialize java.lang.Class: ").append(strValueOf).append(". Forgot to register a type adapter?").toString());
            }
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzo, reason: merged with bridge method [inline-methods] */
        public Class zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() != zzaon.NULL) {
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            }
            zzaomVar.nextNull();
            return null;
        }
    };
    public static final zzani bfY = zza(Class.class, bfX);
    public static final zzanh<BitSet> bfZ = new zzanh<BitSet>() { // from class: com.google.android.gms.internal.zzaok.12
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, BitSet bitSet) throws IOException {
            if (bitSet == null) {
                zzaooVar.mo125l();
                return;
            }
            zzaooVar.mo121h();
            for (int i = 0; i < bitSet.length(); i++) {
                zzaooVar.zzcr(bitSet.get(i) ? 1 : 0);
            }
            zzaooVar.mo122i();
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzx, reason: merged with bridge method [inline-methods] */
        public BitSet zzb(zzaom zzaomVar) throws IOException {
            boolean zNextBoolean;
            if (zzaomVar.mo117b() == zzaon.NULL) {
                zzaomVar.nextNull();
                return null;
            }
            BitSet bitSet = new BitSet();
            zzaomVar.beginArray();
            zzaon zzaonVarMo117b = zzaomVar.mo117b();
            int i = 0;
            while (zzaonVarMo117b != zzaon.END_ARRAY) {
                switch (C082826.bfK[zzaonVarMo117b.ordinal()]) {
                    case 1:
                        zNextBoolean = zzaomVar.nextInt() != 0;
                        break;
                    case 2:
                        zNextBoolean = zzaomVar.nextBoolean();
                        break;
                    case 3:
                        String strNextString = zzaomVar.nextString();
                        try {
                            zNextBoolean = Integer.parseInt(strNextString) != 0;
                        } catch (NumberFormatException e) {
                            String strValueOf = String.valueOf(strNextString);
                            throw new zzane(strValueOf.length() != 0 ? "Error: Expecting: bitset number value (1, 0), Found: ".concat(strValueOf) : new String("Error: Expecting: bitset number value (1, 0), Found: "));
                        }
                        break;
                    default:
                        String strValueOf2 = String.valueOf(zzaonVarMo117b);
                        throw new zzane(new StringBuilder(String.valueOf(strValueOf2).length() + 27).append("Invalid bitset value type: ").append(strValueOf2).toString());
                }
                if (zNextBoolean) {
                    bitSet.set(i);
                }
                i++;
                zzaonVarMo117b = zzaomVar.mo117b();
            }
            zzaomVar.endArray();
            return bitSet;
        }
    };
    public static final zzani bga = zza(BitSet.class, bfZ);
    public static final zzanh<Boolean> bgb = new zzanh<Boolean>() { // from class: com.google.android.gms.internal.zzaok.23
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Boolean bool) throws IOException {
            if (bool == null) {
                zzaooVar.mo125l();
            } else {
                zzaooVar.zzda(bool.booleanValue());
            }
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzae, reason: merged with bridge method [inline-methods] */
        public Boolean zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() != zzaon.NULL) {
                return zzaomVar.mo117b() == zzaon.STRING ? Boolean.valueOf(Boolean.parseBoolean(zzaomVar.nextString())) : Boolean.valueOf(zzaomVar.nextBoolean());
            }
            zzaomVar.nextNull();
            return null;
        }
    };
    public static final zzanh<Boolean> bgc = new zzanh<Boolean>() { // from class: com.google.android.gms.internal.zzaok.27
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Boolean bool) throws IOException {
            zzaooVar.zzts(bool == null ? "null" : bool.toString());
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzae, reason: merged with bridge method [inline-methods] */
        public Boolean zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() != zzaon.NULL) {
                return Boolean.valueOf(zzaomVar.nextString());
            }
            zzaomVar.nextNull();
            return null;
        }
    };
    public static final zzani bgd = zza(Boolean.TYPE, Boolean.class, bgb);
    public static final zzanh<Number> bge = new zzanh<Number>() { // from class: com.google.android.gms.internal.zzaok.28
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Number number) throws IOException {
            zzaooVar.zza(number);
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
        public Number zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() == zzaon.NULL) {
                zzaomVar.nextNull();
                return null;
            }
            try {
                return Byte.valueOf((byte) zzaomVar.nextInt());
            } catch (NumberFormatException e) {
                throw new zzane(e);
            }
        }
    };
    public static final zzani bgf = zza(Byte.TYPE, Byte.class, bge);
    public static final zzanh<Number> bgg = new zzanh<Number>() { // from class: com.google.android.gms.internal.zzaok.29
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Number number) throws IOException {
            zzaooVar.zza(number);
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
        public Number zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() == zzaon.NULL) {
                zzaomVar.nextNull();
                return null;
            }
            try {
                return Short.valueOf((short) zzaomVar.nextInt());
            } catch (NumberFormatException e) {
                throw new zzane(e);
            }
        }
    };
    public static final zzani bgh = zza(Short.TYPE, Short.class, bgg);
    public static final zzanh<Number> bgi = new zzanh<Number>() { // from class: com.google.android.gms.internal.zzaok.30
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Number number) throws IOException {
            zzaooVar.zza(number);
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
        public Number zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() == zzaon.NULL) {
                zzaomVar.nextNull();
                return null;
            }
            try {
                return Integer.valueOf(zzaomVar.nextInt());
            } catch (NumberFormatException e) {
                throw new zzane(e);
            }
        }
    };
    public static final zzani bgj = zza(Integer.TYPE, Integer.class, bgi);
    public static final zzanh<Number> bgk = new zzanh<Number>() { // from class: com.google.android.gms.internal.zzaok.31
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Number number) throws IOException {
            zzaooVar.zza(number);
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
        public Number zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() == zzaon.NULL) {
                zzaomVar.nextNull();
                return null;
            }
            try {
                return Long.valueOf(zzaomVar.nextLong());
            } catch (NumberFormatException e) {
                throw new zzane(e);
            }
        }
    };
    public static final zzanh<Number> bgl = new zzanh<Number>() { // from class: com.google.android.gms.internal.zzaok.32
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Number number) throws IOException {
            zzaooVar.zza(number);
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
        public Number zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() != zzaon.NULL) {
                return Float.valueOf((float) zzaomVar.nextDouble());
            }
            zzaomVar.nextNull();
            return null;
        }
    };
    public static final zzanh<Number> bgm = new zzanh<Number>() { // from class: com.google.android.gms.internal.zzaok.2
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Number number) throws IOException {
            zzaooVar.zza(number);
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
        public Number zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() != zzaon.NULL) {
                return Double.valueOf(zzaomVar.nextDouble());
            }
            zzaomVar.nextNull();
            return null;
        }
    };
    public static final zzanh<Number> bgn = new zzanh<Number>() { // from class: com.google.android.gms.internal.zzaok.3
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Number number) throws IOException {
            zzaooVar.zza(number);
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
        public Number zzb(zzaom zzaomVar) throws IOException {
            zzaon zzaonVarMo117b = zzaomVar.mo117b();
            switch (zzaonVarMo117b) {
                case NUMBER:
                    return new zzans(zzaomVar.nextString());
                case BOOLEAN:
                case STRING:
                default:
                    String strValueOf = String.valueOf(zzaonVarMo117b);
                    throw new zzane(new StringBuilder(String.valueOf(strValueOf).length() + 23).append("Expecting number, got: ").append(strValueOf).toString());
                case NULL:
                    zzaomVar.nextNull();
                    return null;
            }
        }
    };
    public static final zzani bgo = zza(Number.class, bgn);
    public static final zzanh<Character> bgp = new zzanh<Character>() { // from class: com.google.android.gms.internal.zzaok.4
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Character ch) throws IOException {
            zzaooVar.zzts(ch == null ? null : String.valueOf(ch));
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzp, reason: merged with bridge method [inline-methods] */
        public Character zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() == zzaon.NULL) {
                zzaomVar.nextNull();
                return null;
            }
            String strNextString = zzaomVar.nextString();
            if (strNextString.length() == 1) {
                return Character.valueOf(strNextString.charAt(0));
            }
            String strValueOf = String.valueOf(strNextString);
            throw new zzane(strValueOf.length() != 0 ? "Expecting character, got: ".concat(strValueOf) : new String("Expecting character, got: "));
        }
    };
    public static final zzani bgq = zza(Character.TYPE, Character.class, bgp);
    public static final zzanh<String> bgr = new zzanh<String>() { // from class: com.google.android.gms.internal.zzaok.5
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, String str) throws IOException {
            zzaooVar.zzts(str);
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzq, reason: merged with bridge method [inline-methods] */
        public String zzb(zzaom zzaomVar) throws IOException {
            zzaon zzaonVarMo117b = zzaomVar.mo117b();
            if (zzaonVarMo117b != zzaon.NULL) {
                return zzaonVarMo117b == zzaon.BOOLEAN ? Boolean.toString(zzaomVar.nextBoolean()) : zzaomVar.nextString();
            }
            zzaomVar.nextNull();
            return null;
        }
    };
    public static final zzanh<BigDecimal> bgs = new zzanh<BigDecimal>() { // from class: com.google.android.gms.internal.zzaok.6
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, BigDecimal bigDecimal) throws IOException {
            zzaooVar.zza(bigDecimal);
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzr, reason: merged with bridge method [inline-methods] */
        public BigDecimal zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() == zzaon.NULL) {
                zzaomVar.nextNull();
                return null;
            }
            try {
                return new BigDecimal(zzaomVar.nextString());
            } catch (NumberFormatException e) {
                throw new zzane(e);
            }
        }
    };
    public static final zzanh<BigInteger> bgt = new zzanh<BigInteger>() { // from class: com.google.android.gms.internal.zzaok.7
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, BigInteger bigInteger) throws IOException {
            zzaooVar.zza(bigInteger);
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzs, reason: merged with bridge method [inline-methods] */
        public BigInteger zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() == zzaon.NULL) {
                zzaomVar.nextNull();
                return null;
            }
            try {
                return new BigInteger(zzaomVar.nextString());
            } catch (NumberFormatException e) {
                throw new zzane(e);
            }
        }
    };
    public static final zzani bgu = zza(String.class, bgr);
    public static final zzanh<StringBuilder> bgv = new zzanh<StringBuilder>() { // from class: com.google.android.gms.internal.zzaok.8
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, StringBuilder sb) throws IOException {
            zzaooVar.zzts(sb == null ? null : sb.toString());
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzt, reason: merged with bridge method [inline-methods] */
        public StringBuilder zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() != zzaon.NULL) {
                return new StringBuilder(zzaomVar.nextString());
            }
            zzaomVar.nextNull();
            return null;
        }
    };
    public static final zzani bgw = zza(StringBuilder.class, bgv);
    public static final zzanh<StringBuffer> bgx = new zzanh<StringBuffer>() { // from class: com.google.android.gms.internal.zzaok.9
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, StringBuffer stringBuffer) throws IOException {
            zzaooVar.zzts(stringBuffer == null ? null : stringBuffer.toString());
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzu, reason: merged with bridge method [inline-methods] */
        public StringBuffer zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() != zzaon.NULL) {
                return new StringBuffer(zzaomVar.nextString());
            }
            zzaomVar.nextNull();
            return null;
        }
    };
    public static final zzani bgy = zza(StringBuffer.class, bgx);
    public static final zzanh<URL> bgz = new zzanh<URL>() { // from class: com.google.android.gms.internal.zzaok.10
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, URL url) throws IOException {
            zzaooVar.zzts(url == null ? null : url.toExternalForm());
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzv, reason: merged with bridge method [inline-methods] */
        public URL zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() == zzaon.NULL) {
                zzaomVar.nextNull();
                return null;
            }
            String strNextString = zzaomVar.nextString();
            if ("null".equals(strNextString)) {
                return null;
            }
            return new URL(strNextString);
        }
    };
    public static final zzani bgA = zza(URL.class, bgz);
    public static final zzanh<URI> bgB = new zzanh<URI>() { // from class: com.google.android.gms.internal.zzaok.11
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, URI uri) throws IOException {
            zzaooVar.zzts(uri == null ? null : uri.toASCIIString());
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzw, reason: merged with bridge method [inline-methods] */
        public URI zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() == zzaon.NULL) {
                zzaomVar.nextNull();
                return null;
            }
            try {
                String strNextString = zzaomVar.nextString();
                if ("null".equals(strNextString)) {
                    return null;
                }
                return new URI(strNextString);
            } catch (URISyntaxException e) {
                throw new zzamw(e);
            }
        }
    };
    public static final zzani bgC = zza(URI.class, bgB);
    public static final zzanh<InetAddress> bgD = new zzanh<InetAddress>() { // from class: com.google.android.gms.internal.zzaok.13
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, InetAddress inetAddress) throws IOException {
            zzaooVar.zzts(inetAddress == null ? null : inetAddress.getHostAddress());
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzy, reason: merged with bridge method [inline-methods] */
        public InetAddress zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() != zzaon.NULL) {
                return InetAddress.getByName(zzaomVar.nextString());
            }
            zzaomVar.nextNull();
            return null;
        }
    };
    public static final zzani bgE = zzb(InetAddress.class, bgD);
    public static final zzanh<UUID> bgF = new zzanh<UUID>() { // from class: com.google.android.gms.internal.zzaok.14
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, UUID uuid) throws IOException {
            zzaooVar.zzts(uuid == null ? null : uuid.toString());
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzz, reason: merged with bridge method [inline-methods] */
        public UUID zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() != zzaon.NULL) {
                return UUID.fromString(zzaomVar.nextString());
            }
            zzaomVar.nextNull();
            return null;
        }
    };
    public static final zzani bgG = zza(UUID.class, bgF);
    public static final zzani bgH = new zzani() { // from class: com.google.android.gms.internal.zzaok.15
        @Override // com.google.android.gms.internal.zzani
        public <T> zzanh<T> zza(zzamp zzampVar, zzaol<T> zzaolVar) {
            if (zzaolVar.m126m() != Timestamp.class) {
                return null;
            }
            final zzanh<T> zzanhVarZzk = zzampVar.zzk(Date.class);
            return (zzanh<T>) new zzanh<Timestamp>() { // from class: com.google.android.gms.internal.zzaok.15.1
                @Override // com.google.android.gms.internal.zzanh
                public void zza(zzaoo zzaooVar, Timestamp timestamp) throws IOException {
                    zzanhVarZzk.zza(zzaooVar, timestamp);
                }

                @Override // com.google.android.gms.internal.zzanh
                /* JADX INFO: renamed from: zzaa, reason: merged with bridge method [inline-methods] */
                public Timestamp zzb(zzaom zzaomVar) throws IOException {
                    Date date = (Date) zzanhVarZzk.zzb(zzaomVar);
                    if (date != null) {
                        return new Timestamp(date.getTime());
                    }
                    return null;
                }
            };
        }
    };
    public static final zzanh<Calendar> bgI = new zzanh<Calendar>() { // from class: com.google.android.gms.internal.zzaok.16
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                zzaooVar.mo125l();
                return;
            }
            zzaooVar.mo123j();
            zzaooVar.zztr("year");
            zzaooVar.zzcr(calendar.get(1));
            zzaooVar.zztr("month");
            zzaooVar.zzcr(calendar.get(2));
            zzaooVar.zztr("dayOfMonth");
            zzaooVar.zzcr(calendar.get(5));
            zzaooVar.zztr("hourOfDay");
            zzaooVar.zzcr(calendar.get(11));
            zzaooVar.zztr("minute");
            zzaooVar.zzcr(calendar.get(12));
            zzaooVar.zztr("second");
            zzaooVar.zzcr(calendar.get(13));
            zzaooVar.mo124k();
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzab, reason: merged with bridge method [inline-methods] */
        public Calendar zzb(zzaom zzaomVar) throws IOException {
            int i = 0;
            if (zzaomVar.mo117b() == zzaon.NULL) {
                zzaomVar.nextNull();
                return null;
            }
            zzaomVar.beginObject();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (zzaomVar.mo117b() != zzaon.END_OBJECT) {
                String strNextName = zzaomVar.nextName();
                int iNextInt = zzaomVar.nextInt();
                if ("year".equals(strNextName)) {
                    i6 = iNextInt;
                } else if ("month".equals(strNextName)) {
                    i5 = iNextInt;
                } else if ("dayOfMonth".equals(strNextName)) {
                    i4 = iNextInt;
                } else if ("hourOfDay".equals(strNextName)) {
                    i3 = iNextInt;
                } else if ("minute".equals(strNextName)) {
                    i2 = iNextInt;
                } else if ("second".equals(strNextName)) {
                    i = iNextInt;
                }
            }
            zzaomVar.endObject();
            return new GregorianCalendar(i6, i5, i4, i3, i2, i);
        }
    };
    public static final zzani bgJ = zzb(Calendar.class, GregorianCalendar.class, bgI);
    public static final zzanh<Locale> bgK = new zzanh<Locale>() { // from class: com.google.android.gms.internal.zzaok.17
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, Locale locale) throws IOException {
            zzaooVar.zzts(locale == null ? null : locale.toString());
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzac, reason: merged with bridge method [inline-methods] */
        public Locale zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() == zzaon.NULL) {
                zzaomVar.nextNull();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(zzaomVar.nextString(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }
    };
    public static final zzani bgL = zza(Locale.class, bgK);
    public static final zzanh<zzamv> bgM = new zzanh<zzamv>() { // from class: com.google.android.gms.internal.zzaok.18
        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, zzamv zzamvVar) throws IOException {
            if (zzamvVar == null || zzamvVar.zzczj()) {
                zzaooVar.mo125l();
                return;
            }
            if (zzamvVar.zzczi()) {
                zzanb zzanbVarZzczm = zzamvVar.zzczm();
                if (zzanbVarZzczm.zzczp()) {
                    zzaooVar.zza(zzanbVarZzczm.zzcze());
                    return;
                } else if (zzanbVarZzczm.zzczo()) {
                    zzaooVar.zzda(zzanbVarZzczm.getAsBoolean());
                    return;
                } else {
                    zzaooVar.zzts(zzanbVarZzczm.zzczf());
                    return;
                }
            }
            if (zzamvVar.zzczg()) {
                zzaooVar.mo121h();
                Iterator<zzamv> it = zzamvVar.zzczl().iterator();
                while (it.hasNext()) {
                    zza(zzaooVar, it.next());
                }
                zzaooVar.mo122i();
                return;
            }
            if (!zzamvVar.zzczh()) {
                String strValueOf = String.valueOf(zzamvVar.getClass());
                throw new IllegalArgumentException(new StringBuilder(String.valueOf(strValueOf).length() + 15).append("Couldn't write ").append(strValueOf).toString());
            }
            zzaooVar.mo123j();
            for (Map.Entry<String, zzamv> entry : zzamvVar.zzczk().entrySet()) {
                zzaooVar.zztr(entry.getKey());
                zza(zzaooVar, entry.getValue());
            }
            zzaooVar.mo124k();
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzad, reason: merged with bridge method [inline-methods] */
        public zzamv zzb(zzaom zzaomVar) throws IOException {
            switch (C082826.bfK[zzaomVar.mo117b().ordinal()]) {
                case 1:
                    return new zzanb(new zzans(zzaomVar.nextString()));
                case 2:
                    return new zzanb(Boolean.valueOf(zzaomVar.nextBoolean()));
                case 3:
                    return new zzanb(zzaomVar.nextString());
                case 4:
                    zzaomVar.nextNull();
                    return zzamx.bei;
                case 5:
                    zzams zzamsVar = new zzams();
                    zzaomVar.beginArray();
                    while (zzaomVar.hasNext()) {
                        zzamsVar.zzc((zzamv) zzb(zzaomVar));
                    }
                    zzaomVar.endArray();
                    return zzamsVar;
                case 6:
                    zzamy zzamyVar = new zzamy();
                    zzaomVar.beginObject();
                    while (zzaomVar.hasNext()) {
                        zzamyVar.zza(zzaomVar.nextName(), (zzamv) zzb(zzaomVar));
                    }
                    zzaomVar.endObject();
                    return zzamyVar;
                default:
                    throw new IllegalArgumentException();
            }
        }
    };
    public static final zzani bgN = zzb(zzamv.class, bgM);
    public static final zzani bgO = new zzani() { // from class: com.google.android.gms.internal.zzaok.19
        @Override // com.google.android.gms.internal.zzani
        public <T> zzanh<T> zza(zzamp zzampVar, zzaol<T> zzaolVar) {
            Class<? super T> clsM126m = zzaolVar.m126m();
            if (!Enum.class.isAssignableFrom(clsM126m) || clsM126m == Enum.class) {
                return null;
            }
            if (!clsM126m.isEnum()) {
                clsM126m = clsM126m.getSuperclass();
            }
            return new zza(clsM126m);
        }
    };

    private static final class zza<T extends Enum<T>> extends zzanh<T> {
        private final Map<String, T> bgY = new HashMap();
        private final Map<T, String> bgZ = new HashMap();

        public zza(Class<T> cls) {
            try {
                for (T t : cls.getEnumConstants()) {
                    String strName = t.name();
                    zzank zzankVar = (zzank) cls.getField(strName).getAnnotation(zzank.class);
                    if (zzankVar != null) {
                        strName = zzankVar.value();
                        String[] strArrZzczs = zzankVar.zzczs();
                        for (String str : strArrZzczs) {
                            this.bgY.put(str, t);
                        }
                    }
                    String str2 = strName;
                    this.bgY.put(str2, t);
                    this.bgZ.put(t, str2);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError();
            }
        }

        @Override // com.google.android.gms.internal.zzanh
        public void zza(zzaoo zzaooVar, T t) throws IOException {
            zzaooVar.zzts(t == null ? null : this.bgZ.get(t));
        }

        @Override // com.google.android.gms.internal.zzanh
        /* JADX INFO: renamed from: zzaf, reason: merged with bridge method [inline-methods] */
        public T zzb(zzaom zzaomVar) throws IOException {
            if (zzaomVar.mo117b() != zzaon.NULL) {
                return this.bgY.get(zzaomVar.nextString());
            }
            zzaomVar.nextNull();
            return null;
        }
    }

    public static <TT> zzani zza(final zzaol<TT> zzaolVar, final zzanh<TT> zzanhVar) {
        return new zzani() { // from class: com.google.android.gms.internal.zzaok.20
            @Override // com.google.android.gms.internal.zzani
            public <T> zzanh<T> zza(zzamp zzampVar, zzaol<T> zzaolVar2) {
                if (zzaolVar2.equals(zzaolVar)) {
                    return zzanhVar;
                }
                return null;
            }
        };
    }

    public static <TT> zzani zza(final Class<TT> cls, final zzanh<TT> zzanhVar) {
        return new zzani() { // from class: com.google.android.gms.internal.zzaok.21
            public String toString() {
                String strValueOf = String.valueOf(cls.getName());
                String strValueOf2 = String.valueOf(zzanhVar);
                return new StringBuilder(String.valueOf(strValueOf).length() + 23 + String.valueOf(strValueOf2).length()).append("Factory[type=").append(strValueOf).append(",adapter=").append(strValueOf2).append("]").toString();
            }

            @Override // com.google.android.gms.internal.zzani
            public <T> zzanh<T> zza(zzamp zzampVar, zzaol<T> zzaolVar) {
                if (zzaolVar.m126m() == cls) {
                    return zzanhVar;
                }
                return null;
            }
        };
    }

    public static <TT> zzani zza(final Class<TT> cls, final Class<TT> cls2, final zzanh<? super TT> zzanhVar) {
        return new zzani() { // from class: com.google.android.gms.internal.zzaok.22
            public String toString() {
                String strValueOf = String.valueOf(cls2.getName());
                String strValueOf2 = String.valueOf(cls.getName());
                String strValueOf3 = String.valueOf(zzanhVar);
                return new StringBuilder(String.valueOf(strValueOf).length() + 24 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length()).append("Factory[type=").append(strValueOf).append("+").append(strValueOf2).append(",adapter=").append(strValueOf3).append("]").toString();
            }

            @Override // com.google.android.gms.internal.zzani
            public <T> zzanh<T> zza(zzamp zzampVar, zzaol<T> zzaolVar) {
                Class<? super T> clsM126m = zzaolVar.m126m();
                if (clsM126m == cls || clsM126m == cls2) {
                    return zzanhVar;
                }
                return null;
            }
        };
    }

    public static <TT> zzani zzb(final Class<TT> cls, final zzanh<TT> zzanhVar) {
        return new zzani() { // from class: com.google.android.gms.internal.zzaok.25
            public String toString() {
                String strValueOf = String.valueOf(cls.getName());
                String strValueOf2 = String.valueOf(zzanhVar);
                return new StringBuilder(String.valueOf(strValueOf).length() + 32 + String.valueOf(strValueOf2).length()).append("Factory[typeHierarchy=").append(strValueOf).append(",adapter=").append(strValueOf2).append("]").toString();
            }

            @Override // com.google.android.gms.internal.zzani
            public <T> zzanh<T> zza(zzamp zzampVar, zzaol<T> zzaolVar) {
                if (cls.isAssignableFrom(zzaolVar.m126m())) {
                    return zzanhVar;
                }
                return null;
            }
        };
    }

    public static <TT> zzani zzb(final Class<TT> cls, final Class<? extends TT> cls2, final zzanh<? super TT> zzanhVar) {
        return new zzani() { // from class: com.google.android.gms.internal.zzaok.24
            public String toString() {
                String strValueOf = String.valueOf(cls.getName());
                String strValueOf2 = String.valueOf(cls2.getName());
                String strValueOf3 = String.valueOf(zzanhVar);
                return new StringBuilder(String.valueOf(strValueOf).length() + 24 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length()).append("Factory[type=").append(strValueOf).append("+").append(strValueOf2).append(",adapter=").append(strValueOf3).append("]").toString();
            }

            @Override // com.google.android.gms.internal.zzani
            public <T> zzanh<T> zza(zzamp zzampVar, zzaol<T> zzaolVar) {
                Class<? super T> clsM126m = zzaolVar.m126m();
                if (clsM126m == cls || clsM126m == cls2) {
                    return zzanhVar;
                }
                return null;
            }
        };
    }
}
