package com.facebook.imagepipeline.platform;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import android.support.v4.util.Pools;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.VisibleForTesting;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.streams.LimitedInputStream;
import com.facebook.common.streams.TailAppendingInputStream;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.memory.BitmapPool;
import com.facebook.imageutils.BitmapUtil;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
@TargetApi(21)
public class ArtDecoder implements PlatformDecoder {
    private static final int DECODE_BUFFER_SIZE = 16384;
    private final BitmapPool mBitmapPool;

    @VisibleForTesting
    final Pools.SynchronizedPool<ByteBuffer> mDecodeBuffers;
    private static final Class<?> TAG = ArtDecoder.class;
    private static final byte[] EOI_TAIL = {-1, -39};

    public ArtDecoder(BitmapPool bitmapPool, int maxNumThreads, Pools.SynchronizedPool decodeBuffers) {
        this.mBitmapPool = bitmapPool;
        this.mDecodeBuffers = decodeBuffers;
        for (int i = 0; i < maxNumThreads; i++) {
            this.mDecodeBuffers.release(ByteBuffer.allocate(16384));
        }
    }

    @Override // com.facebook.imagepipeline.platform.PlatformDecoder
    public CloseableReference<Bitmap> decodeFromEncodedImage(EncodedImage encodedImage, Bitmap.Config bitmapConfig, @Nullable Rect regionToDecode) {
        BitmapFactory.Options options = getDecodeOptionsForStream(encodedImage, bitmapConfig);
        boolean retryOnFail = options.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            return decodeStaticImageFromStream(encodedImage.getInputStream(), options, regionToDecode);
        } catch (RuntimeException re) {
            if (retryOnFail) {
                return decodeFromEncodedImage(encodedImage, Bitmap.Config.ARGB_8888, regionToDecode);
            }
            throw re;
        }
    }

    @Override // com.facebook.imagepipeline.platform.PlatformDecoder
    public CloseableReference<Bitmap> decodeJPEGFromEncodedImage(EncodedImage encodedImage, Bitmap.Config bitmapConfig, @Nullable Rect regionToDecode, int length) {
        boolean isJpegComplete = encodedImage.isCompleteAt(length);
        BitmapFactory.Options options = getDecodeOptionsForStream(encodedImage, bitmapConfig);
        InputStream jpegDataStream = encodedImage.getInputStream();
        Preconditions.checkNotNull(jpegDataStream);
        InputStream jpegDataStream2 = encodedImage.getSize() > length ? new LimitedInputStream(jpegDataStream, length) : jpegDataStream;
        InputStream jpegDataStream3 = !isJpegComplete ? new TailAppendingInputStream(jpegDataStream2, EOI_TAIL) : jpegDataStream2;
        boolean retryOnFail = options.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            return decodeStaticImageFromStream(jpegDataStream3, options, regionToDecode);
        } catch (RuntimeException re) {
            if (retryOnFail) {
                return decodeFromEncodedImage(encodedImage, Bitmap.Config.ARGB_8888, regionToDecode);
            }
            throw re;
        }
    }

    protected CloseableReference<Bitmap> decodeStaticImageFromStream(InputStream inputStream, BitmapFactory.Options options, @Nullable Rect regionToDecode) {
        Preconditions.checkNotNull(inputStream);
        int targetWidth = options.outWidth;
        int targetHeight = options.outHeight;
        if (regionToDecode != null) {
            targetWidth = regionToDecode.width();
            targetHeight = regionToDecode.height();
        }
        int sizeInBytes = BitmapUtil.getSizeInByteForBitmap(targetWidth, targetHeight, options.inPreferredConfig);
        Bitmap bitmapToReuse = this.mBitmapPool.get(sizeInBytes);
        if (bitmapToReuse == null) {
            throw new NullPointerException("BitmapPool.get returned null");
        }
        options.inBitmap = bitmapToReuse;
        Bitmap decodedBitmap = null;
        ByteBuffer byteBuffer = this.mDecodeBuffers.acquire();
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(16384);
        }
        try {
            try {
                try {
                    options.inTempStorage = byteBuffer.array();
                    if (regionToDecode != null) {
                        BitmapRegionDecoder bitmapRegionDecoder = null;
                        try {
                            bitmapToReuse.reconfigure(targetWidth, targetHeight, options.inPreferredConfig);
                            bitmapRegionDecoder = BitmapRegionDecoder.newInstance(inputStream, true);
                            decodedBitmap = bitmapRegionDecoder.decodeRegion(regionToDecode, options);
                        } catch (IOException e) {
                            FLog.m40e(TAG, "Could not decode region %s, decoding full bitmap instead.", regionToDecode);
                        } finally {
                            if (bitmapRegionDecoder != null) {
                                bitmapRegionDecoder.recycle();
                            }
                        }
                    }
                    if (decodedBitmap == null) {
                        decodedBitmap = BitmapFactory.decodeStream(inputStream, null, options);
                    }
                    this.mDecodeBuffers.release(byteBuffer);
                    if (bitmapToReuse == decodedBitmap) {
                        return CloseableReference.m97of(decodedBitmap, this.mBitmapPool);
                    }
                    this.mBitmapPool.release(bitmapToReuse);
                    decodedBitmap.recycle();
                    throw new IllegalStateException();
                } catch (RuntimeException re) {
                    this.mBitmapPool.release(bitmapToReuse);
                    throw re;
                }
            } catch (IllegalArgumentException e2) {
                this.mBitmapPool.release(bitmapToReuse);
                try {
                    inputStream.reset();
                    Bitmap naiveDecodedBitmap = BitmapFactory.decodeStream(inputStream);
                    if (naiveDecodedBitmap == null) {
                        throw e2;
                    }
                    CloseableReference<Bitmap> closeableReferenceM97of = CloseableReference.m97of(naiveDecodedBitmap, SimpleBitmapReleaser.getInstance());
                    this.mDecodeBuffers.release(byteBuffer);
                    return closeableReferenceM97of;
                } catch (IOException e3) {
                    throw e2;
                }
            }
        } catch (Throwable th) {
            this.mDecodeBuffers.release(byteBuffer);
            throw th;
        }
    }

    private static BitmapFactory.Options getDecodeOptionsForStream(EncodedImage encodedImage, Bitmap.Config bitmapConfig) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = encodedImage.getSampleSize();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(encodedImage.getInputStream(), null, options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            throw new IllegalArgumentException();
        }
        options.inJustDecodeBounds = false;
        options.inDither = true;
        options.inPreferredConfig = bitmapConfig;
        options.inMutable = true;
        return options;
    }
}
