package com.facebook.imagepipeline.producers;

import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.cache.MemoryCache;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: loaded from: classes.dex */
public class EncodedMemoryCacheProducer implements Producer<EncodedImage> {
    public static final String EXTRA_CACHED_VALUE_FOUND = "cached_value_found";
    public static final String PRODUCER_NAME = "EncodedMemoryCacheProducer";
    private final CacheKeyFactory mCacheKeyFactory;
    private final Producer<EncodedImage> mInputProducer;
    private final MemoryCache<CacheKey, PooledByteBuffer> mMemoryCache;

    public EncodedMemoryCacheProducer(MemoryCache<CacheKey, PooledByteBuffer> memoryCache, CacheKeyFactory cacheKeyFactory, Producer<EncodedImage> inputProducer) {
        this.mMemoryCache = memoryCache;
        this.mCacheKeyFactory = cacheKeyFactory;
        this.mInputProducer = inputProducer;
    }

    @Override // com.facebook.imagepipeline.producers.Producer
    public void produceResults(Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        String requestId = producerContext.getId();
        ProducerListener listener = producerContext.getListener();
        listener.onProducerStart(requestId, PRODUCER_NAME);
        ImageRequest imageRequest = producerContext.getImageRequest();
        CacheKey cacheKey = this.mCacheKeyFactory.getEncodedCacheKey(imageRequest, producerContext.getCallerContext());
        CloseableReference<PooledByteBuffer> cachedReference = this.mMemoryCache.get(cacheKey);
        try {
            if (cachedReference != null) {
                EncodedImage cachedEncodedImage = new EncodedImage(cachedReference);
                try {
                    listener.onProducerFinishWithSuccess(requestId, PRODUCER_NAME, listener.requiresExtraMap(requestId) ? ImmutableMap.m14of("cached_value_found", "true") : null);
                    listener.onUltimateProducerReached(requestId, PRODUCER_NAME, true);
                    consumer.onProgressUpdate(1.0f);
                    consumer.onNewResult(cachedEncodedImage, 1);
                    EncodedImage.closeSafely(cachedEncodedImage);
                    CloseableReference.closeSafely(cachedReference);
                    return;
                } catch (Throwable th) {
                    EncodedImage.closeSafely(cachedEncodedImage);
                    throw th;
                }
            }
            if (producerContext.getLowestPermittedRequestLevel().getValue() >= ImageRequest.RequestLevel.ENCODED_MEMORY_CACHE.getValue()) {
                listener.onProducerFinishWithSuccess(requestId, PRODUCER_NAME, listener.requiresExtraMap(requestId) ? ImmutableMap.m14of("cached_value_found", "false") : null);
                listener.onUltimateProducerReached(requestId, PRODUCER_NAME, false);
                consumer.onNewResult(null, 1);
                CloseableReference.closeSafely(cachedReference);
                return;
            }
            Consumer consumerOfInputProducer = new EncodedMemoryCacheConsumer(consumer, this.mMemoryCache, cacheKey);
            listener.onProducerFinishWithSuccess(requestId, PRODUCER_NAME, listener.requiresExtraMap(requestId) ? ImmutableMap.m14of("cached_value_found", "false") : null);
            this.mInputProducer.produceResults(consumerOfInputProducer, producerContext);
            CloseableReference.closeSafely(cachedReference);
        } catch (Throwable th2) {
            CloseableReference.closeSafely(cachedReference);
            throw th2;
        }
    }

    private static class EncodedMemoryCacheConsumer extends DelegatingConsumer<EncodedImage, EncodedImage> {
        private final MemoryCache<CacheKey, PooledByteBuffer> mMemoryCache;
        private final CacheKey mRequestedCacheKey;

        public EncodedMemoryCacheConsumer(Consumer<EncodedImage> consumer, MemoryCache<CacheKey, PooledByteBuffer> memoryCache, CacheKey requestedCacheKey) {
            super(consumer);
            this.mMemoryCache = memoryCache;
            this.mRequestedCacheKey = requestedCacheKey;
        }

        @Override // com.facebook.imagepipeline.producers.BaseConsumer
        public void onNewResultImpl(EncodedImage newResult, int status) {
            if (isNotLast(status) || newResult == null || statusHasAnyFlag(status, 10)) {
                getConsumer().onNewResult(newResult, status);
                return;
            }
            CloseableReference<PooledByteBuffer> ref = newResult.getByteBufferRef();
            if (ref != null) {
                try {
                    CloseableReference<PooledByteBuffer> cachedResult = this.mMemoryCache.cache(this.mRequestedCacheKey, ref);
                    CloseableReference.closeSafely(ref);
                    if (cachedResult != null) {
                        try {
                            EncodedImage cachedEncodedImage = new EncodedImage(cachedResult);
                            cachedEncodedImage.copyMetaDataFrom(newResult);
                            CloseableReference.closeSafely(cachedResult);
                            try {
                                getConsumer().onProgressUpdate(1.0f);
                                getConsumer().onNewResult(cachedEncodedImage, status);
                                return;
                            } finally {
                                EncodedImage.closeSafely(cachedEncodedImage);
                            }
                        } catch (Throwable th) {
                            CloseableReference.closeSafely(cachedResult);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    CloseableReference.closeSafely(ref);
                    throw th2;
                }
            }
            getConsumer().onNewResult(newResult, status);
        }
    }
}
