package com.facebook.soloader;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class SoLoader {
    static final boolean DEBUG = false;
    public static final int SOLOADER_ALLOW_ASYNC_INIT = 2;
    public static final int SOLOADER_ENABLE_EXOPACKAGE = 1;
    public static final int SOLOADER_LOOK_IN_ZIP = 4;
    static final boolean SYSTRACE_LIBRARY_LOADING;
    static final String TAG = "SoLoader";
    private static int sFlags;

    @Nullable
    static SoFileLoader sSoFileLoader;

    @Nullable
    private static SoSource[] sSoSources = null;
    private static final Set<String> sLoadedLibraries = new HashSet();
    private static final Map<String, Object> sLoadingLibraries = new HashMap();

    @Nullable
    private static SystemLoadLibraryWrapper sSystemLoadLibraryWrapper = null;
    private static String SO_STORE_NAME_MAIN = "lib-main";

    static {
        boolean shouldSystrace = false;
        try {
            shouldSystrace = Build.VERSION.SDK_INT >= 18;
        } catch (NoClassDefFoundError e) {
        } catch (UnsatisfiedLinkError e2) {
        }
        SYSTRACE_LIBRARY_LOADING = shouldSystrace;
    }

    public static void init(Context context, int flags) throws IOException {
        init(context, flags, null);
    }

    public static void init(Context context, int flags, @Nullable SoFileLoader soFileLoader) throws IOException {
        StrictMode.ThreadPolicy oldPolicy = StrictMode.allowThreadDiskWrites();
        try {
            initImpl(context, flags, soFileLoader);
        } finally {
            StrictMode.setThreadPolicy(oldPolicy);
        }
    }

    public static void init(Context context, boolean nativeExopackage) {
        try {
            init(context, nativeExopackage ? 1 : 0);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    private static synchronized void initImpl(Context context, int flags, @Nullable SoFileLoader soFileLoader) throws IOException {
        int apkSoSourceFlags;
        if (sSoSources == null) {
            Log.d(TAG, "init start");
            sFlags = flags;
            initSoLoader(soFileLoader);
            ArrayList<SoSource> soSources = new ArrayList<>();
            String LD_LIBRARY_PATH = System.getenv("LD_LIBRARY_PATH");
            if (LD_LIBRARY_PATH == null) {
                LD_LIBRARY_PATH = "/vendor/lib:/system/lib";
            }
            String[] systemLibraryDirectories = LD_LIBRARY_PATH.split(":");
            for (String str : systemLibraryDirectories) {
                File systemSoDirectory = new File(str);
                soSources.add(new DirectorySoSource(systemSoDirectory, 2));
            }
            if (context != null) {
                if ((flags & 1) != 0) {
                    soSources.add(0, new ExoSoSource(context, SO_STORE_NAME_MAIN));
                } else {
                    ApplicationInfo applicationInfo = context.getApplicationInfo();
                    boolean isSystemApplication = (applicationInfo.flags & 1) != 0 && (applicationInfo.flags & 128) == 0;
                    if (isSystemApplication) {
                        apkSoSourceFlags = 0;
                    } else {
                        apkSoSourceFlags = 1;
                        int ourSoSourceFlags = 0;
                        if (Build.VERSION.SDK_INT <= 17) {
                            ourSoSourceFlags = 0 | 1;
                        }
                        SoSource ourSoSource = new DirectorySoSource(new File(applicationInfo.nativeLibraryDir), ourSoSourceFlags);
                        soSources.add(0, ourSoSource);
                    }
                    soSources.add(0, new ApkSoSource(context, SO_STORE_NAME_MAIN, apkSoSourceFlags));
                }
            }
            SoSource[] finalSoSources = (SoSource[]) soSources.toArray(new SoSource[soSources.size()]);
            int prepareFlags = makePrepareFlags();
            int i = finalSoSources.length;
            int i2 = i;
            while (true) {
                int i3 = i2 - 1;
                if (i2 <= 0) {
                    break;
                }
                Log.d(TAG, "Preparing SO source: " + finalSoSources[i3]);
                finalSoSources[i3].prepare(prepareFlags);
                i2 = i3;
            }
            sSoSources = finalSoSources;
            Log.d(TAG, "init finish: " + sSoSources.length + " SO sources prepared");
        }
    }

    private static int makePrepareFlags() {
        if ((sFlags & 2) == 0) {
            return 0;
        }
        int prepareFlags = 0 | 1;
        return prepareFlags;
    }

    private static synchronized void initSoLoader(@Nullable SoFileLoader soFileLoader) {
        try {
            if (soFileLoader != null) {
                sSoFileLoader = soFileLoader;
            } else {
                final Runtime runtime = Runtime.getRuntime();
                final Method nativeLoadRuntimeMethod = getNativeLoadRuntimeMethod();
                final boolean hasNativeLoadMethod = nativeLoadRuntimeMethod != null;
                final String localLdLibraryPath = hasNativeLoadMethod ? Api14Utils.getClassLoaderLdLoadLibrary() : null;
                final String localLdLibraryPathNoZips = makeNonZipPath(localLdLibraryPath);
                sSoFileLoader = new SoFileLoader() { // from class: com.facebook.soloader.SoLoader.1
                    @Override // com.facebook.soloader.SoFileLoader
                    public void load(String pathToSoFile, int loadFlags) {
                        if (hasNativeLoadMethod) {
                            boolean inZip = (loadFlags & 4) == 4;
                            String path = inZip ? localLdLibraryPath : localLdLibraryPathNoZips;
                            try {
                                synchronized (runtime) {
                                    try {
                                        String error = (String) nativeLoadRuntimeMethod.invoke(runtime, pathToSoFile, SoLoader.class.getClassLoader(), path);
                                        if (error != null) {
                                            Log.e(SoLoader.TAG, "Error when loading lib: " + error);
                                            throw new UnsatisfiedLinkError(error);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                return;
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                                String errMsg = "Error: Cannot load " + pathToSoFile;
                                Log.e(SoLoader.TAG, errMsg);
                                throw new RuntimeException(errMsg, e);
                            }
                        }
                        System.load(pathToSoFile);
                    }
                };
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    private static Method getNativeLoadRuntimeMethod() {
        if (Build.VERSION.SDK_INT < 23) {
            return null;
        }
        try {
            Method method = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class);
            method.setAccessible(true);
            return method;
        } catch (NoSuchMethodException | SecurityException e) {
            Log.w(TAG, "Cannot get nativeLoad method", e);
            return null;
        }
    }

    public static void setInTestMode() {
        setSoSources(new SoSource[]{new NoopSoSource()});
    }

    public static void deinitForTest() {
        setSoSources(null);
    }

    public static synchronized void setSoSources(SoSource[] sources) {
        sSoSources = sources;
    }

    public static void setSoFileLoader(SoFileLoader loader) {
        sSoFileLoader = loader;
    }

    public static synchronized void resetStatus() {
        sLoadedLibraries.clear();
        sLoadingLibraries.clear();
        sSoFileLoader = null;
        sSoSources = null;
    }

    public static void setSystemLoadLibraryWrapper(SystemLoadLibraryWrapper wrapper) {
        sSystemLoadLibraryWrapper = wrapper;
    }

    public static final class WrongAbiError extends UnsatisfiedLinkError {
        WrongAbiError(Throwable cause) {
            super("APK was built for a different platform");
            initCause(cause);
        }
    }

    public static void loadLibrary(String shortName) {
        loadLibrary(shortName, 0);
    }

    public static void loadLibrary(String shortName, int loadFlags) throws UnsatisfiedLinkError {
        synchronized (SoLoader.class) {
            if (sSoSources == null) {
                if ("http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                    assertInitialized();
                } else {
                    if (sSystemLoadLibraryWrapper != null) {
                        sSystemLoadLibraryWrapper.loadLibrary(shortName);
                    } else {
                        System.loadLibrary(shortName);
                    }
                    return;
                }
            }
            String mergedLibName = MergedSoMapping.mapLibName(shortName);
            String soName = mergedLibName != null ? mergedLibName : shortName;
            loadLibraryBySoName(System.mapLibraryName(soName), shortName, mergedLibName, loadFlags, null);
        }
    }

    static void loadLibraryBySoName(String soName, int loadFlags, StrictMode.ThreadPolicy oldPolicy) {
        loadLibraryBySoName(soName, null, null, loadFlags, oldPolicy);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x0086 A[Catch: all -> 0x0033, TRY_ENTER, TryCatch #3 {, blocks: (B:17:0x0025, B:22:0x0031, B:34:0x0048, B:36:0x0065, B:65:0x00f7, B:53:0x00d9, B:54:0x00de, B:56:0x00e0, B:58:0x00e6, B:60:0x00ee, B:61:0x00f3, B:62:0x00f4, B:51:0x00d7, B:40:0x0086, B:42:0x008a, B:44:0x00cb, B:46:0x00cf, B:67:0x00f9, B:69:0x00fd, B:70:0x0100, B:47:0x00d2, B:37:0x0066, B:38:0x0083, B:18:0x0026, B:21:0x0030, B:32:0x0045, B:43:0x00a6), top: B:72:0x0025, inners: #4, #5, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x008a A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #3 {, blocks: (B:17:0x0025, B:22:0x0031, B:34:0x0048, B:36:0x0065, B:65:0x00f7, B:53:0x00d9, B:54:0x00de, B:56:0x00e0, B:58:0x00e6, B:60:0x00ee, B:61:0x00f3, B:62:0x00f4, B:51:0x00d7, B:40:0x0086, B:42:0x008a, B:44:0x00cb, B:46:0x00cf, B:67:0x00f9, B:69:0x00fd, B:70:0x0100, B:47:0x00d2, B:37:0x0066, B:38:0x0083, B:18:0x0026, B:21:0x0030, B:32:0x0045, B:43:0x00a6), top: B:72:0x0025, inners: #4, #5, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf A[Catch: all -> 0x0033, TryCatch #3 {, blocks: (B:17:0x0025, B:22:0x0031, B:34:0x0048, B:36:0x0065, B:65:0x00f7, B:53:0x00d9, B:54:0x00de, B:56:0x00e0, B:58:0x00e6, B:60:0x00ee, B:61:0x00f3, B:62:0x00f4, B:51:0x00d7, B:40:0x0086, B:42:0x008a, B:44:0x00cb, B:46:0x00cf, B:67:0x00f9, B:69:0x00fd, B:70:0x0100, B:47:0x00d2, B:37:0x0066, B:38:0x0083, B:18:0x0026, B:21:0x0030, B:32:0x0045, B:43:0x00a6), top: B:72:0x0025, inners: #4, #5, #6, #7 }] */
    private static void loadLibraryBySoName(String soName, String shortName, String mergedLibName, int loadFlags, StrictMode.ThreadPolicy oldPolicy) {
        Object loadingLibLock;
        boolean loaded = false;
        synchronized (SoLoader.class) {
            if (sLoadedLibraries.contains(soName)) {
                if (mergedLibName != null) {
                    loaded = true;
                } else {
                    return;
                }
            }
            if (sLoadingLibraries.containsKey(soName)) {
                loadingLibLock = sLoadingLibraries.get(soName);
            } else {
                loadingLibLock = new Object();
                sLoadingLibraries.put(soName, loadingLibLock);
            }
            synchronized (loadingLibLock) {
                if (!loaded) {
                    synchronized (SoLoader.class) {
                        if (sLoadedLibraries.contains(soName)) {
                            if (mergedLibName != null) {
                                loaded = true;
                            } else {
                                return;
                            }
                        }
                        if (!loaded) {
                            try {
                                Log.d(TAG, "About to load: " + soName);
                                doLoadLibraryBySoName(soName, loadFlags, oldPolicy);
                                synchronized (SoLoader.class) {
                                    Log.d(TAG, "Loaded: " + soName);
                                    sLoadedLibraries.add(soName);
                                }
                                if (mergedLibName != null) {
                                    if (SYSTRACE_LIBRARY_LOADING) {
                                        Api18TraceUtils.beginTraceSection("MergedSoMapping.invokeJniOnload[" + shortName + "]");
                                    }
                                    try {
                                        Log.d(TAG, "About to merge: " + shortName + " / " + soName);
                                        MergedSoMapping.invokeJniOnload(shortName);
                                        if (SYSTRACE_LIBRARY_LOADING) {
                                            Api18TraceUtils.endSection();
                                        }
                                    } catch (Throwable th) {
                                        if (SYSTRACE_LIBRARY_LOADING) {
                                            Api18TraceUtils.endSection();
                                        }
                                        throw th;
                                    }
                                }
                                return;
                            } catch (IOException ex) {
                                throw new RuntimeException(ex);
                            } catch (UnsatisfiedLinkError ex2) {
                                String message = ex2.getMessage();
                                if (message != null && message.contains("unexpected e_machine:")) {
                                    throw new WrongAbiError(ex2);
                                }
                                throw ex2;
                            }
                        }
                        if (mergedLibName != null) {
                            if (SYSTRACE_LIBRARY_LOADING) {
                                Api18TraceUtils.beginTraceSection("MergedSoMapping.invokeJniOnload[" + shortName + "]");
                            }
                            Log.d(TAG, "About to merge: " + shortName + " / " + soName);
                            MergedSoMapping.invokeJniOnload(shortName);
                            if (SYSTRACE_LIBRARY_LOADING) {
                                Api18TraceUtils.endSection();
                            }
                        }
                        return;
                    }
                }
                if (mergedLibName != null) {
                    if (SYSTRACE_LIBRARY_LOADING) {
                        Api18TraceUtils.beginTraceSection("MergedSoMapping.invokeJniOnload[" + shortName + "]");
                    }
                    Log.d(TAG, "About to merge: " + shortName + " / " + soName);
                    MergedSoMapping.invokeJniOnload(shortName);
                    if (SYSTRACE_LIBRARY_LOADING) {
                        Api18TraceUtils.endSection();
                    }
                }
                return;
                throw th;
            }
        }
    }

    public static File unpackLibraryAndDependencies(String shortName) throws UnsatisfiedLinkError {
        assertInitialized();
        try {
            return unpackLibraryBySoName(System.mapLibraryName(shortName));
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    private static void doLoadLibraryBySoName(String soName, int loadFlags, StrictMode.ThreadPolicy oldPolicy) throws IOException {
        SoSource[] localSoSources;
        int result = 0;
        synchronized (SoLoader.class) {
            if (sSoSources == null) {
                Log.e(TAG, "Could not load: " + soName + " because no SO source exists");
                throw new UnsatisfiedLinkError("couldn't find DSO to load: " + soName);
            }
            localSoSources = new SoSource[sSoSources.length];
            System.arraycopy(sSoSources, 0, localSoSources, 0, sSoSources.length);
        }
        boolean restoreOldPolicy = false;
        if (oldPolicy == null) {
            oldPolicy = StrictMode.allowThreadDiskReads();
            restoreOldPolicy = true;
        }
        if (SYSTRACE_LIBRARY_LOADING) {
            Api18TraceUtils.beginTraceSection("SoLoader.loadLibrary[" + soName + "]");
        }
        int i = 0;
        while (result == 0) {
            try {
                if (i >= localSoSources.length) {
                    break;
                }
                result = localSoSources[i].loadLibrary(soName, loadFlags, oldPolicy);
                if (result == 0) {
                    Log.d(TAG, "Result " + result + " for " + soName + " in source " + localSoSources[i]);
                }
                if (localSoSources[i] instanceof ExtractFromZipSoSource) {
                    ExtractFromZipSoSource soSource = (ExtractFromZipSoSource) localSoSources[i];
                    Log.d(TAG, "Extraction logs: " + soSource.getExtractLogs(soName));
                }
                i++;
            } catch (Throwable th) {
                if (SYSTRACE_LIBRARY_LOADING) {
                    Api18TraceUtils.endSection();
                }
                if (restoreOldPolicy) {
                    StrictMode.setThreadPolicy(oldPolicy);
                }
                if (result != 0) {
                    throw th;
                }
                Log.e(TAG, "Could not load: " + soName);
                throw new UnsatisfiedLinkError("couldn't find DSO to load: " + soName);
            }
        }
        if (SYSTRACE_LIBRARY_LOADING) {
            Api18TraceUtils.endSection();
        }
        if (restoreOldPolicy) {
            StrictMode.setThreadPolicy(oldPolicy);
        }
        if (result == 0) {
            Log.e(TAG, "Could not load: " + soName);
            throw new UnsatisfiedLinkError("couldn't find DSO to load: " + soName);
        }
    }

    @Nullable
    public static String makeNonZipPath(String localLdLibraryPath) {
        if (localLdLibraryPath == null) {
            return null;
        }
        String[] paths = localLdLibraryPath.split(":");
        ArrayList<String> pathsWithoutZip = new ArrayList<>(paths.length);
        for (String path : paths) {
            if (!path.contains("!")) {
                pathsWithoutZip.add(path);
            }
        }
        return TextUtils.join(":", pathsWithoutZip);
    }

    public static Set<String> getLoadedLibrariesNames() {
        return sLoadedLibraries;
    }

    static File unpackLibraryBySoName(String soName) throws IOException {
        for (int i = 0; i < sSoSources.length; i++) {
            File unpacked = sSoSources[i].unpackLibrary(soName);
            if (unpacked != null) {
                return unpacked;
            }
        }
        throw new FileNotFoundException(soName);
    }

    private static void assertInitialized() {
        if (sSoSources == null) {
            throw new RuntimeException("SoLoader.init() not yet called");
        }
    }

    public static synchronized void prependSoSource(SoSource extraSoSource) throws IOException {
        Log.d(TAG, "Prepending to SO sources: " + extraSoSource);
        assertInitialized();
        extraSoSource.prepare(makePrepareFlags());
        SoSource[] newSoSources = new SoSource[sSoSources.length + 1];
        newSoSources[0] = extraSoSource;
        System.arraycopy(sSoSources, 0, newSoSources, 1, sSoSources.length);
        sSoSources = newSoSources;
        Log.d(TAG, "Prepended to SO sources: " + extraSoSource);
    }

    public static synchronized String makeLdLibraryPath() {
        String joinedPaths;
        assertInitialized();
        Log.d(TAG, "makeLdLibraryPath");
        ArrayList<String> pathElements = new ArrayList<>();
        SoSource[] soSources = sSoSources;
        for (SoSource soSource : soSources) {
            soSource.addToLdLibraryPath(pathElements);
        }
        joinedPaths = TextUtils.join(":", pathElements);
        Log.d(TAG, "makeLdLibraryPath final path: " + joinedPaths);
        return joinedPaths;
    }

    public static boolean areSoSourcesAbisSupported() {
        SoSource[] soSources = sSoSources;
        if (soSources == null) {
            return false;
        }
        String[] supportedAbis = SysUtil.getSupportedAbis();
        for (SoSource soSource : soSources) {
            String[] soSourceAbis = soSource.getSoSourceAbis();
            for (String str : soSourceAbis) {
                boolean soSourceSupported = false;
                for (int k = 0; k < supportedAbis.length && !soSourceSupported; k++) {
                    soSourceSupported = str.equals(supportedAbis[k]);
                }
                if (!soSourceSupported) {
                    return false;
                }
            }
        }
        return true;
    }

    @DoNotOptimize
    @TargetApi(14)
    private static class Api14Utils {
        private Api14Utils() {
        }

        public static String getClassLoaderLdLoadLibrary() {
            ClassLoader classLoader = SoLoader.class.getClassLoader();
            if (!(classLoader instanceof BaseDexClassLoader)) {
                throw new IllegalStateException("ClassLoader " + classLoader.getClass().getName() + " should be of type BaseDexClassLoader");
            }
            try {
                BaseDexClassLoader baseDexClassLoader = (BaseDexClassLoader) classLoader;
                Method getLdLibraryPathMethod = BaseDexClassLoader.class.getMethod("getLdLibraryPath", new Class[0]);
                return (String) getLdLibraryPathMethod.invoke(baseDexClassLoader, new Object[0]);
            } catch (Exception e) {
                throw new RuntimeException("Cannot call getLdLibraryPath", e);
            }
        }
    }
}
