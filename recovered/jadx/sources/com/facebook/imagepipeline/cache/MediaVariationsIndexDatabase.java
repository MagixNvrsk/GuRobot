package com.facebook.imagepipeline.cache;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import android.provider.BaseColumns;
import android.text.TextUtils;
import bolts.Task;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.common.CacheKeyUtil;
import com.facebook.common.internal.VisibleForTesting;
import com.facebook.common.logging.FLog;
import com.facebook.common.time.Clock;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.MediaVariations;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public class MediaVariationsIndexDatabase implements MediaVariationsIndex {
    private static final String SQL_DROP_TABLE = "DROP TABLE IF EXISTS media_variations_index";
    private static final String WHERE_CLAUSE_DATE_BEFORE = "date < ?";
    private final Clock mClock;

    @GuardedBy("MediaVariationsIndexDatabase.class")
    private final LazyIndexDbOpenHelper mDbHelper;
    private long mLastTrimTimestamp;
    private final Executor mReadExecutor;
    private final Executor mWriteExecutor;
    private static final String TAG = MediaVariationsIndexDatabase.class.getSimpleName();
    private static final String[] PROJECTION = {IndexEntry.COLUMN_NAME_CACHE_CHOICE, IndexEntry.COLUMN_NAME_CACHE_KEY, "width", "height"};
    private static final long MILLIS_IN_ONE_DAY = TimeUnit.DAYS.toMillis(1);
    private static final long MILLIS_IN_FIVE_DAYS = TimeUnit.DAYS.toMillis(5);

    public MediaVariationsIndexDatabase(Context context, Executor readExecutor, Executor writeExecutor, Clock clock) {
        this.mDbHelper = new LazyIndexDbOpenHelper(context);
        this.mReadExecutor = readExecutor;
        this.mWriteExecutor = writeExecutor;
        this.mClock = clock;
    }

    @Override // com.facebook.imagepipeline.cache.MediaVariationsIndex
    public Task<MediaVariations> getCachedVariants(final String mediaId, final MediaVariations.Builder mediaVariationsBuilder) {
        try {
            return Task.call(new Callable<MediaVariations>() { // from class: com.facebook.imagepipeline.cache.MediaVariationsIndexDatabase.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public MediaVariations call() throws Exception {
                    return MediaVariationsIndexDatabase.this.getCachedVariantsSync(mediaId, mediaVariationsBuilder);
                }
            }, this.mReadExecutor);
        } catch (Exception exception) {
            FLog.m85w(TAG, exception, "Failed to schedule query task for %s", mediaId);
            return Task.forError(exception);
        }
    }

    @VisibleForTesting
    protected MediaVariations getCachedVariantsSync(String mediaId, MediaVariations.Builder mediaVariationsBuilder) {
        MediaVariations mediaVariationsBuild;
        synchronized (MediaVariationsIndexDatabase.class) {
            SQLiteDatabase db = this.mDbHelper.getWritableDatabase();
            Cursor c = null;
            try {
                try {
                    String[] selectionArgs = {mediaId};
                    Cursor c2 = db.query(IndexEntry.TABLE_NAME, PROJECTION, "media_id = ?", selectionArgs, null, null, null);
                    if (c2.getCount() == 0) {
                        mediaVariationsBuild = mediaVariationsBuilder.build();
                        if (c2 != null) {
                            c2.close();
                        }
                    } else {
                        int columnIndexCacheKey = c2.getColumnIndexOrThrow(IndexEntry.COLUMN_NAME_CACHE_KEY);
                        int columnIndexWidth = c2.getColumnIndexOrThrow("width");
                        int columnIndexHeight = c2.getColumnIndexOrThrow("height");
                        int columnIndexCacheChoice = c2.getColumnIndexOrThrow(IndexEntry.COLUMN_NAME_CACHE_CHOICE);
                        while (c2.moveToNext()) {
                            String cacheChoiceStr = c2.getString(columnIndexCacheChoice);
                            mediaVariationsBuilder.addVariant(Uri.parse(c2.getString(columnIndexCacheKey)), c2.getInt(columnIndexWidth), c2.getInt(columnIndexHeight), TextUtils.isEmpty(cacheChoiceStr) ? null : ImageRequest.CacheChoice.valueOf(cacheChoiceStr));
                        }
                        mediaVariationsBuild = mediaVariationsBuilder.build();
                        if (c2 != null) {
                            c2.close();
                        }
                    }
                } catch (SQLException x) {
                    FLog.m45e(TAG, x, "Error reading for %s", mediaId);
                    throw x;
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    c.close();
                }
                throw th;
            }
        }
        return mediaVariationsBuild;
    }

    @Override // com.facebook.imagepipeline.cache.MediaVariationsIndex
    public void saveCachedVariant(final String mediaId, final ImageRequest.CacheChoice cacheChoice, final CacheKey cacheKey, final EncodedImage encodedImage) {
        this.mWriteExecutor.execute(new Runnable() { // from class: com.facebook.imagepipeline.cache.MediaVariationsIndexDatabase.2
            @Override // java.lang.Runnable
            public void run() {
                MediaVariationsIndexDatabase.this.saveCachedVariantSync(mediaId, cacheChoice, cacheKey, encodedImage);
            }
        });
    }

    protected void saveCachedVariantSync(String mediaId, ImageRequest.CacheChoice cacheChoice, CacheKey cacheKey, EncodedImage encodedImage) {
        synchronized (MediaVariationsIndexDatabase.class) {
            SQLiteDatabase db = this.mDbHelper.getWritableDatabase();
            long now = this.mClock.now();
            try {
                try {
                    db.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(IndexEntry.COLUMN_NAME_MEDIA_ID, mediaId);
                    contentValues.put("width", Integer.valueOf(encodedImage.getWidth()));
                    contentValues.put("height", Integer.valueOf(encodedImage.getHeight()));
                    contentValues.put(IndexEntry.COLUMN_NAME_CACHE_CHOICE, cacheChoice.name());
                    contentValues.put(IndexEntry.COLUMN_NAME_CACHE_KEY, cacheKey.getUriString());
                    contentValues.put(IndexEntry.COLUMN_NAME_RESOURCE_ID, CacheKeyUtil.getFirstResourceId(cacheKey));
                    contentValues.put(IndexEntry.COLUMN_NAME_DATE, Long.valueOf(now));
                    db.replaceOrThrow(IndexEntry.TABLE_NAME, null, contentValues);
                    if (this.mLastTrimTimestamp <= now - MILLIS_IN_ONE_DAY) {
                        db.delete(IndexEntry.TABLE_NAME, WHERE_CLAUSE_DATE_BEFORE, new String[]{Long.toString(now - MILLIS_IN_FIVE_DAYS)});
                        this.mLastTrimTimestamp = now;
                    }
                    db.setTransactionSuccessful();
                    try {
                        db.endTransaction();
                    } catch (SQLiteException e) {
                    }
                } catch (Exception x) {
                    FLog.m45e(TAG, x, "Error writing for %s", mediaId);
                    try {
                        db.endTransaction();
                    } catch (SQLiteException e2) {
                    }
                }
            } catch (Throwable th) {
                try {
                    db.endTransaction();
                } catch (SQLiteException e3) {
                }
                throw th;
            }
        }
    }

    private static final class IndexEntry implements BaseColumns {
        public static final String COLUMN_NAME_CACHE_CHOICE = "cache_choice";
        public static final String COLUMN_NAME_CACHE_KEY = "cache_key";
        public static final String COLUMN_NAME_DATE = "date";
        public static final String COLUMN_NAME_HEIGHT = "height";
        public static final String COLUMN_NAME_MEDIA_ID = "media_id";
        public static final String COLUMN_NAME_RESOURCE_ID = "resource_id";
        public static final String COLUMN_NAME_WIDTH = "width";
        public static final String TABLE_NAME = "media_variations_index";

        private IndexEntry() {
        }
    }

    private static class LazyIndexDbOpenHelper {
        private final Context mContext;

        @Nullable
        private IndexDbOpenHelper mIndexDbOpenHelper;

        private LazyIndexDbOpenHelper(Context context) {
            this.mContext = context;
        }

        public synchronized SQLiteDatabase getWritableDatabase() {
            if (this.mIndexDbOpenHelper == null) {
                this.mIndexDbOpenHelper = new IndexDbOpenHelper(this.mContext);
            }
            return this.mIndexDbOpenHelper.getWritableDatabase();
        }
    }

    private static class IndexDbOpenHelper extends SQLiteOpenHelper {
        public static final String DATABASE_NAME = "FrescoMediaVariationsIndex.db";
        public static final int DATABASE_VERSION = 3;
        private static final String INTEGER_TYPE = " INTEGER";
        private static final String SQL_CREATE_ENTRIES = "CREATE TABLE media_variations_index (_id INTEGER PRIMARY KEY,media_id TEXT,width INTEGER,height INTEGER,cache_choice TEXT,cache_key TEXT,resource_id TEXT UNIQUE,date INTEGER )";
        private static final String SQL_CREATE_INDEX = "CREATE INDEX index_media_id ON media_variations_index (media_id)";
        private static final String TEXT_TYPE = " TEXT";

        public IndexDbOpenHelper(Context context) {
            super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 3);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db) {
            db.beginTransaction();
            try {
                db.execSQL(SQL_CREATE_ENTRIES);
                db.execSQL(SQL_CREATE_INDEX);
                db.setTransactionSuccessful();
            } finally {
                db.endTransaction();
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.beginTransaction();
            try {
                db.execSQL(MediaVariationsIndexDatabase.SQL_DROP_TABLE);
                db.setTransactionSuccessful();
                db.endTransaction();
                onCreate(db);
            } catch (Throwable th) {
                db.endTransaction();
                throw th;
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            onUpgrade(db, oldVersion, newVersion);
        }
    }
}
