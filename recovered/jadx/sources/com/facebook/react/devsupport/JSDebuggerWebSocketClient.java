package com.facebook.react.devsupport;

import android.util.JsonReader;
import android.util.JsonToken;
import android.util.JsonWriter;
import com.facebook.common.logging.FLog;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.common.JavascriptException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;

/* JADX INFO: loaded from: classes.dex */
public class JSDebuggerWebSocketClient extends WebSocketListener {
    private static final String TAG = "JSDebuggerWebSocketClient";

    @Nullable
    private JSDebuggerCallback mConnectCallback;

    @Nullable
    private OkHttpClient mHttpClient;

    @Nullable
    private WebSocket mWebSocket;
    private final AtomicInteger mRequestID = new AtomicInteger();
    private final ConcurrentHashMap<Integer, JSDebuggerCallback> mCallbacks = new ConcurrentHashMap<>();

    public interface JSDebuggerCallback {
        void onFailure(Throwable th);

        void onSuccess(@Nullable String str);
    }

    public void connect(String url, JSDebuggerCallback callback) {
        if (this.mHttpClient != null) {
            throw new IllegalStateException("JSDebuggerWebSocketClient is already initialized.");
        }
        this.mConnectCallback = callback;
        this.mHttpClient = new OkHttpClient.Builder().connectTimeout(10L, TimeUnit.SECONDS).writeTimeout(10L, TimeUnit.SECONDS).readTimeout(0L, TimeUnit.MINUTES).build();
        Request request = new Request.Builder().url(url).build();
        this.mHttpClient.newWebSocket(request, this);
    }

    public void prepareJSRuntime(JSDebuggerCallback callback) {
        int requestID = this.mRequestID.getAndIncrement();
        this.mCallbacks.put(Integer.valueOf(requestID), callback);
        try {
            StringWriter sw = new StringWriter();
            JsonWriter js = new JsonWriter(sw);
            js.beginObject().name("id").value(requestID).name("method").value("prepareJSRuntime").endObject().close();
            sendMessage(requestID, sw.toString());
        } catch (IOException e) {
            triggerRequestFailure(requestID, e);
        }
    }

    public void loadApplicationScript(String sourceURL, HashMap<String, String> injectedObjects, JSDebuggerCallback callback) {
        int requestID = this.mRequestID.getAndIncrement();
        this.mCallbacks.put(Integer.valueOf(requestID), callback);
        try {
            StringWriter sw = new StringWriter();
            JsonWriter js = new JsonWriter(sw).beginObject().name("id").value(requestID).name("method").value("executeApplicationScript").name("url").value(sourceURL).name("inject").beginObject();
            for (String key : injectedObjects.keySet()) {
                js.name(key).value(injectedObjects.get(key));
            }
            js.endObject().endObject().close();
            sendMessage(requestID, sw.toString());
        } catch (IOException e) {
            triggerRequestFailure(requestID, e);
        }
    }

    public void executeJSCall(String methodName, String jsonArgsArray, JSDebuggerCallback callback) {
        int requestID = this.mRequestID.getAndIncrement();
        this.mCallbacks.put(Integer.valueOf(requestID), callback);
        try {
            StringWriter sw = new StringWriter();
            JsonWriter js = new JsonWriter(sw);
            js.beginObject().name("id").value(requestID).name("method").value(methodName);
            sw.append((CharSequence) ",\"arguments\":").append((CharSequence) jsonArgsArray);
            js.endObject().close();
            sendMessage(requestID, sw.toString());
        } catch (IOException e) {
            triggerRequestFailure(requestID, e);
        }
    }

    public void closeQuietly() {
        if (this.mWebSocket != null) {
            try {
                this.mWebSocket.close(1000, "End of session");
            } catch (Exception e) {
            }
            this.mWebSocket = null;
        }
    }

    private void sendMessage(int requestID, String message) {
        if (this.mWebSocket == null) {
            triggerRequestFailure(requestID, new IllegalStateException("WebSocket connection no longer valid"));
            return;
        }
        try {
            this.mWebSocket.send(message);
        } catch (Exception e) {
            triggerRequestFailure(requestID, e);
        }
    }

    private void triggerRequestFailure(int requestID, Throwable cause) {
        JSDebuggerCallback callback = this.mCallbacks.get(Integer.valueOf(requestID));
        if (callback != null) {
            this.mCallbacks.remove(Integer.valueOf(requestID));
            callback.onFailure(cause);
        }
    }

    private void triggerRequestSuccess(int requestID, @Nullable String response) {
        JSDebuggerCallback callback = this.mCallbacks.get(Integer.valueOf(requestID));
        if (callback != null) {
            this.mCallbacks.remove(Integer.valueOf(requestID));
            callback.onSuccess(response);
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onMessage(WebSocket webSocket, String text) {
        Integer replyID = null;
        try {
            JsonReader reader = new JsonReader(new StringReader(text));
            String result = null;
            reader.beginObject();
            while (reader.hasNext()) {
                String field = reader.nextName();
                if (JsonToken.NULL == reader.peek()) {
                    reader.skipValue();
                } else if ("replyID".equals(field)) {
                    replyID = Integer.valueOf(reader.nextInt());
                } else if ("result".equals(field)) {
                    result = reader.nextString();
                } else if ("error".equals(field)) {
                    String error = reader.nextString();
                    abort(error, new JavascriptException(error));
                }
            }
            if (replyID != null) {
                triggerRequestSuccess(replyID.intValue(), result);
            }
        } catch (IOException e) {
            if (replyID != null) {
                triggerRequestFailure(replyID.intValue(), e);
            } else {
                abort("Parsing response message from websocket failed", e);
            }
        }
    }

    @Override // okhttp3.WebSocketListener
    public void onFailure(WebSocket webSocket, Throwable t, Response response) {
        abort("Websocket exception", t);
    }

    @Override // okhttp3.WebSocketListener
    public void onOpen(WebSocket webSocket, Response response) {
        this.mWebSocket = webSocket;
        ((JSDebuggerCallback) Assertions.assertNotNull(this.mConnectCallback)).onSuccess(null);
        this.mConnectCallback = null;
    }

    @Override // okhttp3.WebSocketListener
    public void onClosed(WebSocket webSocket, int code, String reason) {
        this.mWebSocket = null;
    }

    private void abort(String message, Throwable cause) {
        FLog.m43e(TAG, "Error occurred, shutting down websocket connection: " + message, cause);
        closeQuietly();
        if (this.mConnectCallback != null) {
            this.mConnectCallback.onFailure(cause);
            this.mConnectCallback = null;
        }
        for (JSDebuggerCallback callback : this.mCallbacks.values()) {
            callback.onFailure(cause);
        }
        this.mCallbacks.clear();
    }
}
