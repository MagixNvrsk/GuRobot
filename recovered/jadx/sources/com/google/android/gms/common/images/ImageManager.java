package com.google.android.gms.common.images;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.support.v4.util.LruCache;
import android.util.Log;
import android.widget.ImageView;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.util.zzs;
import com.google.android.gms.internal.zzrc;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class ImageManager {

    /* JADX INFO: renamed from: wr */
    private static final Object f260wr = new Object();

    /* JADX INFO: renamed from: ws */
    private static HashSet<Uri> f261ws = new HashSet<>();

    /* JADX INFO: renamed from: wt */
    private static ImageManager f262wt;

    /* JADX INFO: renamed from: wu */
    private static ImageManager f263wu;
    private final Context mContext;

    /* JADX INFO: renamed from: wA */
    private final Map<Uri, Long> f264wA;

    /* JADX INFO: renamed from: ww */
    private final zzb f266ww;

    /* JADX INFO: renamed from: wx */
    private final zzrc f267wx;

    /* JADX INFO: renamed from: wy */
    private final Map<com.google.android.gms.common.images.zza, ImageReceiver> f268wy;

    /* JADX INFO: renamed from: wz */
    private final Map<Uri, ImageReceiver> f269wz;
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: wv */
    private final ExecutorService f265wv = Executors.newFixedThreadPool(4);

    @KeepName
    private final class ImageReceiver extends ResultReceiver {
        private final Uri mUri;

        /* JADX INFO: renamed from: wB */
        private final ArrayList<com.google.android.gms.common.images.zza> f270wB;

        ImageReceiver(Uri uri) {
            super(new Handler(Looper.getMainLooper()));
            this.mUri = uri;
            this.f270wB = new ArrayList<>();
        }

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i, Bundle bundle) {
            ImageManager.this.f265wv.execute(ImageManager.this.new zzc(this.mUri, (ParcelFileDescriptor) bundle.getParcelable("com.google.android.gms.extra.fileDescriptor")));
        }

        public void zzarp() {
            Intent intent = new Intent("com.google.android.gms.common.images.LOAD_IMAGE");
            intent.putExtra("com.google.android.gms.extras.uri", this.mUri);
            intent.putExtra("com.google.android.gms.extras.resultReceiver", this);
            intent.putExtra("com.google.android.gms.extras.priority", 3);
            ImageManager.this.mContext.sendBroadcast(intent);
        }

        public void zzb(com.google.android.gms.common.images.zza zzaVar) {
            com.google.android.gms.common.internal.zzb.zzhi("ImageReceiver.addImageRequest() must be called in the main thread");
            this.f270wB.add(zzaVar);
        }

        public void zzc(com.google.android.gms.common.images.zza zzaVar) {
            com.google.android.gms.common.internal.zzb.zzhi("ImageReceiver.removeImageRequest() must be called in the main thread");
            this.f270wB.remove(zzaVar);
        }
    }

    public interface OnImageLoadedListener {
        void onImageLoaded(Uri uri, Drawable drawable, boolean z);
    }

    @TargetApi(11)
    private static final class zza {
        static int zza(ActivityManager activityManager) {
            return activityManager.getLargeMemoryClass();
        }
    }

    private static final class zzb extends LruCache<com.google.android.gms.common.images.zza.C1042zza, Bitmap> {
        public zzb(Context context) {
            super(zzcc(context));
        }

        @TargetApi(11)
        private static int zzcc(Context context) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            return (int) (((((context.getApplicationInfo().flags & 1048576) != 0) && zzs.zzavn()) ? zza.zza(activityManager) : activityManager.getMemoryClass()) * 1048576 * 0.33f);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.support.v4.util.LruCache
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public int sizeOf(com.google.android.gms.common.images.zza.C1042zza c1042zza, Bitmap bitmap) {
            return bitmap.getHeight() * bitmap.getRowBytes();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.support.v4.util.LruCache
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z, com.google.android.gms.common.images.zza.C1042zza c1042zza, Bitmap bitmap, Bitmap bitmap2) {
            super.entryRemoved(z, c1042zza, bitmap, bitmap2);
        }
    }

    private final class zzc implements Runnable {
        private final Uri mUri;

        /* JADX INFO: renamed from: wD */
        private final ParcelFileDescriptor f273wD;

        public zzc(Uri uri, ParcelFileDescriptor parcelFileDescriptor) {
            this.mUri = uri;
            this.f273wD = parcelFileDescriptor;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.google.android.gms.common.internal.zzb.zzhj("LoadBitmapFromDiskRunnable can't be executed in the main thread");
            boolean z = false;
            Bitmap bitmapDecodeFileDescriptor = null;
            if (this.f273wD != null) {
                try {
                    bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(this.f273wD.getFileDescriptor());
                } catch (OutOfMemoryError e) {
                    String strValueOf = String.valueOf(this.mUri);
                    Log.e("ImageManager", new StringBuilder(String.valueOf(strValueOf).length() + 34).append("OOM while loading bitmap for uri: ").append(strValueOf).toString(), e);
                    z = true;
                }
                try {
                    this.f273wD.close();
                } catch (IOException e2) {
                    Log.e("ImageManager", "closed failed", e2);
                }
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ImageManager.this.mHandler.post(ImageManager.this.new zzf(this.mUri, bitmapDecodeFileDescriptor, z, countDownLatch));
            try {
                countDownLatch.await();
            } catch (InterruptedException e3) {
                String strValueOf2 = String.valueOf(this.mUri);
                Log.w("ImageManager", new StringBuilder(String.valueOf(strValueOf2).length() + 32).append("Latch interrupted while posting ").append(strValueOf2).toString());
            }
        }
    }

    private final class zzd implements Runnable {

        /* JADX INFO: renamed from: wE */
        private final com.google.android.gms.common.images.zza f275wE;

        public zzd(com.google.android.gms.common.images.zza zzaVar) {
            this.f275wE = zzaVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.google.android.gms.common.internal.zzb.zzhi("LoadImageRunnable must be executed on the main thread");
            ImageReceiver imageReceiver = (ImageReceiver) ImageManager.this.f268wy.get(this.f275wE);
            if (imageReceiver != null) {
                ImageManager.this.f268wy.remove(this.f275wE);
                imageReceiver.zzc(this.f275wE);
            }
            com.google.android.gms.common.images.zza.C1042zza c1042zza = this.f275wE.f280wG;
            if (c1042zza.uri == null) {
                this.f275wE.zza(ImageManager.this.mContext, ImageManager.this.f267wx, true);
                return;
            }
            Bitmap bitmapZza = ImageManager.this.zza(c1042zza);
            if (bitmapZza != null) {
                this.f275wE.zza(ImageManager.this.mContext, bitmapZza, true);
                return;
            }
            Long l = (Long) ImageManager.this.f264wA.get(c1042zza.uri);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() < 3600000) {
                    this.f275wE.zza(ImageManager.this.mContext, ImageManager.this.f267wx, true);
                    return;
                }
                ImageManager.this.f264wA.remove(c1042zza.uri);
            }
            this.f275wE.zza(ImageManager.this.mContext, ImageManager.this.f267wx);
            ImageReceiver imageReceiver2 = (ImageReceiver) ImageManager.this.f269wz.get(c1042zza.uri);
            if (imageReceiver2 == null) {
                imageReceiver2 = ImageManager.this.new ImageReceiver(c1042zza.uri);
                ImageManager.this.f269wz.put(c1042zza.uri, imageReceiver2);
            }
            imageReceiver2.zzb(this.f275wE);
            if (!(this.f275wE instanceof com.google.android.gms.common.images.zza.zzc)) {
                ImageManager.this.f268wy.put(this.f275wE, imageReceiver2);
            }
            synchronized (ImageManager.f260wr) {
                if (!ImageManager.f261ws.contains(c1042zza.uri)) {
                    ImageManager.f261ws.add(c1042zza.uri);
                    imageReceiver2.zzarp();
                }
            }
        }
    }

    @TargetApi(14)
    private static final class zze implements ComponentCallbacks2 {

        /* JADX INFO: renamed from: ww */
        private final zzb f276ww;

        public zze(zzb zzbVar) {
            this.f276ww = zzbVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.f276ww.evictAll();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i) {
            if (i >= 60) {
                this.f276ww.evictAll();
            } else if (i >= 20) {
                this.f276ww.trimToSize(this.f276ww.size() / 2);
            }
        }
    }

    private final class zzf implements Runnable {
        private final Bitmap mBitmap;
        private final Uri mUri;

        /* JADX INFO: renamed from: wF */
        private boolean f278wF;
        private final CountDownLatch zzale;

        public zzf(Uri uri, Bitmap bitmap, boolean z, CountDownLatch countDownLatch) {
            this.mUri = uri;
            this.mBitmap = bitmap;
            this.f278wF = z;
            this.zzale = countDownLatch;
        }

        private void zza(ImageReceiver imageReceiver, boolean z) {
            ArrayList arrayList = imageReceiver.f270wB;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                com.google.android.gms.common.images.zza zzaVar = (com.google.android.gms.common.images.zza) arrayList.get(i);
                if (z) {
                    zzaVar.zza(ImageManager.this.mContext, this.mBitmap, false);
                } else {
                    ImageManager.this.f264wA.put(this.mUri, Long.valueOf(SystemClock.elapsedRealtime()));
                    zzaVar.zza(ImageManager.this.mContext, ImageManager.this.f267wx, false);
                }
                if (!(zzaVar instanceof com.google.android.gms.common.images.zza.zzc)) {
                    ImageManager.this.f268wy.remove(zzaVar);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            com.google.android.gms.common.internal.zzb.zzhi("OnBitmapLoadedRunnable must be executed in the main thread");
            boolean z = this.mBitmap != null;
            if (ImageManager.this.f266ww != null) {
                if (this.f278wF) {
                    ImageManager.this.f266ww.evictAll();
                    System.gc();
                    this.f278wF = false;
                    ImageManager.this.mHandler.post(this);
                    return;
                }
                if (z) {
                    ImageManager.this.f266ww.put(new com.google.android.gms.common.images.zza.C1042zza(this.mUri), this.mBitmap);
                }
            }
            ImageReceiver imageReceiver = (ImageReceiver) ImageManager.this.f269wz.remove(this.mUri);
            if (imageReceiver != null) {
                zza(imageReceiver, z);
            }
            this.zzale.countDown();
            synchronized (ImageManager.f260wr) {
                ImageManager.f261ws.remove(this.mUri);
            }
        }
    }

    private ImageManager(Context context, boolean z) {
        this.mContext = context.getApplicationContext();
        if (z) {
            this.f266ww = new zzb(this.mContext);
            if (zzs.zzavq()) {
                zzarn();
            }
        } else {
            this.f266ww = null;
        }
        this.f267wx = new zzrc();
        this.f268wy = new HashMap();
        this.f269wz = new HashMap();
        this.f264wA = new HashMap();
    }

    public static ImageManager create(Context context) {
        return zzg(context, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap zza(com.google.android.gms.common.images.zza.C1042zza c1042zza) {
        if (this.f266ww == null) {
            return null;
        }
        return this.f266ww.get(c1042zza);
    }

    @TargetApi(14)
    private void zzarn() {
        this.mContext.registerComponentCallbacks(new zze(this.f266ww));
    }

    public static ImageManager zzg(Context context, boolean z) {
        if (z) {
            if (f263wu == null) {
                f263wu = new ImageManager(context, true);
            }
            return f263wu;
        }
        if (f262wt == null) {
            f262wt = new ImageManager(context, false);
        }
        return f262wt;
    }

    public void loadImage(ImageView imageView, int i) {
        zza(new com.google.android.gms.common.images.zza.zzb(imageView, i));
    }

    public void loadImage(ImageView imageView, Uri uri) {
        zza(new com.google.android.gms.common.images.zza.zzb(imageView, uri));
    }

    public void loadImage(ImageView imageView, Uri uri, int i) {
        com.google.android.gms.common.images.zza.zzb zzbVar = new com.google.android.gms.common.images.zza.zzb(imageView, uri);
        zzbVar.zzfy(i);
        zza(zzbVar);
    }

    public void loadImage(OnImageLoadedListener onImageLoadedListener, Uri uri) {
        zza(new com.google.android.gms.common.images.zza.zzc(onImageLoadedListener, uri));
    }

    public void loadImage(OnImageLoadedListener onImageLoadedListener, Uri uri, int i) {
        com.google.android.gms.common.images.zza.zzc zzcVar = new com.google.android.gms.common.images.zza.zzc(onImageLoadedListener, uri);
        zzcVar.zzfy(i);
        zza(zzcVar);
    }

    public void zza(com.google.android.gms.common.images.zza zzaVar) {
        com.google.android.gms.common.internal.zzb.zzhi("ImageManager.loadImage() must be called in the main thread");
        new zzd(zzaVar).run();
    }
}
