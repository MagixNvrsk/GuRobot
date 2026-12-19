package com.facebook.common.logging;

/* JADX INFO: loaded from: classes.dex */
public interface LoggingDelegate {
    /* JADX INFO: renamed from: d */
    void mo86d(String str, String str2);

    /* JADX INFO: renamed from: d */
    void mo87d(String str, String str2, Throwable th);

    /* JADX INFO: renamed from: e */
    void mo88e(String str, String str2);

    /* JADX INFO: renamed from: e */
    void mo89e(String str, String str2, Throwable th);

    int getMinimumLoggingLevel();

    /* JADX INFO: renamed from: i */
    void mo90i(String str, String str2);

    /* JADX INFO: renamed from: i */
    void mo91i(String str, String str2, Throwable th);

    boolean isLoggable(int i);

    void log(int i, String str, String str2);

    void setMinimumLoggingLevel(int i);

    /* JADX INFO: renamed from: v */
    void mo92v(String str, String str2);

    /* JADX INFO: renamed from: v */
    void mo93v(String str, String str2, Throwable th);

    /* JADX INFO: renamed from: w */
    void mo94w(String str, String str2);

    /* JADX INFO: renamed from: w */
    void mo95w(String str, String str2, Throwable th);

    void wtf(String str, String str2);

    void wtf(String str, String str2, Throwable th);
}
