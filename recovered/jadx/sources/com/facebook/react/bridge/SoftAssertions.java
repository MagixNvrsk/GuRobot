package com.facebook.react.bridge;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class SoftAssertions {
    public static void assertUnreachable(String message) {
        throw new AssertionException(message);
    }

    public static void assertCondition(boolean condition, String message) {
        if (!condition) {
            throw new AssertionException(message);
        }
    }

    public static <T> T assertNotNull(@Nullable T instance) {
        if (instance == null) {
            throw new AssertionException("Expected object to not be null!");
        }
        return instance;
    }
}
