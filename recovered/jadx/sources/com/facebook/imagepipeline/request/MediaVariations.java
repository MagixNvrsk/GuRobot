package com.facebook.imagepipeline.request;

import android.net.Uri;
import com.facebook.common.internal.Objects;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public class MediaVariations {
    public static final String SOURCE_ID_EXTRACTOR = "id_extractor";
    public static final String SOURCE_IMAGE_REQUEST = "request";
    public static final String SOURCE_INDEX_DB = "index_db";
    private final boolean mForceRequestForSpecifiedUri;
    private final String mMediaId;
    private final String mSource;

    @Nullable
    private final List<Variant> mVariants;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Source {
    }

    private MediaVariations(Builder builder) {
        this.mMediaId = builder.mMediaId;
        this.mVariants = builder.mVariants;
        this.mForceRequestForSpecifiedUri = builder.mForceRequestForSpecifiedUri;
        this.mSource = builder.mSource;
    }

    public String getMediaId() {
        return this.mMediaId;
    }

    public int getVariantsCount() {
        if (this.mVariants == null) {
            return 0;
        }
        return this.mVariants.size();
    }

    public Variant getVariant(int index) {
        return this.mVariants.get(index);
    }

    public List<Variant> getSortedVariants(Comparator<Variant> comparator) {
        int variantsCount = getVariantsCount();
        if (variantsCount == 0) {
            return Collections.emptyList();
        }
        List<Variant> variants = new ArrayList<>(variantsCount);
        for (int i = 0; i < variantsCount; i++) {
            variants.add(this.mVariants.get(i));
        }
        Collections.sort(variants, comparator);
        return variants;
    }

    public boolean shouldForceRequestForSpecifiedUri() {
        return this.mForceRequestForSpecifiedUri;
    }

    public String getSource() {
        return this.mSource;
    }

    public boolean equals(Object o) {
        if (!(o instanceof MediaVariations)) {
            return false;
        }
        MediaVariations otherVariations = (MediaVariations) o;
        return Objects.equal(this.mMediaId, otherVariations.mMediaId) && this.mForceRequestForSpecifiedUri == otherVariations.mForceRequestForSpecifiedUri && Objects.equal(this.mVariants, otherVariations.mVariants);
    }

    public int hashCode() {
        return Objects.hashCode(this.mMediaId, Boolean.valueOf(this.mForceRequestForSpecifiedUri), this.mVariants, this.mSource);
    }

    public String toString() {
        return String.format((Locale) null, "%s-%b-%s-%s", this.mMediaId, Boolean.valueOf(this.mForceRequestForSpecifiedUri), this.mVariants, this.mSource);
    }

    public static final class Variant {

        @Nullable
        private final ImageRequest.CacheChoice mCacheChoice;
        private final int mHeight;
        private final Uri mUri;
        private final int mWidth;

        public Variant(Uri uri, int width, int height) {
            this(uri, width, height, null);
        }

        public Variant(Uri uri, int width, int height, @Nullable ImageRequest.CacheChoice cacheChoice) {
            this.mUri = uri;
            this.mWidth = width;
            this.mHeight = height;
            this.mCacheChoice = cacheChoice;
        }

        public Uri getUri() {
            return this.mUri;
        }

        public int getWidth() {
            return this.mWidth;
        }

        public int getHeight() {
            return this.mHeight;
        }

        @Nullable
        public ImageRequest.CacheChoice getCacheChoice() {
            return this.mCacheChoice;
        }

        public boolean equals(Object o) {
            if (!(o instanceof Variant)) {
                return false;
            }
            Variant otherVariant = (Variant) o;
            return Objects.equal(this.mUri, otherVariant.mUri) && this.mWidth == otherVariant.mWidth && this.mHeight == otherVariant.mHeight && this.mCacheChoice == otherVariant.mCacheChoice;
        }

        public int hashCode() {
            int hashCode = this.mUri.hashCode();
            return (((hashCode * 31) + this.mWidth) * 31) + this.mHeight;
        }

        public String toString() {
            return String.format((Locale) null, "%dx%d %s %s", Integer.valueOf(this.mWidth), Integer.valueOf(this.mHeight), this.mUri, this.mCacheChoice);
        }
    }

    @Nullable
    public static MediaVariations forMediaId(@Nullable String mediaId) {
        if (mediaId == null || mediaId.isEmpty()) {
            return null;
        }
        return newBuilderForMediaId(mediaId).build();
    }

    public static Builder newBuilderForMediaId(String mediaId) {
        return new Builder(mediaId);
    }

    public static class Builder {
        private boolean mForceRequestForSpecifiedUri;
        private final String mMediaId;
        private String mSource;
        private List<Variant> mVariants;

        private Builder(String mediaId) {
            this.mForceRequestForSpecifiedUri = false;
            this.mSource = MediaVariations.SOURCE_IMAGE_REQUEST;
            this.mMediaId = mediaId;
        }

        public Builder addVariant(Uri uri, int width, int height) {
            return addVariant(uri, width, height, null);
        }

        public Builder addVariant(Uri uri, int width, int height, ImageRequest.CacheChoice cacheChoice) {
            if (this.mVariants == null) {
                this.mVariants = new ArrayList();
            }
            this.mVariants.add(new Variant(uri, width, height, cacheChoice));
            return this;
        }

        public Builder setForceRequestForSpecifiedUri(boolean forceRequestForSpecifiedUri) {
            this.mForceRequestForSpecifiedUri = forceRequestForSpecifiedUri;
            return this;
        }

        public Builder setSource(String source) {
            this.mSource = source;
            return this;
        }

        public MediaVariations build() {
            return new MediaVariations(this);
        }
    }
}
