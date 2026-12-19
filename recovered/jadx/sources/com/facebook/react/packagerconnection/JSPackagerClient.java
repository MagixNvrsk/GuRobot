package com.facebook.react.packagerconnection;

import android.net.Uri;
import com.facebook.common.logging.FLog;
import com.facebook.react.modules.systeminfo.AndroidInfoHelpers;
import java.util.Map;
import javax.annotation.Nullable;
import okio.ByteString;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class JSPackagerClient implements ReconnectingWebSocket.MessageCallback {
    private static final String PACKAGER_CONNECTION_URL_FORMAT = "ws://%s/message?device=%s&app=%s&context=%s";
    private static final int PROTOCOL_VERSION = 2;
    private static final String TAG = JSPackagerClient.class.getSimpleName();
    private Map<String, RequestHandler> mRequestHandlers;
    private ReconnectingWebSocket mWebSocket;

    private class ResponderImpl implements Responder {
        private Object mId;

        public ResponderImpl(Object id) {
            this.mId = id;
        }

        @Override // com.facebook.react.packagerconnection.Responder
        public void respond(Object result) {
            try {
                JSONObject message = new JSONObject();
                message.put("version", 2);
                message.put("id", this.mId);
                message.put("result", result);
                JSPackagerClient.this.mWebSocket.sendMessage(message.toString());
            } catch (Exception e) {
                FLog.m43e(JSPackagerClient.TAG, "Responding failed", e);
            }
        }

        @Override // com.facebook.react.packagerconnection.Responder
        public void error(Object error) {
            try {
                JSONObject message = new JSONObject();
                message.put("version", 2);
                message.put("id", this.mId);
                message.put("error", error);
                JSPackagerClient.this.mWebSocket.sendMessage(message.toString());
            } catch (Exception e) {
                FLog.m43e(JSPackagerClient.TAG, "Responding with error failed", e);
            }
        }
    }

    public JSPackagerClient(String clientId, PackagerConnectionSettings settings, Map<String, RequestHandler> requestHandlers) {
        this(clientId, settings, requestHandlers, null);
    }

    public JSPackagerClient(String clientId, PackagerConnectionSettings settings, Map<String, RequestHandler> requestHandlers, @Nullable ReconnectingWebSocket.ConnectionCallback connectionCallback) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("ws").encodedAuthority(settings.getDebugServerHost()).appendPath("message").appendQueryParameter("device", AndroidInfoHelpers.getFriendlyDeviceName()).appendQueryParameter("app", settings.getPackageName()).appendQueryParameter("clientid", clientId);
        String url = builder.build().toString();
        this.mWebSocket = new ReconnectingWebSocket(url, this, connectionCallback);
        this.mRequestHandlers = requestHandlers;
    }

    public void init() {
        this.mWebSocket.connect();
    }

    public void close() {
        this.mWebSocket.closeQuietly();
    }

    @Override // com.facebook.react.packagerconnection.ReconnectingWebSocket.MessageCallback
    public void onMessage(String text) {
        try {
            JSONObject message = new JSONObject(text);
            int version = message.optInt("version");
            String method = message.optString("method");
            Object id = message.opt("id");
            Object params = message.opt("params");
            if (version != 2) {
                FLog.m42e(TAG, "Message with incompatible or missing version of protocol received: " + version);
            } else if (method == null) {
                abortOnMessage(id, "No method provided");
            } else {
                RequestHandler handler = this.mRequestHandlers.get(method);
                if (handler == null) {
                    abortOnMessage(id, "No request handler for method: " + method);
                } else if (id == null) {
                    handler.onNotification(params);
                } else {
                    handler.onRequest(params, new ResponderImpl(id));
                }
            }
        } catch (Exception e) {
            FLog.m43e(TAG, "Handling the message failed", e);
        }
    }

    @Override // com.facebook.react.packagerconnection.ReconnectingWebSocket.MessageCallback
    public void onMessage(ByteString bytes) {
        FLog.m82w(TAG, "Websocket received message with payload of unexpected type binary");
    }

    private void abortOnMessage(Object id, String reason) {
        if (id != null) {
            new ResponderImpl(id).error(reason);
        }
        FLog.m42e(TAG, "Handling the message failed with reason: " + reason);
    }
}
