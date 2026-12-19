package com.facebook.react.devsupport;

import android.support.v4.app.NotificationCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.os.EnvironmentCompat;
import android.util.Log;
import android.util.Pair;
import com.alibaba.fastjson.support.spring.FastJsonJsonView;
import com.facebook.cache.disk.DefaultDiskStorage;
import com.facebook.common.logging.FLog;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.bridge.NativeDeltaClient;
import com.facebook.react.common.DebugServerException;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.devsupport.interfaces.DevBundleDownloadListener;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okio.Buffer;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class BundleDownloader {
    private static final int FILES_CHANGED_COUNT_NOT_BUILT_BY_BUNDLER = -2;
    private static final String TAG = "BundleDownloader";
    private BundleDeltaClient mBundleDeltaClient;
    private final OkHttpClient mClient;

    @Nullable
    private Call mDownloadBundleFromURLCall;

    public static class BundleInfo {

        @Nullable
        private String mDeltaClientName;
        private int mFilesChangedCount;

        @Nullable
        private String mUrl;

        @Nullable
        public static BundleInfo fromJSONString(String jsonStr) {
            if (jsonStr == null) {
                return null;
            }
            BundleInfo info = new BundleInfo();
            try {
                JSONObject obj = new JSONObject(jsonStr);
                info.mDeltaClientName = obj.getString("deltaClient");
                info.mUrl = obj.getString("url");
                info.mFilesChangedCount = obj.getInt("filesChangedCount");
                return info;
            } catch (JSONException e) {
                Log.e(BundleDownloader.TAG, "Invalid bundle info: ", e);
                return null;
            }
        }

        @Nullable
        public String toJSONString() {
            JSONObject obj = new JSONObject();
            try {
                obj.put("deltaClient", this.mDeltaClientName);
                obj.put("url", this.mUrl);
                obj.put("filesChangedCount", this.mFilesChangedCount);
                return obj.toString();
            } catch (JSONException e) {
                Log.e(BundleDownloader.TAG, "Can't serialize bundle info: ", e);
                return null;
            }
        }

        @Nullable
        public String getDeltaClient() {
            return this.mDeltaClientName;
        }

        public String getUrl() {
            return this.mUrl != null ? this.mUrl : EnvironmentCompat.MEDIA_UNKNOWN;
        }

        public int getFilesChangedCount() {
            return this.mFilesChangedCount;
        }
    }

    public BundleDownloader(OkHttpClient client) {
        this.mClient = client;
    }

    public void downloadBundleFromURL(final DevBundleDownloadListener callback, final File outputFile, String bundleURL, @Nullable final BundleInfo bundleInfo, final BundleDeltaClient.ClientType clientType) {
        Request request = new Request.Builder().url(formatBundleUrl(bundleURL, clientType)).build();
        this.mDownloadBundleFromURLCall = (Call) Assertions.assertNotNull(this.mClient.newCall(request));
        this.mDownloadBundleFromURLCall.enqueue(new Callback() { // from class: com.facebook.react.devsupport.BundleDownloader.1
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e) {
                if (BundleDownloader.this.mDownloadBundleFromURLCall == null || BundleDownloader.this.mDownloadBundleFromURLCall.isCanceled()) {
                    BundleDownloader.this.mDownloadBundleFromURLCall = null;
                } else {
                    BundleDownloader.this.mDownloadBundleFromURLCall = null;
                    callback.onFailure(DebugServerException.makeGeneric("Could not connect to development server.", "URL: " + call.request().url().toString(), e));
                }
            }

            /* JADX WARN: Code duplicated, block: B:25:0x00b3 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
            /* JADX WARN: Code duplicated, block: B:34:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:45:? A[SYNTHETIC] */
            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws Throwable {
                Throwable th;
                Throwable th2;
                if (BundleDownloader.this.mDownloadBundleFromURLCall == null || BundleDownloader.this.mDownloadBundleFromURLCall.isCanceled()) {
                    BundleDownloader.this.mDownloadBundleFromURLCall = null;
                    return;
                }
                BundleDownloader.this.mDownloadBundleFromURLCall = null;
                String url = response.request().url().toString();
                String contentType = response.header("content-type");
                Pattern regex = Pattern.compile("multipart/mixed;.*boundary=\"([^\"]+)\"");
                Matcher match = regex.matcher(contentType);
                Throwable th3 = null;
                try {
                    if (match.find()) {
                        BundleDownloader.this.processMultipartResponse(url, response, match.group(1), outputFile, bundleInfo, clientType, callback);
                    } else {
                        BundleDownloader.this.processBundleResult(url, response.code(), response.headers(), Okio.buffer(response.body().source()), outputFile, bundleInfo, clientType, callback);
                    }
                    if (response != null) {
                        if (0 != 0) {
                            try {
                                response.close();
                                return;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                return;
                            }
                        }
                        response.close();
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        th = th5;
                        th2 = th6;
                        if (response != null) {
                            throw th2;
                        }
                        if (th != null) {
                            response.close();
                            throw th2;
                        }
                        response.close();
                        throw th2;
                    }
                }
            }
        });
    }

    private String formatBundleUrl(String bundleURL, BundleDeltaClient.ClientType clientType) {
        if (!BundleDeltaClient.isDeltaUrl(bundleURL) || this.mBundleDeltaClient == null || !this.mBundleDeltaClient.canHandle(clientType)) {
            return bundleURL;
        }
        return this.mBundleDeltaClient.extendUrlForDelta(bundleURL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processMultipartResponse(final String url, final Response response, String boundary, final File outputFile, @Nullable final BundleInfo bundleInfo, final BundleDeltaClient.ClientType clientType, final DevBundleDownloadListener callback) throws IOException {
        MultipartStreamReader bodyReader = new MultipartStreamReader(response.body().source(), boundary);
        boolean completed = bodyReader.readAllParts(new MultipartStreamReader.ChunkListener() { // from class: com.facebook.react.devsupport.BundleDownloader.2
            @Override // com.facebook.react.devsupport.MultipartStreamReader.ChunkListener
            public void onChunkComplete(Map<String, String> headers, Buffer body, boolean isLastChunk) throws IOException {
                if (isLastChunk) {
                    int status = response.code();
                    if (headers.containsKey("X-Http-Status")) {
                        status = Integer.parseInt(headers.get("X-Http-Status"));
                    }
                    BundleDownloader.this.processBundleResult(url, status, Headers.m176of(headers), body, outputFile, bundleInfo, clientType, callback);
                    return;
                }
                if (headers.containsKey("Content-Type") && headers.get("Content-Type").equals(FastJsonJsonView.DEFAULT_CONTENT_TYPE)) {
                    try {
                        JSONObject progress = new JSONObject(body.readUtf8());
                        String status2 = null;
                        if (progress.has(NotificationCompat.CATEGORY_STATUS)) {
                            status2 = progress.getString(NotificationCompat.CATEGORY_STATUS);
                        }
                        Integer done = null;
                        if (progress.has("done")) {
                            done = Integer.valueOf(progress.getInt("done"));
                        }
                        Integer total = null;
                        if (progress.has("total")) {
                            total = Integer.valueOf(progress.getInt("total"));
                        }
                        callback.onProgress(status2, done, total);
                    } catch (JSONException e) {
                        FLog.m42e(ReactConstants.TAG, "Error parsing progress JSON. " + e.toString());
                    }
                }
            }

            @Override // com.facebook.react.devsupport.MultipartStreamReader.ChunkListener
            public void onChunkProgress(Map<String, String> headers, long loaded, long total) throws IOException {
                if ("application/javascript".equals(headers.get("Content-Type"))) {
                    callback.onProgress("Downloading JavaScript bundle", Integer.valueOf((int) (loaded / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)), Integer.valueOf((int) (total / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)));
                }
            }
        });
        if (!completed) {
            callback.onFailure(new DebugServerException("Error while reading multipart response.\n\nResponse code: " + response.code() + "\n\nURL: " + url.toString() + "\n\n"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processBundleResult(String url, int statusCode, Headers headers, BufferedSource body, File outputFile, BundleInfo bundleInfo, BundleDeltaClient.ClientType clientType, DevBundleDownloadListener callback) throws IOException {
        boolean bundleWritten;
        if (statusCode != 200) {
            String bodyString = body.readUtf8();
            DebugServerException debugServerException = DebugServerException.parse(bodyString);
            if (debugServerException != null) {
                callback.onFailure(debugServerException);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("The development server returned response error code: ").append(statusCode).append("\n\n").append("URL: ").append(url).append("\n\n").append("Body:\n").append(bodyString);
            callback.onFailure(new DebugServerException(sb.toString()));
            return;
        }
        if (bundleInfo != null) {
            populateBundleInfo(url, headers, clientType, bundleInfo);
        }
        File tmpFile = new File(outputFile.getPath() + DefaultDiskStorage.FileType.TEMP);
        NativeDeltaClient nativeDeltaClient = null;
        if (BundleDeltaClient.isDeltaUrl(url)) {
            BundleDeltaClient deltaClient = getBundleDeltaClient(clientType);
            Assertions.assertNotNull(deltaClient);
            Pair<Boolean, NativeDeltaClient> result = deltaClient.processDelta(headers, body, tmpFile);
            bundleWritten = ((Boolean) result.first).booleanValue();
            nativeDeltaClient = (NativeDeltaClient) result.second;
        } else {
            this.mBundleDeltaClient = null;
            bundleWritten = storePlainJSInFile(body, tmpFile);
        }
        if (bundleWritten && !tmpFile.renameTo(outputFile)) {
            throw new IOException("Couldn't rename " + tmpFile + " to " + outputFile);
        }
        callback.onSuccess(nativeDeltaClient);
    }

    private BundleDeltaClient getBundleDeltaClient(BundleDeltaClient.ClientType clientType) {
        if (this.mBundleDeltaClient == null || !this.mBundleDeltaClient.canHandle(clientType)) {
            this.mBundleDeltaClient = BundleDeltaClient.create(clientType);
        }
        return this.mBundleDeltaClient;
    }

    private static boolean storePlainJSInFile(BufferedSource body, File outputFile) throws IOException {
        Sink output = null;
        try {
            output = Okio.sink(outputFile);
            body.readAll(output);
        } finally {
            if (output != null) {
                output.close();
            }
        }
    }

    private static void populateBundleInfo(String url, Headers headers, BundleDeltaClient.ClientType clientType, BundleInfo bundleInfo) {
        bundleInfo.mDeltaClientName = clientType == BundleDeltaClient.ClientType.NONE ? null : clientType.name();
        bundleInfo.mUrl = url;
        String filesChangedCountStr = headers.get("X-Metro-Files-Changed-Count");
        if (filesChangedCountStr != null) {
            try {
                bundleInfo.mFilesChangedCount = Integer.parseInt(filesChangedCountStr);
            } catch (NumberFormatException e) {
                bundleInfo.mFilesChangedCount = -2;
            }
        }
    }
}
