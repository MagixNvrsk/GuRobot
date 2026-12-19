package com.facebook.react.devsupport;

import android.util.Pair;
import android.view.View;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.module.annotations.ReactModule;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = JSDevSupport.MODULE_NAME)
public class JSDevSupport extends ReactContextBaseJavaModule {
    public static final int ERROR_CODE_EXCEPTION = 0;
    public static final int ERROR_CODE_VIEW_NOT_FOUND = 1;
    static final String MODULE_NAME = "JSDevSupport";

    @Nullable
    private volatile DevSupportCallback mCurrentCallback;

    public interface DevSupportCallback {
        void onFailure(int i, Exception exc);

        void onSuccess(String str);
    }

    public interface JSDevSupportModule extends JavaScriptModule {
        void getJSHierarchy(int i);
    }

    public JSDevSupport(ReactApplicationContext reactContext) {
        super(reactContext);
        this.mCurrentCallback = null;
    }

    public synchronized void computeDeepestJSHierarchy(View root, DevSupportCallback callback) {
        Pair<View, Integer> deepestPairView = ViewHierarchyUtil.getDeepestLeaf(root);
        View deepestView = (View) deepestPairView.first;
        Integer tagId = Integer.valueOf(deepestView.getId());
        getJSHierarchy(tagId.intValue(), callback);
    }

    public synchronized void getJSHierarchy(int reactTag, DevSupportCallback callback) {
        JSDevSupportModule jsDevSupportModule = (JSDevSupportModule) getReactApplicationContext().getJSModule(JSDevSupportModule.class);
        if (jsDevSupportModule == null) {
            callback.onFailure(0, new JSCHeapCapture.CaptureException("JSDevSupport module not registered."));
        } else {
            this.mCurrentCallback = callback;
            jsDevSupportModule.getJSHierarchy(reactTag);
        }
    }

    @ReactMethod
    public synchronized void onSuccess(String data) {
        if (this.mCurrentCallback != null) {
            this.mCurrentCallback.onSuccess(data);
        }
    }

    @ReactMethod
    public synchronized void onFailure(int errorCode, String error) {
        if (this.mCurrentCallback != null) {
            this.mCurrentCallback.onFailure(errorCode, new RuntimeException(error));
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap<String, Object> constants = new HashMap<>();
        constants.put("ERROR_CODE_EXCEPTION", 0);
        constants.put("ERROR_CODE_VIEW_NOT_FOUND", 1);
        return constants;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return MODULE_NAME;
    }
}
