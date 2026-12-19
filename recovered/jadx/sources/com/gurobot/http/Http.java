package com.gurobot.http;

import android.util.Log;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public class Http {
    public static final int READ_TIME = 5;
    public static final int TIMEOUT = 5;
    private static final String TLS = "TLS";
    private static final String TAG = Http.class.getSimpleName();
    private static final MediaType JSON_TYPE = MediaType.parse("application/json; charset=utf-8");

    public interface HttpCallback {
        void onFailed(int i, String str);

        void onSuccess(String str);
    }

    public void startRequest(String url, String json, final HttpCallback callback) {
        SSLContext sslContext = null;
        try {
            sslContext = SSLContext.getInstance(TLS);
            sslContext.init(null, new TrustManager[]{new X509TrustManagerImpl()}, new SecureRandom());
        } catch (Exception pE) {
            pE.printStackTrace();
        }
        OkHttpClient.Builder lBuild = new OkHttpClient.Builder().connectTimeout(5L, TimeUnit.SECONDS).readTimeout(5L, TimeUnit.SECONDS).sslSocketFactory(sslContext.getSocketFactory());
        Request request = new Request.Builder().url(url).post(RequestBody.create(JSON_TYPE, json)).build();
        OkHttpClient okHttpClient = lBuild.build();
        okHttpClient.newCall(request).enqueue(new Callback() { // from class: com.gurobot.http.Http.1
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e) {
                Log.d(Http.TAG, "onFailure: " + e.getMessage());
                callback.onFailed(-1, e.getMessage());
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                String jsonData = response.body().string();
                Log.d(Http.TAG, "onResponse: " + jsonData);
                if (response.isSuccessful()) {
                    callback.onSuccess(jsonData);
                } else {
                    callback.onFailed(-1, "请求失败");
                }
            }
        });
    }
}
