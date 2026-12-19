package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.common.util.UriUtil;
import com.google.android.gms.internal.zzapn;
import com.google.android.gms.internal.zzapo;
import com.google.android.gms.internal.zzuf;
import com.google.android.gms.internal.zzuh;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
class zze extends zzaa {
    private static final Map<String, String> aim = new ArrayMap(16);
    private final zzc ain;
    private final zzah aio;

    public static class zza {
        long aip;
        long aiq;
        long air;
        long ais;
    }

    interface zzb {
        boolean zza(long j, zzuh.zzb zzbVar);

        void zzc(zzuh.zze zzeVar);
    }

    private class zzc extends SQLiteOpenHelper {
        zzc(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        }

        @WorkerThread
        private void zza(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, Map<String, String> map) throws SQLiteException {
            if (!zza(sQLiteDatabase, str)) {
                sQLiteDatabase.execSQL(str2);
            }
            try {
                zza(sQLiteDatabase, str, str3, map);
            } catch (SQLiteException e) {
                zze.this.zzbsd().zzbsv().zzj("Failed to verify columns on table that was just created", str);
                throw e;
            }
        }

        @WorkerThread
        private void zza(SQLiteDatabase sQLiteDatabase, String str, String str2, Map<String, String> map) throws SQLiteException {
            Set<String> setZzb = zzb(sQLiteDatabase, str);
            for (String str3 : str2.split(",")) {
                if (!setZzb.remove(str3)) {
                    throw new SQLiteException(new StringBuilder(String.valueOf(str).length() + 35 + String.valueOf(str3).length()).append("Table ").append(str).append(" is missing required column: ").append(str3).toString());
                }
            }
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!setZzb.remove(entry.getKey())) {
                        sQLiteDatabase.execSQL(entry.getValue());
                    }
                }
            }
            if (!setZzb.isEmpty()) {
                throw new SQLiteException(new StringBuilder(String.valueOf(str).length() + 30).append("Table ").append(str).append(" table has extra columns").toString());
            }
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0041  */
        @WorkerThread
        private boolean zza(SQLiteDatabase sQLiteDatabase, String str) throws Throwable {
            Cursor cursorQuery;
            Cursor cursor = null;
            try {
                cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                try {
                    try {
                        boolean zMoveToFirst = cursorQuery.moveToFirst();
                        if (cursorQuery == null) {
                            return zMoveToFirst;
                        }
                        cursorQuery.close();
                        return zMoveToFirst;
                    } catch (SQLiteException e) {
                        e = e;
                        zze.this.zzbsd().zzbsx().zze("Error querying for table", str, e);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        }

        @WorkerThread
        private Set<String> zzb(SQLiteDatabase sQLiteDatabase, String str) {
            HashSet hashSet = new HashSet();
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(new StringBuilder(String.valueOf(str).length() + 22).append("SELECT * FROM ").append(str).append(" LIMIT 0").toString(), null);
            try {
                Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
                return hashSet;
            } finally {
                cursorRawQuery.close();
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        @WorkerThread
        public SQLiteDatabase getWritableDatabase() {
            if (!zze.this.aio.zzx(zze.this.zzbsf().zzbra())) {
                throw new SQLiteException("Database open failed");
            }
            try {
                return super.getWritableDatabase();
            } catch (SQLiteException e) {
                zze.this.aio.start();
                zze.this.zzbsd().zzbsv().log("Opening the database failed, dropping and recreating it");
                zze.this.getContext().getDatabasePath(zze.this.zzaab()).delete();
                try {
                    SQLiteDatabase writableDatabase = super.getWritableDatabase();
                    zze.this.aio.clear();
                    return writableDatabase;
                } catch (SQLiteException e2) {
                    zze.this.zzbsd().zzbsv().zzj("Failed to open freshly created database", e2);
                    throw e2;
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        @WorkerThread
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            if (Build.VERSION.SDK_INT >= 9) {
                File file = new File(sQLiteDatabase.getPath());
                file.setReadable(false, false);
                file.setWritable(false, false);
                file.setReadable(true, true);
                file.setWritable(true, true);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        @WorkerThread
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (Build.VERSION.SDK_INT < 15) {
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA journal_mode=memory", null);
                try {
                    cursorRawQuery.moveToFirst();
                    cursorRawQuery.close();
                } catch (Throwable th) {
                    cursorRawQuery.close();
                    throw th;
                }
            }
            zza(sQLiteDatabase, "events", "CREATE TABLE IF NOT EXISTS events ( app_id TEXT NOT NULL, name TEXT NOT NULL, lifetime_count INTEGER NOT NULL, current_bundle_count INTEGER NOT NULL, last_fire_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,lifetime_count,current_bundle_count,last_fire_timestamp", null);
            zza(sQLiteDatabase, "user_attributes", "CREATE TABLE IF NOT EXISTS user_attributes ( app_id TEXT NOT NULL, name TEXT NOT NULL, set_timestamp INTEGER NOT NULL, value BLOB NOT NULL, PRIMARY KEY (app_id, name)) ;", "app_id,name,set_timestamp,value", null);
            zza(sQLiteDatabase, "apps", "CREATE TABLE IF NOT EXISTS apps ( app_id TEXT NOT NULL, app_instance_id TEXT, gmp_app_id TEXT, resettable_device_id_hash TEXT, last_bundle_index INTEGER NOT NULL, last_bundle_end_timestamp INTEGER NOT NULL, PRIMARY KEY (app_id)) ;", "app_id,app_instance_id,gmp_app_id,resettable_device_id_hash,last_bundle_index,last_bundle_end_timestamp", zze.aim);
            zza(sQLiteDatabase, "queue", "CREATE TABLE IF NOT EXISTS queue ( app_id TEXT NOT NULL, bundle_end_timestamp INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,bundle_end_timestamp,data", null);
            zza(sQLiteDatabase, "raw_events_metadata", "CREATE TABLE IF NOT EXISTS raw_events_metadata ( app_id TEXT NOT NULL, metadata_fingerprint INTEGER NOT NULL, metadata BLOB NOT NULL, PRIMARY KEY (app_id, metadata_fingerprint));", "app_id,metadata_fingerprint,metadata", null);
            zza(sQLiteDatabase, "raw_events", "CREATE TABLE IF NOT EXISTS raw_events ( app_id TEXT NOT NULL, name TEXT NOT NULL, timestamp INTEGER NOT NULL, metadata_fingerprint INTEGER NOT NULL, data BLOB NOT NULL);", "app_id,name,timestamp,metadata_fingerprint,data", null);
            zza(sQLiteDatabase, "event_filters", "CREATE TABLE IF NOT EXISTS event_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, event_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, event_name, audience_id, filter_id));", "app_id,audience_id,filter_id,event_name,data", null);
            zza(sQLiteDatabase, "property_filters", "CREATE TABLE IF NOT EXISTS property_filters ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, filter_id INTEGER NOT NULL, property_name TEXT NOT NULL, data BLOB NOT NULL, PRIMARY KEY (app_id, property_name, audience_id, filter_id));", "app_id,audience_id,filter_id,property_name,data", null);
            zza(sQLiteDatabase, "audience_filter_values", "CREATE TABLE IF NOT EXISTS audience_filter_values ( app_id TEXT NOT NULL, audience_id INTEGER NOT NULL, current_results BLOB, PRIMARY KEY (app_id, audience_id));", "app_id,audience_id,current_results", null);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        @WorkerThread
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    static {
        aim.put("app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;");
        aim.put("app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;");
        aim.put("gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;");
        aim.put("dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;");
        aim.put("measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;");
        aim.put("last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;");
        aim.put("day", "ALTER TABLE apps ADD COLUMN day INTEGER;");
        aim.put("daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;");
        aim.put("daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;");
        aim.put("daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;");
        aim.put("remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;");
        aim.put("config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;");
        aim.put("failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;");
        aim.put("app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;");
        aim.put("firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;");
        aim.put("daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;");
    }

    zze(zzx zzxVar) {
        super(zzxVar);
        this.aio = new zzah(zzyw());
        this.ain = new zzc(getContext(), zzaab());
    }

    @WorkerThread
    @TargetApi(11)
    static int zza(Cursor cursor, int i) {
        if (Build.VERSION.SDK_INT >= 11) {
            return cursor.getType(i);
        }
        CursorWindow window = ((SQLiteCursor) cursor).getWindow();
        int position = cursor.getPosition();
        if (window.isNull(position, i)) {
            return 0;
        }
        if (window.isLong(position, i)) {
            return 1;
        }
        if (window.isFloat(position, i)) {
            return 2;
        }
        if (window.isString(position, i)) {
            return 3;
        }
        return window.isBlob(position, i) ? 4 : -1;
    }

    @WorkerThread
    private long zza(String str, String[] strArr, long j) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = getWritableDatabase().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    j = cursorRawQuery.getLong(0);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                } else if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return j;
            } catch (SQLiteException e) {
                zzbsd().zzbsv().zze("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    @WorkerThread
    private void zza(String str, zzuf.zza zzaVar) {
        boolean z = false;
        zzzg();
        zzwu();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        com.google.android.gms.common.internal.zzab.zzy(zzaVar);
        com.google.android.gms.common.internal.zzab.zzy(zzaVar.amB);
        com.google.android.gms.common.internal.zzab.zzy(zzaVar.amA);
        if (zzaVar.amz == null) {
            zzbsd().zzbsx().log("Audience with no ID");
            return;
        }
        int iIntValue = zzaVar.amz.intValue();
        for (zzuf.zzb zzbVar : zzaVar.amB) {
            if (zzbVar.amD == null) {
                zzbsd().zzbsx().zze("Event filter with no ID. Audience definition ignored. appId, audienceId", str, zzaVar.amz);
                return;
            }
        }
        for (zzuf.zze zzeVar : zzaVar.amA) {
            if (zzeVar.amD == null) {
                zzbsd().zzbsx().zze("Property filter with no ID. Audience definition ignored. appId, audienceId", str, zzaVar.amz);
                return;
            }
        }
        boolean z2 = true;
        for (zzuf.zzb zzbVar2 : zzaVar.amB) {
            if (!zza(str, iIntValue, zzbVar2)) {
                z2 = false;
                break;
            }
        }
        if (!z2) {
            z = z2;
            break;
        }
        zzuf.zze[] zzeVarArr = zzaVar.amA;
        int length = zzeVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = z2;
                break;
            } else if (!zza(str, iIntValue, zzeVarArr[i])) {
                break;
            } else {
                i++;
            }
        }
        if (z) {
            return;
        }
        zzz(str, iIntValue);
    }

    @WorkerThread
    private boolean zza(String str, int i, zzuf.zzb zzbVar) {
        zzzg();
        zzwu();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        com.google.android.gms.common.internal.zzab.zzy(zzbVar);
        if (TextUtils.isEmpty(zzbVar.amE)) {
            zzbsd().zzbsx().zze("Event filter had no event name. Audience definition ignored. audienceId, filterId", Integer.valueOf(i), String.valueOf(zzbVar.amD));
            return false;
        }
        try {
            byte[] bArr = new byte[zzbVar.m174aM()];
            zzapo zzapoVarZzbe = zzapo.zzbe(bArr);
            zzbVar.zza(zzapoVarZzbe);
            zzapoVarZzbe.m161az();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", Integer.valueOf(i));
            contentValues.put("filter_id", zzbVar.amD);
            contentValues.put("event_name", zzbVar.amE);
            contentValues.put(UriUtil.DATA_SCHEME, bArr);
            try {
                if (getWritableDatabase().insertWithOnConflict("event_filters", null, contentValues, 5) == -1) {
                    zzbsd().zzbsv().log("Failed to insert event filter (got -1)");
                }
                return true;
            } catch (SQLiteException e) {
                zzbsd().zzbsv().zzj("Error storing event filter", e);
                return false;
            }
        } catch (IOException e2) {
            zzbsd().zzbsv().zzj("Configuration loss. Failed to serialize event filter", e2);
            return false;
        }
    }

    @WorkerThread
    private boolean zza(String str, int i, zzuf.zze zzeVar) {
        zzzg();
        zzwu();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        com.google.android.gms.common.internal.zzab.zzy(zzeVar);
        if (TextUtils.isEmpty(zzeVar.amT)) {
            zzbsd().zzbsx().zze("Property filter had no property name. Audience definition ignored. audienceId, filterId", Integer.valueOf(i), String.valueOf(zzeVar.amD));
            return false;
        }
        try {
            byte[] bArr = new byte[zzeVar.m174aM()];
            zzapo zzapoVarZzbe = zzapo.zzbe(bArr);
            zzeVar.zza(zzapoVarZzbe);
            zzapoVarZzbe.m161az();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", Integer.valueOf(i));
            contentValues.put("filter_id", zzeVar.amD);
            contentValues.put("property_name", zzeVar.amT);
            contentValues.put(UriUtil.DATA_SCHEME, bArr);
            try {
                if (getWritableDatabase().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                    return true;
                }
                zzbsd().zzbsv().log("Failed to insert property filter (got -1)");
                return false;
            } catch (SQLiteException e) {
                zzbsd().zzbsv().zzj("Error storing property filter", e);
                return false;
            }
        } catch (IOException e2) {
            zzbsd().zzbsv().zzj("Configuration loss. Failed to serialize property filter", e2);
            return false;
        }
    }

    @WorkerThread
    private long zzb(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = getWritableDatabase().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j = cursorRawQuery.getLong(0);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return j;
            } catch (SQLiteException e) {
                zzbsd().zzbsv().zze("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    private boolean zzbsm() {
        return getContext().getDatabasePath(zzaab()).exists();
    }

    @WorkerThread
    public void beginTransaction() {
        zzzg();
        getWritableDatabase().beginTransaction();
    }

    @WorkerThread
    public void endTransaction() {
        zzzg();
        getWritableDatabase().endTransaction();
    }

    @WorkerThread
    SQLiteDatabase getWritableDatabase() {
        zzwu();
        try {
            return this.ain.getWritableDatabase();
        } catch (SQLiteException e) {
            zzbsd().zzbsx().zzj("Error opening database", e);
            throw e;
        }
    }

    @WorkerThread
    public void setTransactionSuccessful() {
        zzzg();
        getWritableDatabase().setTransactionSuccessful();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x010b  */
    @WorkerThread
    public zza zza(long j, String str, boolean z, boolean z2, boolean z3) throws Throwable {
        Cursor cursorQuery;
        com.google.android.gms.common.internal.zzab.zzhr(str);
        zzwu();
        zzzg();
        String[] strArr = {str};
        zza zzaVar = new zza();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                cursorQuery = writableDatabase.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        zzbsd().zzbsx().zzj("Not updating daily counts, app is not known", str);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return zzaVar;
                    }
                    if (cursorQuery.getLong(0) == j) {
                        zzaVar.aiq = cursorQuery.getLong(1);
                        zzaVar.aip = cursorQuery.getLong(2);
                        zzaVar.air = cursorQuery.getLong(3);
                        zzaVar.ais = cursorQuery.getLong(4);
                    }
                    zzaVar.aiq++;
                    if (z) {
                        zzaVar.aip++;
                    }
                    if (z2) {
                        zzaVar.air++;
                    }
                    if (z3) {
                        zzaVar.ais++;
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("day", Long.valueOf(j));
                    contentValues.put("daily_public_events_count", Long.valueOf(zzaVar.aip));
                    contentValues.put("daily_events_count", Long.valueOf(zzaVar.aiq));
                    contentValues.put("daily_conversions_count", Long.valueOf(zzaVar.air));
                    contentValues.put("daily_error_events_count", Long.valueOf(zzaVar.ais));
                    writableDatabase.update("apps", contentValues, "app_id=?", strArr);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return zzaVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzbsd().zzbsv().zzj("Error updating daily counts", e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return zzaVar;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    @WorkerThread
    void zza(ContentValues contentValues, String str, Object obj) {
        com.google.android.gms.common.internal.zzab.zzhr(str);
        com.google.android.gms.common.internal.zzab.zzy(obj);
        if (obj instanceof String) {
            contentValues.put(str, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(str, (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put(str, (Double) obj);
        }
    }

    @WorkerThread
    public void zza(zzuh.zze zzeVar) {
        zzwu();
        zzzg();
        com.google.android.gms.common.internal.zzab.zzy(zzeVar);
        com.google.android.gms.common.internal.zzab.zzhr(zzeVar.zzck);
        com.google.android.gms.common.internal.zzab.zzy(zzeVar.anz);
        zzbsh();
        long jCurrentTimeMillis = zzyw().currentTimeMillis();
        if (zzeVar.anz.longValue() < jCurrentTimeMillis - zzbsf().zzbrf() || zzeVar.anz.longValue() > zzbsf().zzbrf() + jCurrentTimeMillis) {
            zzbsd().zzbsx().zze("Storing bundle outside of the max uploading time span. now, timestamp", Long.valueOf(jCurrentTimeMillis), zzeVar.anz);
        }
        try {
            byte[] bArr = new byte[zzeVar.m174aM()];
            zzapo zzapoVarZzbe = zzapo.zzbe(bArr);
            zzeVar.zza(zzapoVarZzbe);
            zzapoVarZzbe.m161az();
            byte[] bArrZzj = zzbrz().zzj(bArr);
            zzbsd().zzbtc().zzj("Saving bundle, size", Integer.valueOf(bArrZzj.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", zzeVar.zzck);
            contentValues.put("bundle_end_timestamp", zzeVar.anz);
            contentValues.put(UriUtil.DATA_SCHEME, bArrZzj);
            try {
                if (getWritableDatabase().insert("queue", null, contentValues) == -1) {
                    zzbsd().zzbsv().log("Failed to insert bundle (got -1)");
                }
            } catch (SQLiteException e) {
                zzbsd().zzbsv().zzj("Error storing bundle", e);
            }
        } catch (IOException e2) {
            zzbsd().zzbsv().zzj("Data loss. Failed to serialize bundle", e2);
        }
    }

    @WorkerThread
    public void zza(com.google.android.gms.measurement.internal.zza zzaVar) {
        com.google.android.gms.common.internal.zzab.zzy(zzaVar);
        zzwu();
        zzzg();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzaVar.zzsh());
        contentValues.put("app_instance_id", zzaVar.zzawo());
        contentValues.put("gmp_app_id", zzaVar.zzbps());
        contentValues.put("resettable_device_id_hash", zzaVar.zzbpt());
        contentValues.put("last_bundle_index", Long.valueOf(zzaVar.zzbqc()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(zzaVar.zzbpv()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(zzaVar.zzbpw()));
        contentValues.put("app_version", zzaVar.zzxc());
        contentValues.put("app_store", zzaVar.zzbpy());
        contentValues.put("gmp_version", Long.valueOf(zzaVar.zzbpz()));
        contentValues.put("dev_cert_hash", Long.valueOf(zzaVar.zzbqa()));
        contentValues.put("measurement_enabled", Boolean.valueOf(zzaVar.zzbqb()));
        contentValues.put("day", Long.valueOf(zzaVar.zzbqg()));
        contentValues.put("daily_public_events_count", Long.valueOf(zzaVar.zzbqh()));
        contentValues.put("daily_events_count", Long.valueOf(zzaVar.zzbqi()));
        contentValues.put("daily_conversions_count", Long.valueOf(zzaVar.zzbqj()));
        contentValues.put("config_fetched_time", Long.valueOf(zzaVar.zzbqd()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(zzaVar.zzbqe()));
        contentValues.put("app_version_int", Long.valueOf(zzaVar.zzbpx()));
        contentValues.put("firebase_instance_id", zzaVar.zzbpu());
        contentValues.put("daily_error_events_count", Long.valueOf(zzaVar.zzbqk()));
        try {
            if (getWritableDatabase().insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                zzbsd().zzbsv().log("Failed to insert/update app (got -1)");
            }
        } catch (SQLiteException e) {
            zzbsd().zzbsv().zzj("Error storing app", e);
        }
    }

    public void zza(zzh zzhVar, long j) {
        zzwu();
        zzzg();
        com.google.android.gms.common.internal.zzab.zzy(zzhVar);
        com.google.android.gms.common.internal.zzab.zzhr(zzhVar.zzcjf);
        zzuh.zzb zzbVar = new zzuh.zzb();
        zzbVar.anp = Long.valueOf(zzhVar.aiA);
        zzbVar.ann = new zzuh.zzc[zzhVar.aiB.size()];
        int i = 0;
        for (String str : zzhVar.aiB) {
            zzuh.zzc zzcVar = new zzuh.zzc();
            zzbVar.ann[i] = zzcVar;
            zzcVar.name = str;
            zzbrz().zza(zzcVar, zzhVar.aiB.get(str));
            i++;
        }
        try {
            byte[] bArr = new byte[zzbVar.m174aM()];
            zzapo zzapoVarZzbe = zzapo.zzbe(bArr);
            zzbVar.zza(zzapoVarZzbe);
            zzapoVarZzbe.m161az();
            zzbsd().zzbtc().zze("Saving event, name, data size", zzhVar.mName, Integer.valueOf(bArr.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", zzhVar.zzcjf);
            contentValues.put("name", zzhVar.mName);
            contentValues.put("timestamp", Long.valueOf(zzhVar.f947pJ));
            contentValues.put("metadata_fingerprint", Long.valueOf(j));
            contentValues.put(UriUtil.DATA_SCHEME, bArr);
            try {
                if (getWritableDatabase().insert("raw_events", null, contentValues) == -1) {
                    zzbsd().zzbsv().log("Failed to insert raw event (got -1)");
                }
            } catch (SQLiteException e) {
                zzbsd().zzbsv().zzj("Error storing raw event", e);
            }
        } catch (IOException e2) {
            zzbsd().zzbsv().zzj("Data loss. Failed to serialize event params/data", e2);
        }
    }

    @WorkerThread
    public void zza(zzi zziVar) {
        com.google.android.gms.common.internal.zzab.zzy(zziVar);
        zzwu();
        zzzg();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zziVar.zzcjf);
        contentValues.put("name", zziVar.mName);
        contentValues.put("lifetime_count", Long.valueOf(zziVar.aiC));
        contentValues.put("current_bundle_count", Long.valueOf(zziVar.aiD));
        contentValues.put("last_fire_timestamp", Long.valueOf(zziVar.aiE));
        try {
            if (getWritableDatabase().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                zzbsd().zzbsv().log("Failed to insert/update event aggregates (got -1)");
            }
        } catch (SQLiteException e) {
            zzbsd().zzbsv().zzj("Error storing event aggregates", e);
        }
    }

    void zza(String str, int i, zzuh.zzf zzfVar) {
        zzzg();
        zzwu();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        com.google.android.gms.common.internal.zzab.zzy(zzfVar);
        try {
            byte[] bArr = new byte[zzfVar.m174aM()];
            zzapo zzapoVarZzbe = zzapo.zzbe(bArr);
            zzfVar.zza(zzapoVarZzbe);
            zzapoVarZzbe.m161az();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", Integer.valueOf(i));
            contentValues.put("current_results", bArr);
            try {
                if (getWritableDatabase().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                    zzbsd().zzbsv().log("Failed to insert filter results (got -1)");
                }
            } catch (SQLiteException e) {
                zzbsd().zzbsv().zzj("Error storing filter results", e);
            }
        } catch (IOException e2) {
            zzbsd().zzbsv().zzj("Configuration loss. Failed to serialize filter results", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0064 A[Catch: all -> 0x019a, SQLiteException -> 0x019c, TRY_LEAVE, TryCatch #7 {SQLiteException -> 0x019c, all -> 0x019a, blocks: (B:14:0x003f, B:16:0x0064, B:28:0x009b, B:29:0x00a8, B:30:0x00ae, B:32:0x00b4, B:33:0x00c1, B:40:0x0111), top: B:80:0x003f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0073  */
    /* JADX WARN: Code duplicated, block: B:27:0x009a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b4 A[Catch: all -> 0x019a, SQLiteException -> 0x019c, TryCatch #7 {SQLiteException -> 0x019c, all -> 0x019a, blocks: (B:14:0x003f, B:16:0x0064, B:28:0x009b, B:29:0x00a8, B:30:0x00ae, B:32:0x00b4, B:33:0x00c1, B:40:0x0111), top: B:80:0x003f, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00fc A[Catch: SQLiteException -> 0x017a, all -> 0x0197, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x017a, blocks: (B:3:0x000a, B:5:0x0014, B:6:0x0024, B:12:0x0031, B:34:0x00f6, B:36:0x00fc, B:44:0x0126, B:45:0x0138, B:47:0x013f, B:53:0x016d, B:52:0x0160, B:19:0x0077, B:20:0x0083, B:25:0x0090), top: B:72:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:38:0x010b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0125 A[LOOP:0: B:43:0x0125->B:83:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:50:0x015a  */
    /* JADX WARN: Code duplicated, block: B:53:0x016d A[Catch: SQLiteException -> 0x017a, all -> 0x0197, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x017a, blocks: (B:3:0x000a, B:5:0x0014, B:6:0x0024, B:12:0x0031, B:34:0x00f6, B:36:0x00fc, B:44:0x0126, B:45:0x0138, B:47:0x013f, B:53:0x016d, B:52:0x0160, B:19:0x0077, B:20:0x0083, B:25:0x0090), top: B:72:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0175  */
    /* JADX WARN: Code duplicated, block: B:81:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11, types: [com.google.android.gms.measurement.internal.zzp$zza] */
    /* JADX WARN: Type inference failed for: r3v16, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public void zza(String str, long j, zzb zzbVar) throws Throwable {
        ?? Query;
        String str2;
        long j2;
        zzuh.zzb zzbVar2;
        ?? RawQuery = 0;
        ?? r3 = 0;
        com.google.android.gms.common.internal.zzab.zzy(zzbVar);
        zzwu();
        zzzg();
        try {
            try {
                try {
                    SQLiteDatabase writableDatabase = getWritableDatabase();
                    if (TextUtils.isEmpty(str)) {
                        RawQuery = writableDatabase.rawQuery("select app_id, metadata_fingerprint from raw_events where app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", new String[]{String.valueOf(j)});
                        if (RawQuery.moveToFirst()) {
                            str = RawQuery.getString(0);
                            String string = RawQuery.getString(1);
                            RawQuery.close();
                            str2 = string;
                            Query = RawQuery;
                            try {
                                Query = writableDatabase.query("raw_events_metadata", new String[]{"metadata"}, "app_id=? and metadata_fingerprint=?", new String[]{str, str2}, null, null, "rowid", "2");
                                if (Query.moveToFirst()) {
                                    zzapn zzapnVarZzbd = zzapn.zzbd(Query.getBlob(0));
                                    zzuh.zze zzeVar = new zzuh.zze();
                                    try {
                                        if (Query.moveToNext()) {
                                            zzbsd().zzbsx().log("Get multiple raw event metadata records, expected one");
                                        }
                                        Query.close();
                                        zzbVar.zzc(zzeVar);
                                        RawQuery = writableDatabase.query("raw_events", new String[]{"rowid", "name", "timestamp", UriUtil.DATA_SCHEME}, "app_id=? and metadata_fingerprint=?", new String[]{str, str2}, null, null, "rowid", null);
                                        if (RawQuery.moveToFirst()) {
                                            do {
                                                j2 = RawQuery.getLong(0);
                                                zzapn zzapnVarZzbd2 = zzapn.zzbd(RawQuery.getBlob(3));
                                                zzbVar2 = new zzuh.zzb();
                                                try {
                                                    zzbVar2.name = RawQuery.getString(1);
                                                    zzbVar2.ano = Long.valueOf(RawQuery.getLong(2));
                                                    if (!zzbVar.zza(j2, zzbVar2)) {
                                                        if (RawQuery != 0) {
                                                            RawQuery.close();
                                                        }
                                                    }
                                                } catch (IOException e) {
                                                    zzbsd().zzbsv().zze("Data loss. Failed to merge raw event", str, e);
                                                }
                                            } while (RawQuery.moveToNext());
                                            if (RawQuery != 0) {
                                                RawQuery.close();
                                            }
                                        } else {
                                            zzbsd().zzbsx().log("Raw event data disappeared while in transaction");
                                            if (RawQuery != 0) {
                                                RawQuery.close();
                                            }
                                        }
                                    } catch (IOException e2) {
                                        RawQuery = zzbsd().zzbsv();
                                        RawQuery.zze("Data loss. Failed to merge raw event metadata", str, e2);
                                        if (Query != 0) {
                                            Query.close();
                                        }
                                    }
                                } else {
                                    RawQuery = "Raw event metadata record is missing";
                                    zzbsd().zzbsv().log("Raw event metadata record is missing");
                                    if (Query != 0) {
                                        Query.close();
                                    }
                                }
                            } catch (SQLiteException e3) {
                                e = e3;
                                r3 = Query;
                                zzbsd().zzbsv().zzj("Data loss. Error selecting raw event", e);
                                if (r3 != 0) {
                                    r3.close();
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (Query != 0) {
                                    Query.close();
                                }
                                throw th;
                            }
                        } else if (RawQuery != 0) {
                            RawQuery.close();
                        }
                    } else {
                        RawQuery = writableDatabase.rawQuery("select metadata_fingerprint from raw_events where app_id = ? order by rowid limit 1;", new String[]{str});
                        if (RawQuery.moveToFirst()) {
                            String string2 = RawQuery.getString(0);
                            RawQuery.close();
                            str2 = string2;
                            Query = RawQuery;
                            Query = writableDatabase.query("raw_events_metadata", new String[]{"metadata"}, "app_id=? and metadata_fingerprint=?", new String[]{str, str2}, null, null, "rowid", "2");
                            if (Query.moveToFirst()) {
                                RawQuery = "Raw event metadata record is missing";
                                zzbsd().zzbsv().log("Raw event metadata record is missing");
                                if (Query != 0) {
                                    Query.close();
                                }
                            } else {
                                zzapn zzapnVarZzbd3 = zzapn.zzbd(Query.getBlob(0));
                                zzuh.zze zzeVar2 = new zzuh.zze();
                                if (Query.moveToNext()) {
                                    zzbsd().zzbsx().log("Get multiple raw event metadata records, expected one");
                                }
                                Query.close();
                                zzbVar.zzc(zzeVar2);
                                RawQuery = writableDatabase.query("raw_events", new String[]{"rowid", "name", "timestamp", UriUtil.DATA_SCHEME}, "app_id=? and metadata_fingerprint=?", new String[]{str, str2}, null, null, "rowid", null);
                                if (RawQuery.moveToFirst()) {
                                    zzbsd().zzbsx().log("Raw event data disappeared while in transaction");
                                    if (RawQuery != 0) {
                                        RawQuery.close();
                                    }
                                } else {
                                    do {
                                        j2 = RawQuery.getLong(0);
                                        zzapn zzapnVarZzbd4 = zzapn.zzbd(RawQuery.getBlob(3));
                                        zzbVar2 = new zzuh.zzb();
                                        zzbVar2.name = RawQuery.getString(1);
                                        zzbVar2.ano = Long.valueOf(RawQuery.getLong(2));
                                        if (!zzbVar.zza(j2, zzbVar2)) {
                                            if (RawQuery != 0) {
                                                RawQuery.close();
                                            }
                                        }
                                    } while (RawQuery.moveToNext());
                                    if (RawQuery != 0) {
                                        RawQuery.close();
                                    }
                                }
                            }
                        } else if (RawQuery != 0) {
                            RawQuery.close();
                        }
                    }
                } catch (SQLiteException e4) {
                    e = e4;
                }
            } catch (Throwable th2) {
                th = th2;
                Query = RawQuery;
            }
        } catch (Throwable th3) {
            th = th3;
            Query = 0;
        }
    }

    @WorkerThread
    public boolean zza(zzak zzakVar) {
        com.google.android.gms.common.internal.zzab.zzy(zzakVar);
        zzwu();
        zzzg();
        if (zzas(zzakVar.zzcjf, zzakVar.mName) == null) {
            if (zzal.zzmj(zzakVar.mName)) {
                if (zzb("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{zzakVar.zzcjf}) >= zzbsf().zzbqy()) {
                    return false;
                }
            } else if (zzb("select count(1) from user_attributes where app_id=?", new String[]{zzakVar.zzcjf}) >= zzbsf().zzbqz()) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzakVar.zzcjf);
        contentValues.put("name", zzakVar.mName);
        contentValues.put("set_timestamp", Long.valueOf(zzakVar.amx));
        zza(contentValues, FirebaseAnalytics.Param.VALUE, zzakVar.zzcnn);
        try {
            if (getWritableDatabase().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                zzbsd().zzbsv().log("Failed to insert/update user property (got -1)");
            }
        } catch (SQLiteException e) {
            zzbsd().zzbsv().zzj("Error storing user property", e);
        }
        return true;
    }

    String zzaab() {
        if (zzbsf().zzabc() && !zzbsf().zzabd()) {
            zzbsd().zzbsy().log("Using secondary database");
            return zzbsf().zzacd();
        }
        return zzbsf().zzacc();
    }

    public void zzac(List<Long> list) {
        com.google.android.gms.common.internal.zzab.zzy(list);
        zzwu();
        zzzg();
        StringBuilder sb = new StringBuilder("rowid in (");
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= list.size()) {
                break;
            }
            if (i2 != 0) {
                sb.append(",");
            }
            sb.append(list.get(i2).longValue());
            i = i2 + 1;
        }
        sb.append(")");
        int iDelete = getWritableDatabase().delete("raw_events", sb.toString(), null);
        if (iDelete != list.size()) {
            zzbsd().zzbsv().zze("Deleted fewer rows from raw events table than expected", Integer.valueOf(iDelete), Integer.valueOf(list.size()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008c  */
    @WorkerThread
    public zzi zzaq(String str, String str2) {
        Cursor cursor;
        Cursor cursor2 = null;
        com.google.android.gms.common.internal.zzab.zzhr(str);
        com.google.android.gms.common.internal.zzab.zzhr(str2);
        zzwu();
        zzzg();
        try {
            Cursor cursorQuery = getWritableDatabase().query("events", new String[]{"lifetime_count", "current_bundle_count", "last_fire_timestamp"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                if (!cursorQuery.moveToFirst()) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
                zzi zziVar = new zzi(str, str2, cursorQuery.getLong(0), cursorQuery.getLong(1), cursorQuery.getLong(2));
                if (cursorQuery.moveToNext()) {
                    zzbsd().zzbsv().log("Got multiple records for event aggregates, expected one");
                }
                if (cursorQuery == null) {
                    return zziVar;
                }
                cursorQuery.close();
                return zziVar;
            } catch (SQLiteException e) {
                e = e;
                cursor = cursorQuery;
                try {
                    zzbsd().zzbsv().zzd("Error querying events", str, str2, e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @WorkerThread
    public void zzar(String str, String str2) {
        com.google.android.gms.common.internal.zzab.zzhr(str);
        com.google.android.gms.common.internal.zzab.zzhr(str2);
        zzwu();
        zzzg();
        try {
            zzbsd().zzbtc().zzj("Deleted user attribute rows:", Integer.valueOf(getWritableDatabase().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2})));
        } catch (SQLiteException e) {
            zzbsd().zzbsv().zzd("Error deleting user attribute", str, str2, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    @WorkerThread
    public zzak zzas(String str, String str2) throws Throwable {
        Cursor cursor;
        Cursor cursor2 = null;
        com.google.android.gms.common.internal.zzab.zzhr(str);
        com.google.android.gms.common.internal.zzab.zzhr(str2);
        zzwu();
        zzzg();
        try {
            Cursor cursorQuery = getWritableDatabase().query("user_attributes", new String[]{"set_timestamp", FirebaseAnalytics.Param.VALUE}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                if (!cursorQuery.moveToFirst()) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
                zzak zzakVar = new zzak(str, str2, cursorQuery.getLong(0), zzb(cursorQuery, 1));
                if (cursorQuery.moveToNext()) {
                    zzbsd().zzbsv().log("Got multiple records for user property, expected one");
                }
                if (cursorQuery == null) {
                    return zzakVar;
                }
                cursorQuery.close();
                return zzakVar;
            } catch (SQLiteException e) {
                e = e;
                cursor = cursorQuery;
                try {
                    zzbsd().zzbsv().zzd("Error querying user property", str, str2, e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b0  */
    Map<Integer, List<zzuf.zzb>> zzat(String str, String str2) {
        Cursor cursorQuery;
        Cursor cursor = null;
        zzzg();
        zzwu();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        com.google.android.gms.common.internal.zzab.zzhr(str2);
        ArrayMap arrayMap = new ArrayMap();
        try {
            try {
                cursorQuery = getWritableDatabase().query("event_filters", new String[]{"audience_id", UriUtil.DATA_SCHEME}, "app_id=? AND event_name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        Map<Integer, List<zzuf.zzb>> mapEmptyMap = Collections.emptyMap();
                        if (cursorQuery == null) {
                            return mapEmptyMap;
                        }
                        cursorQuery.close();
                        return mapEmptyMap;
                    }
                    do {
                        zzapn zzapnVarZzbd = zzapn.zzbd(cursorQuery.getBlob(1));
                        zzuf.zzb zzbVar = new zzuf.zzb();
                        try {
                            int i = cursorQuery.getInt(0);
                            List arrayList = (List) arrayMap.get(Integer.valueOf(i));
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                arrayMap.put(Integer.valueOf(i), arrayList);
                            }
                            arrayList.add(zzbVar);
                        } catch (IOException e) {
                            zzbsd().zzbsv().zze("Failed to merge filter", str, e);
                        }
                    } while (cursorQuery.moveToNext());
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return arrayMap;
                } catch (SQLiteException e2) {
                    e = e2;
                    zzbsd().zzbsv().zzj("Database error querying filters", e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b0  */
    Map<Integer, List<zzuf.zze>> zzau(String str, String str2) {
        Cursor cursorQuery;
        Cursor cursor = null;
        zzzg();
        zzwu();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        com.google.android.gms.common.internal.zzab.zzhr(str2);
        ArrayMap arrayMap = new ArrayMap();
        try {
            try {
                cursorQuery = getWritableDatabase().query("property_filters", new String[]{"audience_id", UriUtil.DATA_SCHEME}, "app_id=? AND property_name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        Map<Integer, List<zzuf.zze>> mapEmptyMap = Collections.emptyMap();
                        if (cursorQuery == null) {
                            return mapEmptyMap;
                        }
                        cursorQuery.close();
                        return mapEmptyMap;
                    }
                    do {
                        zzapn zzapnVarZzbd = zzapn.zzbd(cursorQuery.getBlob(1));
                        zzuf.zze zzeVar = new zzuf.zze();
                        try {
                            int i = cursorQuery.getInt(0);
                            List arrayList = (List) arrayMap.get(Integer.valueOf(i));
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                arrayMap.put(Integer.valueOf(i), arrayList);
                            }
                            arrayList.add(zzeVar);
                        } catch (IOException e) {
                            zzbsd().zzbsv().zze("Failed to merge filter", str, e);
                        }
                    } while (cursorQuery.moveToNext());
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return arrayMap;
                } catch (SQLiteException e2) {
                    e = e2;
                    zzbsd().zzbsv().zzj("Database error querying filters", e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public long zzb(zzuh.zze zzeVar) throws IOException {
        zzwu();
        zzzg();
        com.google.android.gms.common.internal.zzab.zzy(zzeVar);
        com.google.android.gms.common.internal.zzab.zzhr(zzeVar.zzck);
        try {
            byte[] bArr = new byte[zzeVar.m174aM()];
            zzapo zzapoVarZzbe = zzapo.zzbe(bArr);
            zzeVar.zza(zzapoVarZzbe);
            zzapoVarZzbe.m161az();
            long jZzy = zzbrz().zzy(bArr);
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", zzeVar.zzck);
            contentValues.put("metadata_fingerprint", Long.valueOf(jZzy));
            contentValues.put("metadata", bArr);
            try {
                getWritableDatabase().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                return jZzy;
            } catch (SQLiteException e) {
                zzbsd().zzbsv().zzj("Error storing raw event metadata", e);
                throw e;
            }
        } catch (IOException e2) {
            zzbsd().zzbsv().zzj("Data loss. Failed to serialize event metadata", e2);
            throw e2;
        }
    }

    @WorkerThread
    Object zzb(Cursor cursor, int i) {
        int iZza = zza(cursor, i);
        switch (iZza) {
            case 0:
                zzbsd().zzbsv().log("Loaded invalid null value from database");
                return null;
            case 1:
                return Long.valueOf(cursor.getLong(i));
            case 2:
                return Double.valueOf(cursor.getDouble(i));
            case 3:
                return cursor.getString(i);
            case 4:
                zzbsd().zzbsv().log("Loaded invalid blob type value, ignoring it");
                return null;
            default:
                zzbsd().zzbsv().zzj("Loaded invalid unknown value type, ignoring it", Integer.valueOf(iZza));
                return null;
        }
    }

    @WorkerThread
    void zzb(String str, zzuf.zza[] zzaVarArr) {
        zzzg();
        zzwu();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        com.google.android.gms.common.internal.zzab.zzy(zzaVarArr);
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            zzlq(str);
            for (zzuf.zza zzaVar : zzaVarArr) {
                zza(str, zzaVar);
            }
            writableDatabase.setTransactionSuccessful();
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @WorkerThread
    public void zzbh(long j) {
        zzwu();
        zzzg();
        if (getWritableDatabase().delete("queue", "rowid=?", new String[]{String.valueOf(j)}) != 1) {
            zzbsd().zzbsv().log("Deleted fewer rows from queue than expected");
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    public String zzbi(long j) throws Throwable {
        Cursor cursorRawQuery;
        Throwable th;
        String string = null;
        zzwu();
        zzzg();
        try {
            cursorRawQuery = getWritableDatabase().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(j)});
            try {
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        string = cursorRawQuery.getString(0);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } else {
                        zzbsd().zzbtc().log("No expired configs for apps with pending events");
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    }
                } catch (SQLiteException e) {
                    e = e;
                    zzbsd().zzbsv().zzj("Error selecting expired configs", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            cursorRawQuery = null;
            th = th3;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    @WorkerThread
    public String zzbsg() throws Throwable {
        Cursor cursorRawQuery;
        Throwable th;
        String string = null;
        try {
            try {
                cursorRawQuery = getWritableDatabase().rawQuery("select app_id from queue where app_id not in (select app_id from apps where measurement_enabled=0) order by rowid limit 1;", null);
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        string = cursorRawQuery.getString(0);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } else if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                } catch (SQLiteException e) {
                    e = e;
                    zzbsd().zzbsv().zzj("Database error getting next bundle app id", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            cursorRawQuery = null;
            th = th3;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        return string;
    }

    @WorkerThread
    void zzbsh() {
        zzwu();
        zzzg();
        if (zzbsm()) {
            long j = zzbse().akb.get();
            long jElapsedRealtime = zzyw().elapsedRealtime();
            if (Math.abs(jElapsedRealtime - j) > zzbsf().zzbrg()) {
                zzbse().akb.set(jElapsedRealtime);
                zzbsi();
            }
        }
    }

    @WorkerThread
    void zzbsi() {
        int iDelete;
        zzwu();
        zzzg();
        if (zzbsm() && (iDelete = getWritableDatabase().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(zzyw().currentTimeMillis()), String.valueOf(zzbsf().zzbrf())})) > 0) {
            zzbsd().zzbtc().zzj("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
        }
    }

    @WorkerThread
    public long zzbsj() {
        return zza("select max(bundle_end_timestamp) from queue", (String[]) null, 0L);
    }

    @WorkerThread
    public long zzbsk() {
        return zza("select max(timestamp) from raw_events", (String[]) null, 0L);
    }

    public boolean zzbsl() {
        return zzb("select count(1) > 0 from raw_events", (String[]) null) != 0;
    }

    @WorkerThread
    public void zzd(String str, byte[] bArr) {
        com.google.android.gms.common.internal.zzab.zzhr(str);
        zzwu();
        zzzg();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        try {
            if (getWritableDatabase().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                zzbsd().zzbsv().log("Failed to update remote config (got 0)");
            }
        } catch (SQLiteException e) {
            zzbsd().zzbsv().zzj("Error storing remote config", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009e  */
    @WorkerThread
    public List<zzak> zzlm(String str) {
        Cursor cursor;
        Cursor cursor2 = null;
        com.google.android.gms.common.internal.zzab.zzhr(str);
        zzwu();
        zzzg();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = getWritableDatabase().query("user_attributes", new String[]{"name", "set_timestamp", FirebaseAnalytics.Param.VALUE}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(zzbsf().zzbqz()));
            try {
                if (!cursorQuery.moveToFirst()) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return arrayList;
                }
                do {
                    String string = cursorQuery.getString(0);
                    long j = cursorQuery.getLong(1);
                    Object objZzb = zzb(cursorQuery, 2);
                    if (objZzb == null) {
                        zzbsd().zzbsv().log("Read invalid user property value, ignoring it");
                    } else {
                        arrayList.add(new zzak(str, string, j, objZzb));
                    }
                } while (cursorQuery.moveToNext());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            } catch (SQLiteException e) {
                e = e;
                cursor = cursorQuery;
                try {
                    zzbsd().zzbsv().zze("Error querying user properties", str, e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursorQuery;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @WorkerThread
    public com.google.android.gms.measurement.internal.zza zzln(String str) {
        Cursor cursorQuery;
        com.google.android.gms.common.internal.zzab.zzhr(str);
        zzwu();
        zzzg();
        try {
            cursorQuery = getWritableDatabase().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    com.google.android.gms.measurement.internal.zza zzaVar = new com.google.android.gms.measurement.internal.zza(this.ahD, str);
                    zzaVar.zzky(cursorQuery.getString(0));
                    zzaVar.zzkz(cursorQuery.getString(1));
                    zzaVar.zzla(cursorQuery.getString(2));
                    zzaVar.zzaz(cursorQuery.getLong(3));
                    zzaVar.zzau(cursorQuery.getLong(4));
                    zzaVar.zzav(cursorQuery.getLong(5));
                    zzaVar.setAppVersion(cursorQuery.getString(6));
                    zzaVar.zzlc(cursorQuery.getString(7));
                    zzaVar.zzax(cursorQuery.getLong(8));
                    zzaVar.zzay(cursorQuery.getLong(9));
                    zzaVar.setMeasurementEnabled((cursorQuery.isNull(10) ? 1 : cursorQuery.getInt(10)) != 0);
                    zzaVar.zzbc(cursorQuery.getLong(11));
                    zzaVar.zzbd(cursorQuery.getLong(12));
                    zzaVar.zzbe(cursorQuery.getLong(13));
                    zzaVar.zzbf(cursorQuery.getLong(14));
                    zzaVar.zzba(cursorQuery.getLong(15));
                    zzaVar.zzbb(cursorQuery.getLong(16));
                    zzaVar.zzaw(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    zzaVar.zzlb(cursorQuery.getString(18));
                    zzaVar.zzbg(cursorQuery.getLong(19));
                    zzaVar.zzbpr();
                    if (cursorQuery.moveToNext()) {
                        zzbsd().zzbsv().log("Got multiple records for app, expected one");
                    }
                    if (cursorQuery == null) {
                        return zzaVar;
                    }
                    cursorQuery.close();
                    return zzaVar;
                } catch (SQLiteException e) {
                    e = e;
                    zzbsd().zzbsv().zze("Error querying app", str, e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
        th = th;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        throw th;
    }

    public long zzlo(String str) {
        com.google.android.gms.common.internal.zzab.zzhr(str);
        zzwu();
        zzzg();
        try {
            return getWritableDatabase().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(zzbsf().zzll(str))});
        } catch (SQLiteException e) {
            zzbsd().zzbsv().zzj("Error deleting over the limit events", e);
            return 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    @WorkerThread
    public byte[] zzlp(String str) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor = null;
        com.google.android.gms.common.internal.zzab.zzhr(str);
        zzwu();
        zzzg();
        try {
            try {
                cursorQuery = getWritableDatabase().query("apps", new String[]{"remote_config"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    byte[] blob = cursorQuery.getBlob(0);
                    if (cursorQuery.moveToNext()) {
                        zzbsd().zzbsv().log("Got multiple records for app config, expected one");
                    }
                    if (cursorQuery == null) {
                        return blob;
                    }
                    cursorQuery.close();
                    return blob;
                } catch (SQLiteException e) {
                    e = e;
                    zzbsd().zzbsv().zze("Error querying remote config", str, e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    @WorkerThread
    void zzlq(String str) {
        zzzg();
        zzwu();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.delete("property_filters", "app_id=?", new String[]{str});
        writableDatabase.delete("event_filters", "app_id=?", new String[]{str});
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    Map<Integer, zzuh.zzf> zzlr(String str) {
        Cursor cursorQuery;
        Cursor cursor;
        zzzg();
        zzwu();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        try {
            cursorQuery = getWritableDatabase().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                if (!cursorQuery.moveToFirst()) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
                ArrayMap arrayMap = new ArrayMap();
                do {
                    int i = cursorQuery.getInt(0);
                    zzapn zzapnVarZzbd = zzapn.zzbd(cursorQuery.getBlob(1));
                    zzuh.zzf zzfVar = new zzuh.zzf();
                    try {
                        arrayMap.put(Integer.valueOf(i), zzfVar);
                    } catch (IOException e) {
                        zzbsd().zzbsv().zzd("Failed to merge filter results. appId, audienceId, error", str, Integer.valueOf(i), e);
                    }
                } while (cursorQuery.moveToNext());
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayMap;
            } catch (SQLiteException e2) {
                e = e2;
                cursor = cursorQuery;
                try {
                    zzbsd().zzbsv().zzj("Database error querying filter results", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    cursorQuery = cursor;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
    }

    @WorkerThread
    void zzls(String str) {
        zzzg();
        zzwu();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            String[] strArr = {str};
            int iDelete = writableDatabase.delete("audience_filter_values", "app_id=?", strArr) + writableDatabase.delete("events", "app_id=?", strArr) + 0 + writableDatabase.delete("user_attributes", "app_id=?", strArr) + writableDatabase.delete("apps", "app_id=?", strArr) + writableDatabase.delete("raw_events", "app_id=?", strArr) + writableDatabase.delete("raw_events_metadata", "app_id=?", strArr) + writableDatabase.delete("event_filters", "app_id=?", strArr) + writableDatabase.delete("property_filters", "app_id=?", strArr);
            if (iDelete > 0) {
                zzbsd().zzbtc().zze("Deleted application data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e) {
            zzbsd().zzbsv().zze("Error deleting application data. appId, error", str, e);
        }
    }

    public void zzlt(String str) {
        try {
            getWritableDatabase().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{str, str});
        } catch (SQLiteException e) {
            zzbsd().zzbsv().zzj("Failed to remove unused event metadata", e);
        }
    }

    public long zzlu(String str) {
        com.google.android.gms.common.internal.zzab.zzhr(str);
        return zza("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00de  */
    @WorkerThread
    public List<Pair<zzuh.zze, Long>> zzn(String str, int i, int i2) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor;
        int length;
        zzwu();
        zzzg();
        com.google.android.gms.common.internal.zzab.zzbo(i > 0);
        com.google.android.gms.common.internal.zzab.zzbo(i2 > 0);
        com.google.android.gms.common.internal.zzab.zzhr(str);
        try {
            cursorQuery = getWritableDatabase().query("queue", new String[]{"rowid", UriUtil.DATA_SCHEME}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i));
            try {
                if (!cursorQuery.moveToFirst()) {
                    List<Pair<zzuh.zze, Long>> listEmptyList = Collections.emptyList();
                    if (cursorQuery == null) {
                        return listEmptyList;
                    }
                    cursorQuery.close();
                    return listEmptyList;
                }
                ArrayList arrayList = new ArrayList();
                int i3 = 0;
                while (true) {
                    long j = cursorQuery.getLong(0);
                    try {
                        byte[] bArrZzw = zzbrz().zzw(cursorQuery.getBlob(1));
                        if (!arrayList.isEmpty() && bArrZzw.length + i3 > i2) {
                            break;
                        }
                        zzapn zzapnVarZzbd = zzapn.zzbd(bArrZzw);
                        zzuh.zze zzeVar = new zzuh.zze();
                        try {
                            length = bArrZzw.length + i3;
                            arrayList.add(Pair.create(zzeVar, Long.valueOf(j)));
                        } catch (IOException e) {
                            zzbsd().zzbsv().zze("Failed to merge queued bundle", str, e);
                            length = i3;
                        }
                        if (!cursorQuery.moveToNext() || length > i2) {
                            break;
                        }
                        i3 = length;
                    } catch (IOException e2) {
                        zzbsd().zzbsv().zze("Failed to unzip queued bundle", str, e2);
                        length = i3;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            } catch (SQLiteException e3) {
                e = e3;
                cursor = cursorQuery;
                try {
                    zzbsd().zzbsv().zze("Error querying bundles", str, e);
                    List<Pair<zzuh.zze, Long>> listEmptyList2 = Collections.emptyList();
                    if (cursor == null) {
                        return listEmptyList2;
                    }
                    cursor.close();
                    return listEmptyList2;
                } catch (Throwable th) {
                    th = th;
                    cursorQuery = cursor;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    protected void zzwv() {
    }

    @WorkerThread
    public void zzy(String str, int i) {
        com.google.android.gms.common.internal.zzab.zzhr(str);
        zzwu();
        zzzg();
        try {
            getWritableDatabase().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str, str, String.valueOf(i)});
        } catch (SQLiteException e) {
            zzbsd().zzbsv().zze("Error pruning currencies", str, e);
        }
    }

    void zzz(String str, int i) {
        zzzg();
        zzwu();
        com.google.android.gms.common.internal.zzab.zzhr(str);
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(i)});
        writableDatabase.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(i)});
    }
}
