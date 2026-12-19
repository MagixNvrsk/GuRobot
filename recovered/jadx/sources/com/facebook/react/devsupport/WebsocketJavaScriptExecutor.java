package com.facebook.react.devsupport;

import android.os.Handler;
import android.os.Looper;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.bridge.JavaJSExecutor;
import java.util.HashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class WebsocketJavaScriptExecutor implements JavaJSExecutor {
    private static final int CONNECT_RETRY_COUNT = 3;
    private static final long CONNECT_TIMEOUT_MS = 5000;
    private final HashMap<String, String> mInjectedObjects = new HashMap<>();

    @Nullable
    private JSDebuggerWebSocketClient mWebSocketClient;

    public interface JSExecutorConnectCallback {
        void onFailure(Throwable th);

        void onSuccess();
    }

    public static class WebsocketExecutorTimeoutException extends Exception {
        public WebsocketExecutorTimeoutException(String message) {
            super(message);
        }
    }

    private static class JSExecutorCallbackFuture implements JSDebuggerWebSocketClient.JSDebuggerCallback {

        @Nullable
        private Throwable mCause;

        @Nullable
        private String mResponse;
        private final Semaphore mSemaphore;

        private JSExecutorCallbackFuture() {
            this.mSemaphore = new Semaphore(0);
        }

        @Override // com.facebook.react.devsupport.JSDebuggerWebSocketClient.JSDebuggerCallback
        public void onSuccess(@Nullable String response) {
            this.mResponse = response;
            this.mSemaphore.release();
        }

        @Override // com.facebook.react.devsupport.JSDebuggerWebSocketClient.JSDebuggerCallback
        public void onFailure(Throwable cause) {
            this.mCause = cause;
            this.mSemaphore.release();
        }

        @Nullable
        public String get() throws Throwable {
            this.mSemaphore.acquire();
            if (this.mCause != null) {
                throw this.mCause;
            }
            return this.mResponse;
        }
    }

    public void connect(final String webSocketServerUrl, final JSExecutorConnectCallback callback) {
        final AtomicInteger retryCount = new AtomicInteger(3);
        JSExecutorConnectCallback retryProxyCallback = new JSExecutorConnectCallback() { // from class: com.facebook.react.devsupport.WebsocketJavaScriptExecutor.1
            @Override // com.facebook.react.devsupport.WebsocketJavaScriptExecutor.JSExecutorConnectCallback
            public void onSuccess() {
                callback.onSuccess();
            }

            @Override // com.facebook.react.devsupport.WebsocketJavaScriptExecutor.JSExecutorConnectCallback
            public void onFailure(Throwable cause) {
                if (retryCount.decrementAndGet() > 0) {
                    WebsocketJavaScriptExecutor.this.connectInternal(webSocketServerUrl, this);
                } else {
                    callback.onFailure(cause);
                }
            }
        };
        connectInternal(webSocketServerUrl, retryProxyCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectInternal(String webSocketServerUrl, final JSExecutorConnectCallback callback) {
        final JSDebuggerWebSocketClient client = new JSDebuggerWebSocketClient();
        final Handler timeoutHandler = new Handler(Looper.getMainLooper());
        client.connect(webSocketServerUrl, new JSDebuggerWebSocketClient.JSDebuggerCallback() { // from class: com.facebook.react.devsupport.WebsocketJavaScriptExecutor.2
            private boolean didSendResult = false;

            @Override // com.facebook.react.devsupport.JSDebuggerWebSocketClient.JSDebuggerCallback
            public void onSuccess(@Nullable String response) {
                client.prepareJSRuntime(new JSDebuggerWebSocketClient.JSDebuggerCallback() { // from class: com.facebook.react.devsupport.WebsocketJavaScriptExecutor.2.1
                    @Override // com.facebook.react.devsupport.JSDebuggerWebSocketClient.JSDebuggerCallback
                    public void onSuccess(@Nullable String response2) {
                        timeoutHandler.removeCallbacksAndMessages(null);
                        WebsocketJavaScriptExecutor.this.mWebSocketClient = client;
                        if (!C05542.this.didSendResult) {
                            callback.onSuccess();
                            C05542.this.didSendResult = true;
                        }
                    }

                    @Override // com.facebook.react.devsupport.JSDebuggerWebSocketClient.JSDebuggerCallback
                    public void onFailure(Throwable cause) {
                        timeoutHandler.removeCallbacksAndMessages(null);
                        if (!C05542.this.didSendResult) {
                            callback.onFailure(cause);
                            C05542.this.didSendResult = true;
                        }
                    }
                });
            }

            @Override // com.facebook.react.devsupport.JSDebuggerWebSocketClient.JSDebuggerCallback
            public void onFailure(Throwable cause) {
                timeoutHandler.removeCallbacksAndMessages(null);
                if (!this.didSendResult) {
                    callback.onFailure(cause);
                    this.didSendResult = true;
                }
            }
        });
        timeoutHandler.postDelayed(new Runnable() { // from class: com.facebook.react.devsupport.WebsocketJavaScriptExecutor.3
            @Override // java.lang.Runnable
            public void run() {
                client.closeQuietly();
                callback.onFailure(new WebsocketExecutorTimeoutException("Timeout while connecting to remote debugger"));
            }
        }, CONNECT_TIMEOUT_MS);
    }

    @Override // com.facebook.react.bridge.JavaJSExecutor
    public void close() {
        if (this.mWebSocketClient != null) {
            this.mWebSocketClient.closeQuietly();
        }
    }

    @Override // com.facebook.react.bridge.JavaJSExecutor
    public void loadApplicationScript(String sourceURL) throws JavaJSExecutor.ProxyExecutorException {
        JSExecutorCallbackFuture callback = new JSExecutorCallbackFuture();
        ((JSDebuggerWebSocketClient) Assertions.assertNotNull(this.mWebSocketClient)).loadApplicationScript(sourceURL, this.mInjectedObjects, callback);
        try {
            callback.get();
        } catch (Throwable cause) {
            throw new JavaJSExecutor.ProxyExecutorException(cause);
        }
    }

    @Override // com.facebook.react.bridge.JavaJSExecutor
    @Nullable
    public String executeJSCall(String methodName, String jsonArgsArray) throws JavaJSExecutor.ProxyExecutorException {
        JSExecutorCallbackFuture callback = new JSExecutorCallbackFuture();
        ((JSDebuggerWebSocketClient) Assertions.assertNotNull(this.mWebSocketClient)).executeJSCall(methodName, jsonArgsArray, callback);
        try {
            return callback.get();
        } catch (Throwable cause) {
            throw new JavaJSExecutor.ProxyExecutorException(cause);
        }
    }

    @Override // com.facebook.react.bridge.JavaJSExecutor
    public void setGlobalVariable(String propertyName, String jsonEncodedValue) {
        this.mInjectedObjects.put(propertyName, jsonEncodedValue);
    }
}
