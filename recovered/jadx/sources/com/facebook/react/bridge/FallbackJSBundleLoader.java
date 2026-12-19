package com.facebook.react.bridge;

import com.facebook.common.logging.FLog;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Stack;

/* JADX INFO: loaded from: classes.dex */
public final class FallbackJSBundleLoader extends JSBundleLoader {
    static final String RECOVERABLE = "facebook::react::Recoverable";
    static final String TAG = "FallbackJSBundleLoader";
    private final ArrayList<Exception> mRecoveredErrors = new ArrayList<>();
    private Stack<JSBundleLoader> mLoaders = new Stack<>();

    public FallbackJSBundleLoader(List<JSBundleLoader> loaders) {
        ListIterator<JSBundleLoader> it = loaders.listIterator(loaders.size());
        while (it.hasPrevious()) {
            this.mLoaders.push(it.previous());
        }
    }

    @Override // com.facebook.react.bridge.JSBundleLoader
    public String loadScript(CatalystInstanceImpl instance) throws Exception {
        while (true) {
            try {
                return getDelegateLoader().loadScript(instance);
            } catch (Exception e) {
                if (e.getMessage() == null || !e.getMessage().startsWith(RECOVERABLE)) {
                    throw e;
                }
                this.mLoaders.pop();
                this.mRecoveredErrors.add(e);
                FLog.wtf(TAG, "Falling back from recoverable error", e);
            }
        }
    }

    private JSBundleLoader getDelegateLoader() {
        if (!this.mLoaders.empty()) {
            return this.mLoaders.peek();
        }
        RuntimeException fallbackException = new RuntimeException("No fallback options available");
        Throwable tail = fallbackException;
        for (Exception e : this.mRecoveredErrors) {
            tail.initCause(e);
            while (tail.getCause() != null) {
                tail = tail.getCause();
            }
        }
        throw fallbackException;
    }
}
