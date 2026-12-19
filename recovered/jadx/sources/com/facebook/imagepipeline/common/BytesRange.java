package com.facebook.imagepipeline.common;

import com.facebook.common.internal.Preconditions;
import com.facebook.common.util.HashCodeUtil;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public class BytesRange {
    public static final int TO_END_OF_CONTENT = Integer.MAX_VALUE;

    @Nullable
    private static Pattern sHeaderParsingRegEx;
    public final int from;

    /* JADX INFO: renamed from: to */
    public final int f105to;

    public BytesRange(int from, int to) {
        this.from = from;
        this.f105to = to;
    }

    public String toHttpRangeHeaderValue() {
        return String.format((Locale) null, "bytes=%s-%s", valueOrEmpty(this.from), valueOrEmpty(this.f105to));
    }

    public boolean contains(@Nullable BytesRange compare) {
        return compare != null && this.from <= compare.from && this.f105to >= compare.f105to;
    }

    public String toString() {
        return String.format((Locale) null, "%s-%s", valueOrEmpty(this.from), valueOrEmpty(this.f105to));
    }

    private static String valueOrEmpty(int n) {
        return n == Integer.MAX_VALUE ? "" : Integer.toString(n);
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof BytesRange)) {
            return false;
        }
        BytesRange that = (BytesRange) other;
        return this.from == that.from && this.f105to == that.f105to;
    }

    public int hashCode() {
        return HashCodeUtil.hashCode(this.from, this.f105to);
    }

    public static BytesRange from(int from) {
        Preconditions.checkArgument(from >= 0);
        return new BytesRange(from, Integer.MAX_VALUE);
    }

    public static BytesRange toMax(int to) {
        Preconditions.checkArgument(to > 0);
        return new BytesRange(0, to);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.facebook.imagepipeline.common.BytesRange] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Nullable
    public static BytesRange fromContentRangeHeader(@Nullable String str) throws IllegalArgumentException {
        ?? bytesRange = 0;
        bytesRange = 0;
        if (str != null) {
            if (sHeaderParsingRegEx == null) {
                sHeaderParsingRegEx = Pattern.compile("[-/ ]");
            }
            try {
                String[] strArrSplit = sHeaderParsingRegEx.split(str);
                Preconditions.checkArgument(strArrSplit.length == 4);
                Preconditions.checkArgument(strArrSplit[0].equals("bytes"));
                int i = Integer.parseInt(strArrSplit[1]);
                int i2 = Integer.parseInt(strArrSplit[2]);
                int i3 = Integer.parseInt(strArrSplit[3]);
                Preconditions.checkArgument(i2 > i);
                Preconditions.checkArgument(i3 > i2);
                if (i2 < i3 - 1) {
                    bytesRange = new BytesRange(i, i2);
                } else {
                    bytesRange = new BytesRange(i, Integer.MAX_VALUE);
                }
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(String.format((Locale) bytesRange, "Invalid Content-Range header value: \"%s\"", str), e);
            }
        }
        return bytesRange;
    }
}
