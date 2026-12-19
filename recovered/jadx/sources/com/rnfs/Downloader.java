package com.rnfs;

import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class Downloader extends AsyncTask<DownloadParams, long[], DownloadResult> {
    private AtomicBoolean mAbort = new AtomicBoolean(false);
    private DownloadParams mParam;
    DownloadResult res;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public DownloadResult doInBackground(DownloadParams... params) {
        this.mParam = params[0];
        this.res = new DownloadResult();
        new Thread(new Runnable() { // from class: com.rnfs.Downloader.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Downloader.this.download(Downloader.this.mParam, Downloader.this.res);
                    Downloader.this.mParam.onTaskCompleted.onTaskCompleted(Downloader.this.res);
                } catch (Exception ex) {
                    Downloader.this.res.exception = ex;
                    Downloader.this.mParam.onTaskCompleted.onTaskCompleted(Downloader.this.res);
                }
            }
        }).start();
        return this.res;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void download(DownloadParams param, DownloadResult res) throws Exception {
        InputStream input = null;
        OutputStream output = null;
        HttpURLConnection connection = null;
        try {
            connection = (HttpURLConnection) param.src.openConnection();
            ReadableMapKeySetIterator iterator = param.headers.keySetIterator();
            while (iterator.hasNextKey()) {
                String key = iterator.nextKey();
                String value = param.headers.getString(key);
                connection.setRequestProperty(key, value);
            }
            connection.setConnectTimeout(param.connectionTimeout);
            connection.setReadTimeout(param.readTimeout);
            connection.connect();
            int statusCode = connection.getResponseCode();
            long lengthOfFile = getContentLength(connection);
            boolean isRedirect = statusCode != 200 && (statusCode == 301 || statusCode == 302 || statusCode == 307 || statusCode == 308);
            if (isRedirect) {
                String redirectURL = connection.getHeaderField("Location");
                connection.disconnect();
                connection = (HttpURLConnection) new URL(redirectURL).openConnection();
                connection.setConnectTimeout(5000);
                connection.connect();
                statusCode = connection.getResponseCode();
                lengthOfFile = getContentLength(connection);
            }
            if (statusCode >= 200 && statusCode < 300) {
                Map<String, List<String>> headers = connection.getHeaderFields();
                Map<String, String> headersFlat = new HashMap<>();
                for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
                    String headerKey = entry.getKey();
                    String valueKey = entry.getValue().get(0);
                    if (headerKey != null && valueKey != null) {
                        headersFlat.put(headerKey, valueKey);
                    }
                }
                this.mParam.onDownloadBegin.onDownloadBegin(statusCode, lengthOfFile, headersFlat);
                InputStream input2 = new BufferedInputStream(connection.getInputStream(), 8192);
                try {
                    OutputStream output2 = new FileOutputStream(param.dest);
                    try {
                        byte[] data = new byte[8192];
                        long total = 0;
                        double lastProgressValue = 0.0d;
                        while (true) {
                            int count = input2.read(data);
                            if (count == -1) {
                                output2.flush();
                                res.bytesWritten = total;
                                output = output2;
                                input = input2;
                                break;
                            }
                            if (this.mAbort.get()) {
                                throw new Exception("Download has been aborted");
                            }
                            total += (long) count;
                            if (param.progressDivider <= 0.0f) {
                                publishProgress(new long[]{lengthOfFile, total});
                            } else {
                                double progress = Math.round((total * 100.0d) / lengthOfFile);
                                if (progress % ((double) param.progressDivider) == 0.0d && (progress != lastProgressValue || total == lengthOfFile)) {
                                    Log.d("Downloader", "EMIT: " + String.valueOf(progress) + ", TOTAL:" + String.valueOf(total));
                                    lastProgressValue = progress;
                                    publishProgress(new long[]{lengthOfFile, total});
                                }
                            }
                            output2.write(data, 0, count);
                        }
                    } catch (Throwable th) {
                        th = th;
                        output = output2;
                        input = input2;
                        if (output != null) {
                            output.close();
                        }
                        if (input != null) {
                            input.close();
                        }
                        if (connection != null) {
                            connection.disconnect();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    input = input2;
                }
            }
            res.statusCode = statusCode;
            if (output != null) {
                output.close();
            }
            if (input != null) {
                input.close();
            }
            if (connection != null) {
                connection.disconnect();
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private long getContentLength(HttpURLConnection connection) {
        return Build.VERSION.SDK_INT >= 24 ? connection.getContentLengthLong() : connection.getContentLength();
    }

    protected void stop() {
        this.mAbort.set(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onProgressUpdate(long[]... values) {
        super.onProgressUpdate((Object[]) values);
        this.mParam.onDownloadProgress.onDownloadProgress(values[0][0], values[0][1]);
    }

    protected void onPostExecute(Exception ex) {
    }
}
