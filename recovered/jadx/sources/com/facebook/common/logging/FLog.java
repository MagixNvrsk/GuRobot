package com.facebook.common.logging;

/* JADX INFO: loaded from: classes.dex */
public class FLog {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    private static LoggingDelegate sHandler = FLogDefaultLoggingDelegate.getInstance();

    public static void setLoggingDelegate(LoggingDelegate delegate) {
        if (delegate == null) {
            throw new IllegalArgumentException();
        }
        sHandler = delegate;
    }

    public static boolean isLoggable(int level) {
        return sHandler.isLoggable(level);
    }

    public static void setMinimumLoggingLevel(int level) {
        sHandler.setMinimumLoggingLevel(level);
    }

    public static int getMinimumLoggingLevel() {
        return sHandler.getMinimumLoggingLevel();
    }

    /* JADX INFO: renamed from: v */
    public static void m70v(String tag, String msg) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo92v(tag, msg);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m71v(String tag, String msg, Object arg1) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo92v(tag, formatString(msg, arg1));
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m72v(String tag, String msg, Object arg1, Object arg2) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo92v(tag, formatString(msg, arg1, arg2));
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m73v(String tag, String msg, Object arg1, Object arg2, Object arg3) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo92v(tag, formatString(msg, arg1, arg2, arg3));
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m74v(String tag, String msg, Object arg1, Object arg2, Object arg3, Object arg4) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo92v(tag, formatString(msg, arg1, arg2, arg3, arg4));
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m62v(Class<?> cls, String msg) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo92v(getTag(cls), msg);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m63v(Class<?> cls, String msg, Object arg1) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo92v(getTag(cls), formatString(msg, arg1));
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m64v(Class<?> cls, String msg, Object arg1, Object arg2) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo92v(getTag(cls), formatString(msg, arg1, arg2));
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m65v(Class<?> cls, String msg, Object arg1, Object arg2, Object arg3) {
        if (isLoggable(2)) {
            m62v(cls, formatString(msg, arg1, arg2, arg3));
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m66v(Class<?> cls, String msg, Object arg1, Object arg2, Object arg3, Object arg4) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo92v(getTag(cls), formatString(msg, arg1, arg2, arg3, arg4));
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m76v(String tag, String msg, Object... args) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo92v(tag, formatString(msg, args));
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m77v(String tag, Throwable tr, String msg, Object... args) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo93v(tag, formatString(msg, args), tr);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m68v(Class<?> cls, String msg, Object... args) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo92v(getTag(cls), formatString(msg, args));
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m69v(Class<?> cls, Throwable tr, String msg, Object... args) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo93v(getTag(cls), formatString(msg, args), tr);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m75v(String tag, String msg, Throwable tr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo93v(tag, msg, tr);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m67v(Class<?> cls, String msg, Throwable tr) {
        if (sHandler.isLoggable(2)) {
            sHandler.mo93v(getTag(cls), msg, tr);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m30d(String tag, String msg) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo86d(tag, msg);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m31d(String tag, String msg, Object arg1) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo86d(tag, formatString(msg, arg1));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m32d(String tag, String msg, Object arg1, Object arg2) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo86d(tag, formatString(msg, arg1, arg2));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m33d(String tag, String msg, Object arg1, Object arg2, Object arg3) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo86d(tag, formatString(msg, arg1, arg2, arg3));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m34d(String tag, String msg, Object arg1, Object arg2, Object arg3, Object arg4) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo86d(tag, formatString(msg, arg1, arg2, arg3, arg4));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m22d(Class<?> cls, String msg) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo86d(getTag(cls), msg);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m23d(Class<?> cls, String msg, Object arg1) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo86d(getTag(cls), formatString(msg, arg1));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m24d(Class<?> cls, String msg, Object arg1, Object arg2) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo86d(getTag(cls), formatString(msg, arg1, arg2));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m25d(Class<?> cls, String msg, Object arg1, Object arg2, Object arg3) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo86d(getTag(cls), formatString(msg, arg1, arg2, arg3));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m26d(Class<?> cls, String msg, Object arg1, Object arg2, Object arg3, Object arg4) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo86d(getTag(cls), formatString(msg, arg1, arg2, arg3, arg4));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m36d(String tag, String msg, Object... args) {
        if (sHandler.isLoggable(3)) {
            m30d(tag, formatString(msg, args));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m37d(String tag, Throwable tr, String msg, Object... args) {
        if (sHandler.isLoggable(3)) {
            m35d(tag, formatString(msg, args), tr);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m28d(Class<?> cls, String msg, Object... args) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo86d(getTag(cls), formatString(msg, args));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m29d(Class<?> cls, Throwable tr, String msg, Object... args) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo87d(getTag(cls), formatString(msg, args), tr);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m35d(String tag, String msg, Throwable tr) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo87d(tag, msg, tr);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m27d(Class<?> cls, String msg, Throwable tr) {
        if (sHandler.isLoggable(3)) {
            sHandler.mo87d(getTag(cls), msg, tr);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m54i(String tag, String msg) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo90i(tag, msg);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m55i(String tag, String msg, Object arg1) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo90i(tag, formatString(msg, arg1));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m56i(String tag, String msg, Object arg1, Object arg2) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo90i(tag, formatString(msg, arg1, arg2));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m57i(String tag, String msg, Object arg1, Object arg2, Object arg3) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo90i(tag, formatString(msg, arg1, arg2, arg3));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m58i(String tag, String msg, Object arg1, Object arg2, Object arg3, Object arg4) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo90i(tag, formatString(msg, arg1, arg2, arg3, arg4));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m46i(Class<?> cls, String msg) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo90i(getTag(cls), msg);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m47i(Class<?> cls, String msg, Object arg1) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo90i(getTag(cls), formatString(msg, arg1));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m48i(Class<?> cls, String msg, Object arg1, Object arg2) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo90i(getTag(cls), formatString(msg, arg1, arg2));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m49i(Class<?> cls, String msg, Object arg1, Object arg2, Object arg3) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo90i(getTag(cls), formatString(msg, arg1, arg2, arg3));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m50i(Class<?> cls, String msg, Object arg1, Object arg2, Object arg3, Object arg4) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo90i(getTag(cls), formatString(msg, arg1, arg2, arg3, arg4));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m60i(String tag, String msg, Object... args) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo90i(tag, formatString(msg, args));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m61i(String tag, Throwable tr, String msg, Object... args) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo91i(tag, formatString(msg, args), tr);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m52i(Class<?> cls, String msg, Object... args) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo90i(getTag(cls), formatString(msg, args));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m53i(Class<?> cls, Throwable tr, String msg, Object... args) {
        if (isLoggable(4)) {
            sHandler.mo91i(getTag(cls), formatString(msg, args), tr);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m59i(String tag, String msg, Throwable tr) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo91i(tag, msg, tr);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m51i(Class<?> cls, String msg, Throwable tr) {
        if (sHandler.isLoggable(4)) {
            sHandler.mo91i(getTag(cls), msg, tr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m82w(String tag, String msg) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo94w(tag, msg);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m78w(Class<?> cls, String msg) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo94w(getTag(cls), msg);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m84w(String tag, String msg, Object... args) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo94w(tag, formatString(msg, args));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m85w(String tag, Throwable tr, String msg, Object... args) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo95w(tag, formatString(msg, args), tr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m80w(Class<?> cls, String msg, Object... args) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo94w(getTag(cls), formatString(msg, args));
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m81w(Class<?> cls, Throwable tr, String msg, Object... args) {
        if (isLoggable(5)) {
            m79w(cls, formatString(msg, args), tr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m83w(String tag, String msg, Throwable tr) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo95w(tag, msg, tr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m79w(Class<?> cls, String msg, Throwable tr) {
        if (sHandler.isLoggable(5)) {
            sHandler.mo95w(getTag(cls), msg, tr);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m42e(String tag, String msg) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo88e(tag, msg);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m38e(Class<?> cls, String msg) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo88e(getTag(cls), msg);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m44e(String tag, String msg, Object... args) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo88e(tag, formatString(msg, args));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m45e(String tag, Throwable tr, String msg, Object... args) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo89e(tag, formatString(msg, args), tr);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m40e(Class<?> cls, String msg, Object... args) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo88e(getTag(cls), formatString(msg, args));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m41e(Class<?> cls, Throwable tr, String msg, Object... args) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo89e(getTag(cls), formatString(msg, args), tr);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m43e(String tag, String msg, Throwable tr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo89e(tag, msg, tr);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m39e(Class<?> cls, String msg, Throwable tr) {
        if (sHandler.isLoggable(6)) {
            sHandler.mo89e(getTag(cls), msg, tr);
        }
    }

    public static void wtf(String tag, String msg) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(tag, msg);
        }
    }

    public static void wtf(Class<?> cls, String msg) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), msg);
        }
    }

    public static void wtf(String tag, String msg, Object... args) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(tag, formatString(msg, args));
        }
    }

    public static void wtf(String tag, Throwable tr, String msg, Object... args) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(tag, formatString(msg, args), tr);
        }
    }

    public static void wtf(Class<?> cls, String msg, Object... args) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), formatString(msg, args));
        }
    }

    public static void wtf(Class<?> cls, Throwable tr, String msg, Object... args) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), formatString(msg, args), tr);
        }
    }

    public static void wtf(String tag, String msg, Throwable tr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(tag, msg, tr);
        }
    }

    public static void wtf(Class<?> cls, String msg, Throwable tr) {
        if (sHandler.isLoggable(6)) {
            sHandler.wtf(getTag(cls), msg, tr);
        }
    }

    private static String formatString(String str, Object... args) {
        return String.format(null, str, args);
    }

    private static String getTag(Class<?> clazz) {
        return clazz.getSimpleName();
    }
}
