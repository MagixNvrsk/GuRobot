package com.facebook.imagepipeline.producers;

import bolts.Continuation;
import bolts.Task;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.internal.VisibleForTesting;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.cache.CacheKeyFactory;
import com.facebook.imagepipeline.cache.MediaVariationsIndex;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.MediaVariations;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class MediaVariationsFallbackProducer implements Producer<EncodedImage> {
    public static final String EXTRA_CACHED_VALUE_FOUND = "cached_value_found";
    public static final String EXTRA_CACHED_VALUE_USED_AS_LAST = "cached_value_used_as_last";
    public static final String EXTRA_VARIANTS_COUNT = "variants_count";
    public static final String EXTRA_VARIANTS_SOURCE = "variants_source";
    public static final String PRODUCER_NAME = "MediaVariationsFallbackProducer";
    private final CacheKeyFactory mCacheKeyFactory;
    private final BufferedDiskCache mDefaultBufferedDiskCache;
    private final Producer<EncodedImage> mInputProducer;
    private final MediaVariationsIndex mMediaVariationsIndex;
    private final BufferedDiskCache mSmallImageBufferedDiskCache;

    public MediaVariationsFallbackProducer(BufferedDiskCache defaultBufferedDiskCache, BufferedDiskCache smallImageBufferedDiskCache, CacheKeyFactory cacheKeyFactory, MediaVariationsIndex mediaVariationsIndex, Producer<EncodedImage> inputProducer) {
        this.mDefaultBufferedDiskCache = defaultBufferedDiskCache;
        this.mSmallImageBufferedDiskCache = smallImageBufferedDiskCache;
        this.mCacheKeyFactory = cacheKeyFactory;
        this.mMediaVariationsIndex = mediaVariationsIndex;
        this.mInputProducer = inputProducer;
    }

    @Override // com.facebook.imagepipeline.producers.Producer
    public void produceResults(final Consumer<EncodedImage> consumer, final ProducerContext producerContext) {
        final ImageRequest imageRequest = producerContext.getImageRequest();
        final ResizeOptions resizeOptions = imageRequest.getResizeOptions();
        final MediaVariations mediaVariations = imageRequest.getMediaVariations();
        if (!imageRequest.isDiskCacheEnabled() || resizeOptions == null || resizeOptions.height <= 0 || resizeOptions.width <= 0 || imageRequest.getBytesRange() != null) {
            startInputProducerWithExistingConsumer(consumer, producerContext);
            return;
        }
        if (mediaVariations == null) {
            startInputProducerWithExistingConsumer(consumer, producerContext);
            return;
        }
        producerContext.getListener().onProducerStart(producerContext.getId(), PRODUCER_NAME);
        final AtomicBoolean isCancelled = new AtomicBoolean(false);
        if (mediaVariations.getVariantsCount() > 0) {
            chooseFromVariants(consumer, producerContext, imageRequest, mediaVariations, resizeOptions, isCancelled);
        } else {
            MediaVariations.Builder mediaVariationsBuilder = MediaVariations.newBuilderForMediaId(mediaVariations.getMediaId()).setForceRequestForSpecifiedUri(mediaVariations.shouldForceRequestForSpecifiedUri()).setSource(MediaVariations.SOURCE_INDEX_DB);
            Task<MediaVariations> indexedMediaVariationsTask = this.mMediaVariationsIndex.getCachedVariants(mediaVariations.getMediaId(), mediaVariationsBuilder);
            indexedMediaVariationsTask.continueWith(new Continuation<MediaVariations, Object>() { // from class: com.facebook.imagepipeline.producers.MediaVariationsFallbackProducer.1
                @Override // bolts.Continuation
                public Object then(Task<MediaVariations> task) throws Exception {
                    Task<MediaVariations> task2;
                    if (!task.isCancelled() && !task.isFaulted()) {
                        try {
                            if (task.getResult() == null) {
                                MediaVariationsFallbackProducer.this.startInputProducerWithWrappedConsumer(consumer, producerContext, mediaVariations.getMediaId());
                                task2 = null;
                            } else {
                                task2 = MediaVariationsFallbackProducer.this.chooseFromVariants(consumer, producerContext, imageRequest, task.getResult(), resizeOptions, isCancelled);
                            }
                            return task2;
                        } catch (Exception e) {
                            return null;
                        }
                    }
                    return task;
                }
            });
        }
        subscribeTaskForRequestCancellation(isCancelled, producerContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task chooseFromVariants(Consumer<EncodedImage> consumer, ProducerContext producerContext, ImageRequest imageRequest, MediaVariations mediaVariations, ResizeOptions resizeOptions, AtomicBoolean isCancelled) {
        if (mediaVariations.getVariantsCount() == 0) {
            Continuation<EncodedImage, Void> continuation = onFinishDiskReads(consumer, producerContext, imageRequest, mediaVariations, Collections.emptyList(), 0, isCancelled);
            return Task.forResult((EncodedImage) null).continueWith(continuation);
        }
        List<MediaVariations.Variant> sortedVariants = mediaVariations.getSortedVariants(new VariantComparator(resizeOptions));
        return attemptCacheReadForVariant(consumer, producerContext, imageRequest, mediaVariations, sortedVariants, 0, isCancelled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task attemptCacheReadForVariant(Consumer<EncodedImage> consumer, ProducerContext producerContext, ImageRequest imageRequest, MediaVariations mediaVariations, List<MediaVariations.Variant> sortedVariants, int index, AtomicBoolean isCancelled) {
        ImageRequest.CacheChoice cacheChoice;
        MediaVariations.Variant variant = sortedVariants.get(index);
        CacheKey cacheKey = this.mCacheKeyFactory.getEncodedCacheKey(imageRequest, variant.getUri(), producerContext.getCallerContext());
        if (variant.getCacheChoice() == null) {
            cacheChoice = imageRequest.getCacheChoice();
        } else {
            cacheChoice = variant.getCacheChoice();
        }
        BufferedDiskCache preferredCache = cacheChoice == ImageRequest.CacheChoice.SMALL ? this.mSmallImageBufferedDiskCache : this.mDefaultBufferedDiskCache;
        Task<EncodedImage> readTask = preferredCache.get(cacheKey, isCancelled);
        Continuation<EncodedImage, Void> continuation = onFinishDiskReads(consumer, producerContext, imageRequest, mediaVariations, sortedVariants, index, isCancelled);
        return readTask.continueWith(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isBigEnoughForRequestedSize(MediaVariations.Variant variant, ResizeOptions resizeOptions) {
        return variant.getWidth() >= resizeOptions.width && variant.getHeight() >= resizeOptions.height;
    }

    private Continuation<EncodedImage, Void> onFinishDiskReads(final Consumer<EncodedImage> consumer, final ProducerContext producerContext, final ImageRequest imageRequest, final MediaVariations mediaVariations, final List<MediaVariations.Variant> sortedVariants, final int variantsIndex, final AtomicBoolean isCancelled) {
        final String requestId = producerContext.getId();
        final ProducerListener listener = producerContext.getListener();
        return new Continuation<EncodedImage, Void>() { // from class: com.facebook.imagepipeline.producers.MediaVariationsFallbackProducer.2
            @Override // bolts.Continuation
            public Void then(Task<EncodedImage> task) throws Exception {
                boolean triggerNextProducer;
                boolean allowIntermediateResults;
                ProducerContext forwardedProducerContext;
                if (MediaVariationsFallbackProducer.isTaskCancelled(task)) {
                    listener.onProducerFinishWithCancellation(requestId, MediaVariationsFallbackProducer.PRODUCER_NAME, null);
                    consumer.onCancellation();
                    triggerNextProducer = false;
                    allowIntermediateResults = false;
                } else if (task.isFaulted()) {
                    listener.onProducerFinishWithFailure(requestId, MediaVariationsFallbackProducer.PRODUCER_NAME, task.getError(), null);
                    MediaVariationsFallbackProducer.this.startInputProducerWithWrappedConsumer(consumer, producerContext, mediaVariations.getMediaId());
                    triggerNextProducer = true;
                    allowIntermediateResults = true;
                } else {
                    EncodedImage cachedReference = task.getResult();
                    if (cachedReference != null) {
                        boolean useAsLastResult = !mediaVariations.shouldForceRequestForSpecifiedUri() && MediaVariationsFallbackProducer.isBigEnoughForRequestedSize((MediaVariations.Variant) sortedVariants.get(variantsIndex), imageRequest.getResizeOptions());
                        listener.onProducerFinishWithSuccess(requestId, MediaVariationsFallbackProducer.PRODUCER_NAME, MediaVariationsFallbackProducer.getExtraMap(listener, requestId, true, sortedVariants.size(), mediaVariations.getSource(), useAsLastResult));
                        if (useAsLastResult) {
                            listener.onUltimateProducerReached(requestId, MediaVariationsFallbackProducer.PRODUCER_NAME, true);
                            consumer.onProgressUpdate(1.0f);
                        }
                        int status = BaseConsumer.turnOnStatusFlag(BaseConsumer.simpleStatusForIsLast(useAsLastResult), 2);
                        if (!useAsLastResult) {
                            status = BaseConsumer.turnOnStatusFlag(status, 4);
                        }
                        consumer.onNewResult(cachedReference, status);
                        cachedReference.close();
                        triggerNextProducer = !useAsLastResult;
                        allowIntermediateResults = false;
                    } else if (variantsIndex < sortedVariants.size() - 1) {
                        MediaVariationsFallbackProducer.this.attemptCacheReadForVariant(consumer, producerContext, imageRequest, mediaVariations, sortedVariants, variantsIndex + 1, isCancelled);
                        triggerNextProducer = false;
                        allowIntermediateResults = false;
                    } else {
                        listener.onProducerFinishWithSuccess(requestId, MediaVariationsFallbackProducer.PRODUCER_NAME, MediaVariationsFallbackProducer.getExtraMap(listener, requestId, false, sortedVariants.size(), mediaVariations.getSource(), false));
                        triggerNextProducer = true;
                        allowIntermediateResults = true;
                    }
                }
                if (triggerNextProducer) {
                    if (producerContext.isIntermediateResultExpected() && !allowIntermediateResults) {
                        SettableProducerContext settableContext = new SettableProducerContext(producerContext);
                        settableContext.setIsIntermediateResultExpected(false);
                        forwardedProducerContext = settableContext;
                    } else {
                        forwardedProducerContext = producerContext;
                    }
                    MediaVariationsFallbackProducer.this.startInputProducerWithWrappedConsumer(consumer, forwardedProducerContext, mediaVariations.getMediaId());
                    return null;
                }
                return null;
            }
        };
    }

    private void startInputProducerWithExistingConsumer(Consumer<EncodedImage> consumer, ProducerContext producerContext) {
        this.mInputProducer.produceResults(consumer, producerContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startInputProducerWithWrappedConsumer(Consumer<EncodedImage> consumer, ProducerContext producerContext, String mediaId) {
        this.mInputProducer.produceResults(new MediaVariationsConsumer(consumer, producerContext, mediaId), producerContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isTaskCancelled(Task<?> task) {
        return task.isCancelled() || (task.isFaulted() && (task.getError() instanceof CancellationException));
    }

    @VisibleForTesting
    static Map<String, String> getExtraMap(ProducerListener listener, String requestId, boolean valueFound, int variantsCount, String variantsSource, boolean useAsLastResult) {
        if (!listener.requiresExtraMap(requestId)) {
            return null;
        }
        if (valueFound) {
            return ImmutableMap.m17of("cached_value_found", String.valueOf(true), EXTRA_CACHED_VALUE_USED_AS_LAST, String.valueOf(useAsLastResult), EXTRA_VARIANTS_COUNT, String.valueOf(variantsCount), EXTRA_VARIANTS_SOURCE, variantsSource);
        }
        return ImmutableMap.m16of("cached_value_found", String.valueOf(false), EXTRA_VARIANTS_COUNT, String.valueOf(variantsCount), EXTRA_VARIANTS_SOURCE, variantsSource);
    }

    private void subscribeTaskForRequestCancellation(final AtomicBoolean isCancelled, ProducerContext producerContext) {
        producerContext.addCallbacks(new BaseProducerContextCallbacks() { // from class: com.facebook.imagepipeline.producers.MediaVariationsFallbackProducer.3
            @Override // com.facebook.imagepipeline.producers.BaseProducerContextCallbacks, com.facebook.imagepipeline.producers.ProducerContextCallbacks
            public void onCancellationRequested() {
                isCancelled.set(true);
            }
        });
    }

    @VisibleForTesting
    class MediaVariationsConsumer extends DelegatingConsumer<EncodedImage, EncodedImage> {
        private final String mMediaId;
        private final ProducerContext mProducerContext;

        public MediaVariationsConsumer(Consumer<EncodedImage> consumer, ProducerContext producerContext, String mediaId) {
            super(consumer);
            this.mProducerContext = producerContext;
            this.mMediaId = mediaId;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.BaseConsumer
        public void onNewResultImpl(EncodedImage newResult, int status) {
            if (isLast(status) && newResult != null && !statusHasFlag(status, 8)) {
                storeResultInDatabase(newResult);
            }
            getConsumer().onNewResult(newResult, status);
        }

        private void storeResultInDatabase(EncodedImage newResult) {
            ImageRequest imageRequest = this.mProducerContext.getImageRequest();
            if (imageRequest.isDiskCacheEnabled() && this.mMediaId != null) {
                ImageRequest.CacheChoice cacheChoice = imageRequest.getCacheChoice() == null ? ImageRequest.CacheChoice.DEFAULT : imageRequest.getCacheChoice();
                CacheKey cacheKey = MediaVariationsFallbackProducer.this.mCacheKeyFactory.getEncodedCacheKey(imageRequest, this.mProducerContext.getCallerContext());
                MediaVariationsFallbackProducer.this.mMediaVariationsIndex.saveCachedVariant(this.mMediaId, cacheChoice, cacheKey, newResult);
            }
        }
    }

    @VisibleForTesting
    static class VariantComparator implements Comparator<MediaVariations.Variant> {
        private final ResizeOptions mResizeOptions;

        VariantComparator(ResizeOptions resizeOptions) {
            this.mResizeOptions = resizeOptions;
        }

        @Override // java.util.Comparator
        public int compare(MediaVariations.Variant o1, MediaVariations.Variant o2) {
            boolean o1BigEnough = MediaVariationsFallbackProducer.isBigEnoughForRequestedSize(o1, this.mResizeOptions);
            boolean o2BigEnough = MediaVariationsFallbackProducer.isBigEnoughForRequestedSize(o2, this.mResizeOptions);
            if (o1BigEnough && o2BigEnough) {
                return o1.getWidth() - o2.getWidth();
            }
            if (o1BigEnough) {
                return -1;
            }
            if (o2BigEnough) {
                return 1;
            }
            return o2.getWidth() - o1.getWidth();
        }
    }
}
