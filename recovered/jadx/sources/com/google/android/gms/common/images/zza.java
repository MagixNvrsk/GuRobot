package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.internal.zzra;
import com.google.android.gms.internal.zzrb;
import com.google.android.gms.internal.zzrc;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class zza {

    /* JADX INFO: renamed from: wG */
    final C1042zza f280wG;

    /* JADX INFO: renamed from: wI */
    protected int f282wI;

    /* JADX INFO: renamed from: wH */
    protected int f281wH = 0;

    /* JADX INFO: renamed from: wJ */
    protected boolean f283wJ = false;

    /* JADX INFO: renamed from: wK */
    private boolean f284wK = true;

    /* JADX INFO: renamed from: wL */
    private boolean f285wL = false;

    /* JADX INFO: renamed from: wM */
    private boolean f286wM = true;

    /* JADX INFO: renamed from: com.google.android.gms.common.images.zza$zza, reason: collision with other inner class name */
    static final class C1042zza {
        public final Uri uri;

        public C1042zza(Uri uri) {
            this.uri = uri;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C1042zza)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            return zzaa.equal(((C1042zza) obj).uri, this.uri);
        }

        public int hashCode() {
            return zzaa.hashCode(this.uri);
        }
    }

    public static final class zzb extends zza {

        /* JADX INFO: renamed from: wN */
        private WeakReference<ImageView> f287wN;

        public zzb(ImageView imageView, int i) {
            super(null, i);
            com.google.android.gms.common.internal.zzb.zzu(imageView);
            this.f287wN = new WeakReference<>(imageView);
        }

        public zzb(ImageView imageView, Uri uri) {
            super(uri, 0);
            com.google.android.gms.common.internal.zzb.zzu(imageView);
            this.f287wN = new WeakReference<>(imageView);
        }

        private void zza(ImageView imageView, Drawable drawable, boolean z, boolean z2, boolean z3) {
            boolean z4 = (z2 || z3) ? false : true;
            if (z4 && (imageView instanceof zzrb)) {
                int iZzars = ((zzrb) imageView).zzars();
                if (this.f282wI != 0 && iZzars == this.f282wI) {
                    return;
                }
            }
            boolean zZzc = zzc(z, z2);
            Drawable drawableZza = zZzc ? zza(imageView.getDrawable(), drawable) : drawable;
            imageView.setImageDrawable(drawableZza);
            if (imageView instanceof zzrb) {
                zzrb zzrbVar = (zzrb) imageView;
                zzrbVar.zzp(z3 ? this.f280wG.uri : null);
                zzrbVar.zzga(z4 ? this.f282wI : 0);
            }
            if (zZzc) {
                ((zzra) drawableZza).startTransition(250);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zzb)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            ImageView imageView = this.f287wN.get();
            ImageView imageView2 = ((zzb) obj).f287wN.get();
            return (imageView2 == null || imageView == null || !zzaa.equal(imageView2, imageView)) ? false : true;
        }

        public int hashCode() {
            return 0;
        }

        @Override // com.google.android.gms.common.images.zza
        protected void zza(Drawable drawable, boolean z, boolean z2, boolean z3) {
            ImageView imageView = this.f287wN.get();
            if (imageView != null) {
                zza(imageView, drawable, z, z2, z3);
            }
        }
    }

    public static final class zzc extends zza {

        /* JADX INFO: renamed from: wO */
        private WeakReference<ImageManager.OnImageLoadedListener> f288wO;

        public zzc(ImageManager.OnImageLoadedListener onImageLoadedListener, Uri uri) {
            super(uri, 0);
            com.google.android.gms.common.internal.zzb.zzu(onImageLoadedListener);
            this.f288wO = new WeakReference<>(onImageLoadedListener);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof zzc)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            zzc zzcVar = (zzc) obj;
            ImageManager.OnImageLoadedListener onImageLoadedListener = this.f288wO.get();
            ImageManager.OnImageLoadedListener onImageLoadedListener2 = zzcVar.f288wO.get();
            return onImageLoadedListener2 != null && onImageLoadedListener != null && zzaa.equal(onImageLoadedListener2, onImageLoadedListener) && zzaa.equal(zzcVar.f280wG, this.f280wG);
        }

        public int hashCode() {
            return zzaa.hashCode(this.f280wG);
        }

        @Override // com.google.android.gms.common.images.zza
        protected void zza(Drawable drawable, boolean z, boolean z2, boolean z3) {
            ImageManager.OnImageLoadedListener onImageLoadedListener;
            if (z2 || (onImageLoadedListener = this.f288wO.get()) == null) {
                return;
            }
            onImageLoadedListener.onImageLoaded(this.f280wG.uri, drawable, z3);
        }
    }

    public zza(Uri uri, int i) {
        this.f282wI = 0;
        this.f280wG = new C1042zza(uri);
        this.f282wI = i;
    }

    private Drawable zza(Context context, zzrc zzrcVar, int i) {
        return context.getResources().getDrawable(i);
    }

    protected zzra zza(Drawable drawable, Drawable drawable2) {
        if (drawable == null) {
            drawable = null;
        } else if (drawable instanceof zzra) {
            drawable = ((zzra) drawable).zzarq();
        }
        return new zzra(drawable, drawable2);
    }

    void zza(Context context, Bitmap bitmap, boolean z) {
        com.google.android.gms.common.internal.zzb.zzu(bitmap);
        zza(new BitmapDrawable(context.getResources(), bitmap), z, false, true);
    }

    void zza(Context context, zzrc zzrcVar) {
        if (this.f286wM) {
            zza(null, false, true, false);
        }
    }

    void zza(Context context, zzrc zzrcVar, boolean z) {
        zza(this.f282wI != 0 ? zza(context, zzrcVar, this.f282wI) : null, z, false, false);
    }

    protected abstract void zza(Drawable drawable, boolean z, boolean z2, boolean z3);

    protected boolean zzc(boolean z, boolean z2) {
        return (!this.f284wK || z2 || z) ? false : true;
    }

    public void zzfy(int i) {
        this.f282wI = i;
    }
}
