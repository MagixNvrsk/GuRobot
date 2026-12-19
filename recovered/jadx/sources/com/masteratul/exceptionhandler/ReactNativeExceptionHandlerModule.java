package com.masteratul.exceptionhandler;

import android.app.Activity;
import android.content.Intent;
import android.util.Log;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;

/* JADX INFO: loaded from: classes.dex */
public class ReactNativeExceptionHandlerModule extends ReactContextBaseJavaModule {
    private static Class errorIntentTargetClass = DefaultErrorScreen.class;
    private static NativeExceptionHandlerIfc nativeExceptionHandler;
    private Activity activity;
    private Callback callbackHolder;
    private Thread.UncaughtExceptionHandler originalHandler;
    private ReactApplicationContext reactContext;

    public ReactNativeExceptionHandlerModule(ReactApplicationContext reactContext) {
        super(reactContext);
        this.reactContext = reactContext;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "ReactNativeExceptionHandler";
    }

    @ReactMethod
    public void setHandlerforNativeException(final boolean executeOriginalUncaughtExceptionHandler, final boolean forceToQuit, Callback customHandler) {
        this.callbackHolder = customHandler;
        this.originalHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.masteratul.exceptionhandler.ReactNativeExceptionHandlerModule.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable throwable) {
                String stackTraceString = Log.getStackTraceString(throwable);
                ReactNativeExceptionHandlerModule.this.callbackHolder.invoke(stackTraceString);
                if (ReactNativeExceptionHandlerModule.nativeExceptionHandler != null) {
                    ReactNativeExceptionHandlerModule.nativeExceptionHandler.handleNativeException(thread, throwable, ReactNativeExceptionHandlerModule.this.originalHandler);
                    return;
                }
                ReactNativeExceptionHandlerModule.this.activity = ReactNativeExceptionHandlerModule.this.getCurrentActivity();
                Intent i = new Intent();
                i.setClass(ReactNativeExceptionHandlerModule.this.activity, ReactNativeExceptionHandlerModule.errorIntentTargetClass);
                i.putExtra("stack_trace_string", stackTraceString);
                i.setFlags(268435456);
                ReactNativeExceptionHandlerModule.this.activity.startActivity(i);
                ReactNativeExceptionHandlerModule.this.activity.finish();
                if (executeOriginalUncaughtExceptionHandler && ReactNativeExceptionHandlerModule.this.originalHandler != null) {
                    ReactNativeExceptionHandlerModule.this.originalHandler.uncaughtException(thread, throwable);
                }
                if (forceToQuit) {
                    System.exit(0);
                }
            }
        });
    }

    public static void replaceErrorScreenActivityClass(Class errorScreenActivityClass) {
        errorIntentTargetClass = errorScreenActivityClass;
    }

    public static void setNativeExceptionHandler(NativeExceptionHandlerIfc nativeExceptionHandler2) {
        nativeExceptionHandler = nativeExceptionHandler2;
    }
}
