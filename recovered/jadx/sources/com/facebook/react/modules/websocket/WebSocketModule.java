package com.facebook.react.modules.websocket;

import com.facebook.common.logging.FLog;
import com.facebook.common.util.UriUtil;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.network.ForwardingCookieHandler;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
@ReactModule(hasConstants = false, name = "WebSocketModule")
public final class WebSocketModule extends ReactContextBaseJavaModule {
    private final Map<Integer, ContentHandler> mContentHandlers;
    private ForwardingCookieHandler mCookieHandler;
    private ReactContext mReactContext;
    private final Map<Integer, WebSocket> mWebSocketConnections;

    public interface ContentHandler {
        void onMessage(String str, WritableMap writableMap);

        void onMessage(ByteString byteString, WritableMap writableMap);
    }

    public WebSocketModule(ReactApplicationContext context) {
        super(context);
        this.mWebSocketConnections = new ConcurrentHashMap();
        this.mContentHandlers = new ConcurrentHashMap();
        this.mReactContext = context;
        this.mCookieHandler = new ForwardingCookieHandler(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(String eventName, WritableMap params) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.mReactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(eventName, params);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "WebSocketModule";
    }

    public void setContentHandler(int id, ContentHandler contentHandler) {
        if (contentHandler != null) {
            this.mContentHandlers.put(Integer.valueOf(id), contentHandler);
        } else {
            this.mContentHandlers.remove(Integer.valueOf(id));
        }
    }

    @ReactMethod
    public void connect(String url, @Nullable ReadableArray protocols, @Nullable ReadableMap options, final int id) {
        OkHttpClient client = new OkHttpClient.Builder().connectTimeout(10L, TimeUnit.SECONDS).writeTimeout(10L, TimeUnit.SECONDS).readTimeout(0L, TimeUnit.MINUTES).build();
        Request.Builder builder = new Request.Builder().tag(Integer.valueOf(id)).url(url);
        String cookie = getCookie(url);
        if (cookie != null) {
            builder.addHeader("Cookie", cookie);
        }
        if (options != null && options.hasKey("headers") && options.getType("headers").equals(ReadableType.Map)) {
            ReadableMap headers = options.getMap("headers");
            ReadableMapKeySetIterator iterator = headers.keySetIterator();
            if (!headers.hasKey(FirebaseAnalytics.Param.ORIGIN)) {
                builder.addHeader(FirebaseAnalytics.Param.ORIGIN, getDefaultOrigin(url));
            }
            while (iterator.hasNextKey()) {
                String key = iterator.nextKey();
                if (ReadableType.String.equals(headers.getType(key))) {
                    builder.addHeader(key, headers.getString(key));
                } else {
                    FLog.m82w(ReactConstants.TAG, "Ignoring: requested " + key + ", value not a string");
                }
            }
        } else {
            builder.addHeader(FirebaseAnalytics.Param.ORIGIN, getDefaultOrigin(url));
        }
        if (protocols != null && protocols.size() > 0) {
            StringBuilder protocolsValue = new StringBuilder("");
            for (int i = 0; i < protocols.size(); i++) {
                String v = protocols.getString(i).trim();
                if (!v.isEmpty() && !v.contains(",")) {
                    protocolsValue.append(v);
                    protocolsValue.append(",");
                }
            }
            if (protocolsValue.length() > 0) {
                protocolsValue.replace(protocolsValue.length() - 1, protocolsValue.length(), "");
                builder.addHeader("Sec-WebSocket-Protocol", protocolsValue.toString());
            }
        }
        client.newWebSocket(builder.build(), new WebSocketListener() { // from class: com.facebook.react.modules.websocket.WebSocketModule.1
            @Override // okhttp3.WebSocketListener
            public void onOpen(WebSocket webSocket, Response response) {
                WebSocketModule.this.mWebSocketConnections.put(Integer.valueOf(id), webSocket);
                WritableMap params = Arguments.createMap();
                params.putInt("id", id);
                WebSocketModule.this.sendEvent("websocketOpen", params);
            }

            @Override // okhttp3.WebSocketListener
            public void onClosed(WebSocket webSocket, int code, String reason) {
                WritableMap params = Arguments.createMap();
                params.putInt("id", id);
                params.putInt("code", code);
                params.putString("reason", reason);
                WebSocketModule.this.sendEvent("websocketClosed", params);
            }

            @Override // okhttp3.WebSocketListener
            public void onFailure(WebSocket webSocket, Throwable t, Response response) {
                WebSocketModule.this.notifyWebSocketFailed(id, t.getMessage());
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, String text) {
                WritableMap params = Arguments.createMap();
                params.putInt("id", id);
                params.putString("type", "text");
                ContentHandler contentHandler = (ContentHandler) WebSocketModule.this.mContentHandlers.get(Integer.valueOf(id));
                if (contentHandler != null) {
                    contentHandler.onMessage(text, params);
                } else {
                    params.putString(UriUtil.DATA_SCHEME, text);
                }
                WebSocketModule.this.sendEvent("websocketMessage", params);
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, ByteString bytes) {
                WritableMap params = Arguments.createMap();
                params.putInt("id", id);
                params.putString("type", "binary");
                ContentHandler contentHandler = (ContentHandler) WebSocketModule.this.mContentHandlers.get(Integer.valueOf(id));
                if (contentHandler != null) {
                    contentHandler.onMessage(bytes, params);
                } else {
                    String text = bytes.base64();
                    params.putString(UriUtil.DATA_SCHEME, text);
                }
                WebSocketModule.this.sendEvent("websocketMessage", params);
            }
        });
        client.dispatcher().executorService().shutdown();
    }

    @ReactMethod
    public void close(int code, String reason, int id) {
        WebSocket client = this.mWebSocketConnections.get(Integer.valueOf(id));
        if (client != null) {
            try {
                client.close(code, reason);
                this.mWebSocketConnections.remove(Integer.valueOf(id));
                this.mContentHandlers.remove(Integer.valueOf(id));
            } catch (Exception e) {
                FLog.m43e(ReactConstants.TAG, "Could not close WebSocket connection for id " + id, e);
            }
        }
    }

    @ReactMethod
    public void send(String message, int id) {
        WebSocket client = this.mWebSocketConnections.get(Integer.valueOf(id));
        if (client == null) {
            WritableMap params = Arguments.createMap();
            params.putInt("id", id);
            params.putString("message", "client is null");
            sendEvent("websocketFailed", params);
            WritableMap params2 = Arguments.createMap();
            params2.putInt("id", id);
            params2.putInt("code", 0);
            params2.putString("reason", "client is null");
            sendEvent("websocketClosed", params2);
            this.mWebSocketConnections.remove(Integer.valueOf(id));
            this.mContentHandlers.remove(Integer.valueOf(id));
            return;
        }
        try {
            client.send(message);
        } catch (Exception e) {
            notifyWebSocketFailed(id, e.getMessage());
        }
    }

    @ReactMethod
    public void sendBinary(String base64String, int id) {
        WebSocket client = this.mWebSocketConnections.get(Integer.valueOf(id));
        if (client == null) {
            WritableMap params = Arguments.createMap();
            params.putInt("id", id);
            params.putString("message", "client is null");
            sendEvent("websocketFailed", params);
            WritableMap params2 = Arguments.createMap();
            params2.putInt("id", id);
            params2.putInt("code", 0);
            params2.putString("reason", "client is null");
            sendEvent("websocketClosed", params2);
            this.mWebSocketConnections.remove(Integer.valueOf(id));
            this.mContentHandlers.remove(Integer.valueOf(id));
            return;
        }
        try {
            client.send(ByteString.decodeBase64(base64String));
        } catch (Exception e) {
            notifyWebSocketFailed(id, e.getMessage());
        }
    }

    public void sendBinary(ByteString byteString, int id) {
        WebSocket client = this.mWebSocketConnections.get(Integer.valueOf(id));
        if (client == null) {
            WritableMap params = Arguments.createMap();
            params.putInt("id", id);
            params.putString("message", "client is null");
            sendEvent("websocketFailed", params);
            WritableMap params2 = Arguments.createMap();
            params2.putInt("id", id);
            params2.putInt("code", 0);
            params2.putString("reason", "client is null");
            sendEvent("websocketClosed", params2);
            this.mWebSocketConnections.remove(Integer.valueOf(id));
            this.mContentHandlers.remove(Integer.valueOf(id));
            return;
        }
        try {
            client.send(byteString);
        } catch (Exception e) {
            notifyWebSocketFailed(id, e.getMessage());
        }
    }

    @ReactMethod
    public void ping(int id) {
        WebSocket client = this.mWebSocketConnections.get(Integer.valueOf(id));
        if (client == null) {
            WritableMap params = Arguments.createMap();
            params.putInt("id", id);
            params.putString("message", "client is null");
            sendEvent("websocketFailed", params);
            WritableMap params2 = Arguments.createMap();
            params2.putInt("id", id);
            params2.putInt("code", 0);
            params2.putString("reason", "client is null");
            sendEvent("websocketClosed", params2);
            this.mWebSocketConnections.remove(Integer.valueOf(id));
            this.mContentHandlers.remove(Integer.valueOf(id));
            return;
        }
        try {
            client.send(ByteString.EMPTY);
        } catch (Exception e) {
            notifyWebSocketFailed(id, e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyWebSocketFailed(int id, String message) {
        WritableMap params = Arguments.createMap();
        params.putInt("id", id);
        params.putString("message", message);
        sendEvent("websocketFailed", params);
    }

    private static String getDefaultOrigin(String uri) {
        try {
            String scheme = "";
            URI requestURI = new URI(uri);
            if (requestURI.getScheme().equals("wss")) {
                scheme = "" + UriUtil.HTTPS_SCHEME;
            } else if (requestURI.getScheme().equals("ws")) {
                scheme = "" + UriUtil.HTTP_SCHEME;
            } else if (requestURI.getScheme().equals(UriUtil.HTTP_SCHEME) || requestURI.getScheme().equals(UriUtil.HTTPS_SCHEME)) {
                scheme = "" + requestURI.getScheme();
            }
            if (requestURI.getPort() != -1) {
                String defaultOrigin = String.format("%s://%s:%s", scheme, requestURI.getHost(), Integer.valueOf(requestURI.getPort()));
                return defaultOrigin;
            }
            String defaultOrigin2 = String.format("%s://%s/", scheme, requestURI.getHost());
            return defaultOrigin2;
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Unable to set " + uri + " as default origin header");
        }
    }

    private String getCookie(String uri) {
        try {
            URI origin = new URI(getDefaultOrigin(uri));
            Map<String, List<String>> cookieMap = this.mCookieHandler.get(origin, new HashMap());
            List<String> cookieList = cookieMap.get("Cookie");
            if (cookieList == null || cookieList.isEmpty()) {
                return null;
            }
            return cookieList.get(0);
        } catch (IOException | URISyntaxException e) {
            throw new IllegalArgumentException("Unable to get cookie from " + uri);
        }
    }
}
