package com.facebook.react.devsupport;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.app.NotificationCompat;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.Inspector;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class InspectorPackagerConnection {
    private static final String TAG = "InspectorPackagerConnection";
    private BundleStatusProvider mBundleStatusProvider;
    private final Connection mConnection;
    private final Map<String, Inspector.LocalConnection> mInspectorConnections = new HashMap();
    private final String mPackageName;

    public interface BundleStatusProvider {
        BundleStatus getBundleStatus();
    }

    public InspectorPackagerConnection(String url, String packageName, BundleStatusProvider bundleStatusProvider) {
        this.mConnection = new Connection(url);
        this.mPackageName = packageName;
        this.mBundleStatusProvider = bundleStatusProvider;
    }

    public void connect() {
        this.mConnection.connect();
    }

    public void closeQuietly() {
        this.mConnection.close();
    }

    public void sendEventToAllConnections(String event) {
        for (Map.Entry<String, Inspector.LocalConnection> inspectorConnectionEntry : this.mInspectorConnections.entrySet()) {
            Inspector.LocalConnection inspectorConnection = inspectorConnectionEntry.getValue();
            inspectorConnection.sendMessage(event);
        }
    }

    void handleProxyMessage(JSONObject message) throws JSONException, IOException {
        String event = message.getString(NotificationCompat.CATEGORY_EVENT);
        switch (event) {
            case "getPages":
                sendEvent("getPages", getPages());
                return;
            case "wrappedEvent":
                handleWrappedEvent(message.getJSONObject("payload"));
                return;
            case "connect":
                handleConnect(message.getJSONObject("payload"));
                return;
            case "disconnect":
                handleDisconnect(message.getJSONObject("payload"));
                return;
            default:
                throw new IllegalArgumentException("Unknown event: " + event);
        }
    }

    void closeAllConnections() {
        for (Map.Entry<String, Inspector.LocalConnection> entry : this.mInspectorConnections.entrySet()) {
            entry.getValue().disconnect();
        }
        this.mInspectorConnections.clear();
    }

    private void handleConnect(JSONObject payload) throws JSONException {
        final String pageId = payload.getString("pageId");
        Inspector.LocalConnection inspectorConnection = this.mInspectorConnections.remove(pageId);
        if (inspectorConnection != null) {
            throw new IllegalStateException("Already connected: " + pageId);
        }
        try {
            Inspector.LocalConnection inspectorConnection2 = Inspector.connect(Integer.parseInt(pageId), new Inspector.RemoteConnection() { // from class: com.facebook.react.devsupport.InspectorPackagerConnection.1
                @Override // com.facebook.react.bridge.Inspector.RemoteConnection
                public void onMessage(String message) {
                    try {
                        InspectorPackagerConnection.this.sendWrappedEvent(pageId, message);
                    } catch (JSONException e) {
                        FLog.m83w(InspectorPackagerConnection.TAG, "Couldn't send event to packager", e);
                    }
                }

                @Override // com.facebook.react.bridge.Inspector.RemoteConnection
                public void onDisconnect() {
                    try {
                        InspectorPackagerConnection.this.mInspectorConnections.remove(pageId);
                        InspectorPackagerConnection.this.sendEvent("disconnect", InspectorPackagerConnection.this.makePageIdPayload(pageId));
                    } catch (JSONException e) {
                        FLog.m83w(InspectorPackagerConnection.TAG, "Couldn't send event to packager", e);
                    }
                }
            });
            this.mInspectorConnections.put(pageId, inspectorConnection2);
        } catch (Exception e) {
            FLog.m83w(TAG, "Failed to open page: " + pageId, e);
            sendEvent("disconnect", makePageIdPayload(pageId));
        }
    }

    private void handleDisconnect(JSONObject payload) throws JSONException {
        String pageId = payload.getString("pageId");
        Inspector.LocalConnection inspectorConnection = this.mInspectorConnections.remove(pageId);
        if (inspectorConnection != null) {
            inspectorConnection.disconnect();
        }
    }

    private void handleWrappedEvent(JSONObject payload) throws JSONException {
        String pageId = payload.getString("pageId");
        String wrappedEvent = payload.getString("wrappedEvent");
        Inspector.LocalConnection inspectorConnection = this.mInspectorConnections.get(pageId);
        if (inspectorConnection == null) {
            throw new IllegalStateException("Not connected: " + pageId);
        }
        inspectorConnection.sendMessage(wrappedEvent);
    }

    private JSONArray getPages() throws JSONException {
        List<Inspector.Page> pages = Inspector.getPages();
        JSONArray array = new JSONArray();
        BundleStatus bundleStatus = this.mBundleStatusProvider.getBundleStatus();
        for (Inspector.Page page : pages) {
            JSONObject jsonPage = new JSONObject();
            jsonPage.put("id", String.valueOf(page.getId()));
            jsonPage.put("title", page.getTitle());
            jsonPage.put("app", this.mPackageName);
            jsonPage.put("vm", page.getVM());
            jsonPage.put("isLastBundleDownloadSuccess", bundleStatus.isLastDownloadSucess);
            jsonPage.put("bundleUpdateTimestamp", bundleStatus.updateTimestamp);
            array.put(jsonPage);
        }
        return array;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendWrappedEvent(String pageId, String message) throws JSONException {
        JSONObject payload = new JSONObject();
        payload.put("pageId", pageId);
        payload.put("wrappedEvent", message);
        sendEvent("wrappedEvent", payload);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(String name, Object payload) throws JSONException {
        JSONObject jsonMessage = new JSONObject();
        jsonMessage.put(NotificationCompat.CATEGORY_EVENT, name);
        jsonMessage.put("payload", payload);
        this.mConnection.send(jsonMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject makePageIdPayload(String pageId) throws JSONException {
        JSONObject payload = new JSONObject();
        payload.put("pageId", pageId);
        return payload;
    }

    private class Connection extends WebSocketListener {
        private static final int RECONNECT_DELAY_MS = 2000;
        private boolean mClosed;
        private final Handler mHandler = new Handler(Looper.getMainLooper());
        private OkHttpClient mHttpClient;
        private boolean mSuppressConnectionErrors;
        private final String mUrl;

        @Nullable
        private WebSocket mWebSocket;

        public Connection(String url) {
            this.mUrl = url;
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            this.mWebSocket = webSocket;
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable t, Response response) {
            if (this.mWebSocket != null) {
                abort("Websocket exception", t);
            }
            if (!this.mClosed) {
                reconnect();
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String text) {
            try {
                InspectorPackagerConnection.this.handleProxyMessage(new JSONObject(text));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        @Override // okhttp3.WebSocketListener
        public void onClosed(WebSocket webSocket, int code, String reason) {
            this.mWebSocket = null;
            InspectorPackagerConnection.this.closeAllConnections();
            if (!this.mClosed) {
                reconnect();
            }
        }

        public void connect() {
            if (this.mClosed) {
                throw new IllegalStateException("Can't connect closed client");
            }
            if (this.mHttpClient == null) {
                this.mHttpClient = new OkHttpClient.Builder().connectTimeout(10L, TimeUnit.SECONDS).writeTimeout(10L, TimeUnit.SECONDS).readTimeout(0L, TimeUnit.MINUTES).build();
            }
            Request request = new Request.Builder().url(this.mUrl).build();
            this.mHttpClient.newWebSocket(request, this);
        }

        private void reconnect() {
            if (this.mClosed) {
                throw new IllegalStateException("Can't reconnect closed client");
            }
            if (!this.mSuppressConnectionErrors) {
                FLog.m82w(InspectorPackagerConnection.TAG, "Couldn't connect to packager, will silently retry");
                this.mSuppressConnectionErrors = true;
            }
            this.mHandler.postDelayed(new Runnable() { // from class: com.facebook.react.devsupport.InspectorPackagerConnection.Connection.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!Connection.this.mClosed) {
                        Connection.this.connect();
                    }
                }
            }, 2000L);
        }

        public void close() {
            this.mClosed = true;
            if (this.mWebSocket != null) {
                try {
                    this.mWebSocket.close(1000, "End of session");
                } catch (Exception e) {
                }
                this.mWebSocket = null;
            }
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.react.devsupport.InspectorPackagerConnection$Connection$2] */
        public void send(final JSONObject object) {
            new AsyncTask<WebSocket, Void, Void>() { // from class: com.facebook.react.devsupport.InspectorPackagerConnection.Connection.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                public Void doInBackground(WebSocket... sockets) {
                    if (sockets != null && sockets.length != 0) {
                        try {
                            sockets[0].send(object.toString());
                        } catch (Exception e) {
                            FLog.m83w(InspectorPackagerConnection.TAG, "Couldn't send event to packager", e);
                        }
                    }
                    return null;
                }
            }.execute(this.mWebSocket);
        }

        private void abort(String message, Throwable cause) {
            FLog.m43e(InspectorPackagerConnection.TAG, "Error occurred, shutting down websocket connection: " + message, cause);
            InspectorPackagerConnection.this.closeAllConnections();
            closeWebSocketQuietly();
        }

        private void closeWebSocketQuietly() {
            if (this.mWebSocket != null) {
                try {
                    this.mWebSocket.close(1000, "End of session");
                } catch (Exception e) {
                }
                this.mWebSocket = null;
            }
        }
    }

    public static class BundleStatus {
        public Boolean isLastDownloadSucess;
        public long updateTimestamp;

        public BundleStatus(Boolean isLastDownloadSucess, long updateTimestamp) {
            this.updateTimestamp = -1L;
            this.isLastDownloadSucess = isLastDownloadSucess;
            this.updateTimestamp = updateTimestamp;
        }

        public BundleStatus() {
            this(false, -1L);
        }
    }
}
