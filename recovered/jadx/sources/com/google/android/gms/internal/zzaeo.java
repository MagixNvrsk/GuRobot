package com.google.android.gms.internal;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class zzaeo {
    static HashMap<String, String> aLK;
    private static Object aLL;
    public static final Uri CONTENT_URI = Uri.parse("content://com.google.android.gsf.gservices");
    public static final Uri aLH = Uri.parse("content://com.google.android.gsf.gservices/prefix");
    public static final Pattern aLI = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
    public static final Pattern aLJ = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    static HashSet<String> aLM = new HashSet<>();

    public static long getLong(ContentResolver contentResolver, String str, long j) {
        String string = getString(contentResolver, str);
        if (string == null) {
            return j;
        }
        try {
            return Long.parseLong(string);
        } catch (NumberFormatException e) {
            return j;
        }
    }

    public static String getString(ContentResolver contentResolver, String str) {
        return zza(contentResolver, str, null);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0052 A[Catch: all -> 0x007c, TRY_LEAVE, TryCatch #2 {all -> 0x007c, blocks: (B:23:0x004c, B:29:0x005f, B:30:0x0065, B:41:0x007b, B:25:0x0052, B:31:0x0066, B:33:0x006a, B:34:0x006f), top: B:49:0x004c, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    public static String zza(ContentResolver contentResolver, String str, String str2) {
        synchronized (zzaeo.class) {
            zza(contentResolver);
            Object obj = aLL;
            if (aLK.containsKey(str)) {
                String str3 = aLK.get(str);
                if (str3 != null) {
                    str2 = str3;
                }
            } else {
                Iterator<String> it = aLM.iterator();
                while (it.hasNext()) {
                    if (str.startsWith(it.next())) {
                    }
                }
                Cursor cursorQuery = contentResolver.query(CONTENT_URI, null, null, new String[]{str}, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(1);
                            synchronized (zzaeo.class) {
                                if (obj == aLL) {
                                    aLK.put(str, string);
                                }
                            }
                            if (string != null) {
                                str2 = string;
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        } else {
                            aLK.put(str, null);
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        }
                    } catch (Throwable th) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th;
                    }
                } else {
                    aLK.put(str, null);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            }
        }
        return str2;
    }

    public static Map<String, String> zza(ContentResolver contentResolver, String... strArr) {
        Cursor cursorQuery = contentResolver.query(aLH, null, null, strArr, null);
        TreeMap treeMap = new TreeMap();
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    treeMap.put(cursorQuery.getString(0), cursorQuery.getString(1));
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            cursorQuery.close();
        }
        return treeMap;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.internal.zzaeo$1] */
    private static void zza(final ContentResolver contentResolver) {
        if (aLK == null) {
            aLK = new HashMap<>();
            aLL = new Object();
            new Thread("Gservices") { // from class: com.google.android.gms.internal.zzaeo.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    contentResolver.registerContentObserver(zzaeo.CONTENT_URI, true, new ContentObserver(new Handler(Looper.myLooper())) { // from class: com.google.android.gms.internal.zzaeo.1.1
                        @Override // android.database.ContentObserver
                        public void onChange(boolean z) {
                            synchronized (zzaeo.class) {
                                zzaeo.aLK.clear();
                                Object unused = zzaeo.aLL = new Object();
                                if (!zzaeo.aLM.isEmpty()) {
                                    zzaeo.zzb(contentResolver, (String[]) zzaeo.aLM.toArray(new String[zzaeo.aLM.size()]));
                                }
                            }
                        }
                    });
                    Looper.loop();
                }
            }.start();
        }
    }

    public static void zzb(ContentResolver contentResolver, String... strArr) {
        Map<String, String> mapZza = zza(contentResolver, strArr);
        synchronized (zzaeo.class) {
            zza(contentResolver);
            aLM.addAll(Arrays.asList(strArr));
            for (Map.Entry<String, String> entry : mapZza.entrySet()) {
                aLK.put(entry.getKey(), entry.getValue());
            }
        }
    }
}
