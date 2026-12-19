package com.rnfs;

import android.os.AsyncTask;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class Uploader extends AsyncTask<UploadParams, int[], UploadResult> {
    private AtomicBoolean mAbort = new AtomicBoolean(false);
    private UploadParams mParams;
    private UploadResult res;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public UploadResult doInBackground(UploadParams... uploadParams) {
        this.mParams = uploadParams[0];
        this.res = new UploadResult();
        new Thread(new Runnable() { // from class: com.rnfs.Uploader.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Uploader.this.upload(Uploader.this.mParams, Uploader.this.res);
                    Uploader.this.mParams.onUploadComplete.onUploadComplete(Uploader.this.res);
                } catch (Exception e) {
                    Uploader.this.res.exception = e;
                    Uploader.this.mParams.onUploadComplete.onUploadComplete(Uploader.this.res);
                }
            }
        }).start();
        return this.res;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:12:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:14:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:16:0x00bb  */
    public void upload(UploadParams params, UploadResult result) throws Exception {
        String name;
        String filename;
        String filetype;
        HttpURLConnection connection = null;
        DataOutputStream request = null;
        String tail = "\r\n--*****--\r\n";
        String metaData = "";
        int fileCount = 0;
        long totalFileLength = 0;
        BufferedInputStream responseStream = null;
        BufferedReader responseStreamReader = null;
        try {
            connection = (HttpURLConnection) params.src.openConnection();
            connection.setDoOutput(true);
            ReadableMapKeySetIterator headerIterator = params.headers.keySetIterator();
            connection.setRequestMethod(params.method);
            connection.setRequestProperty("Content-Type", "multipart/form-data;boundary=*****");
            while (headerIterator.hasNextKey()) {
                String key = headerIterator.nextKey();
                String value = params.headers.getString(key);
                connection.setRequestProperty(key, value);
            }
            ReadableMapKeySetIterator fieldsIterator = params.fields.keySetIterator();
            while (fieldsIterator.hasNextKey()) {
                String key2 = fieldsIterator.nextKey();
                String value2 = params.fields.getString(key2);
                metaData = metaData + "--*****\r\nContent-Disposition: form-data; name=\"" + key2 + "\"\r\n\r\n" + value2 + "\r\n";
            }
            String stringData = "" + metaData;
            String[] fileHeader = new String[params.files.toArray().length];
            for (ReadableMap map : params.files) {
                try {
                    name = map.getString("name");
                    filename = map.getString("filename");
                    filetype = map.getString("filetype");
                } catch (NoSuchKeyException e) {
                    name = map.getString("name");
                    filename = map.getString("filename");
                    filetype = getMimeType(map.getString("filepath"));
                }
                String fileHeaderType = "--*****\r\nContent-Disposition: form-data; name=\"" + name + "\"; filename=\"" + filename + "\"\r\nContent-Type: " + filetype + "\r\n";
                long fileLength = new File(map.getString("filepath")).length();
                totalFileLength += fileLength;
                if (params.files.toArray().length - 1 == fileCount) {
                    totalFileLength += (long) tail.length();
                }
                String fileLengthHeader = "Content-length: " + fileLength + "\r\n";
                fileHeader[fileCount] = fileHeaderType + fileLengthHeader + "\r\n";
                stringData = stringData + fileHeaderType + fileLengthHeader + "\r\n";
                fileCount++;
            }
            int fileCount2 = 0;
            this.mParams.onUploadBegin.onUploadBegin();
            long requestLength = ((long) stringData.length()) + totalFileLength + ((long) (params.files.toArray().length * "\r\n".length()));
            connection.setRequestProperty("Content-length", "" + ((int) requestLength));
            connection.setFixedLengthStreamingMode((int) requestLength);
            connection.connect();
            DataOutputStream request2 = new DataOutputStream(connection.getOutputStream());
            try {
                request2.writeBytes(metaData);
                int byteSentTotal = 0;
                Runtime run = Runtime.getRuntime();
                for (ReadableMap map2 : params.files) {
                    request2.writeBytes(fileHeader[fileCount2]);
                    File file = new File(map2.getString("filepath"));
                    int fileLength2 = (int) file.length();
                    BufferedInputStream bufInput = new BufferedInputStream(new FileInputStream(file));
                    int buffer_size = (int) Math.ceil(fileLength2 / 100.0f);
                    if (buffer_size > run.freeMemory() / 10.0f) {
                        buffer_size = (int) Math.ceil(run.freeMemory() / 10.0f);
                    }
                    byte[] buffer = new byte[buffer_size];
                    while (true) {
                        int bytes_read = bufInput.read(buffer);
                        if (bytes_read != -1) {
                            request2.write(buffer, 0, bytes_read);
                            byteSentTotal += bytes_read;
                            this.mParams.onUploadProgress.onUploadProgress(((int) totalFileLength) - tail.length(), byteSentTotal);
                        }
                    }
                    request2.writeBytes("\r\n");
                    fileCount2++;
                    bufInput.close();
                }
                request2.writeBytes(tail);
                request2.flush();
                request2.close();
                BufferedInputStream responseStream2 = new BufferedInputStream(connection.getInputStream());
                try {
                    BufferedReader responseStreamReader2 = new BufferedReader(new InputStreamReader(responseStream2));
                    try {
                        WritableMap responseHeaders = Arguments.createMap();
                        Map<String, List<String>> map3 = connection.getHeaderFields();
                        for (Map.Entry<String, List<String>> entry : map3.entrySet()) {
                            responseHeaders.putString(entry.getKey(), entry.getValue().get(0));
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        while (true) {
                            String line = responseStreamReader2.readLine();
                            if (line == null) {
                                break;
                            } else {
                                stringBuilder.append(line).append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                            }
                        }
                        String response = stringBuilder.toString();
                        int statusCode = connection.getResponseCode();
                        this.res.headers = responseHeaders;
                        this.res.body = response;
                        this.res.statusCode = statusCode;
                        if (connection != null) {
                            connection.disconnect();
                        }
                        if (request2 != null) {
                            request2.close();
                        }
                        if (responseStream2 != null) {
                            responseStream2.close();
                        }
                        if (responseStreamReader2 != null) {
                            responseStreamReader2.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        responseStreamReader = responseStreamReader2;
                        responseStream = responseStream2;
                        request = request2;
                        if (connection != null) {
                            connection.disconnect();
                        }
                        if (request != null) {
                            request.close();
                        }
                        if (responseStream != null) {
                            responseStream.close();
                        }
                        if (responseStreamReader != null) {
                            responseStreamReader.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    responseStream = responseStream2;
                    request = request2;
                }
            } catch (Throwable th3) {
                th = th3;
                request = request2;
            }
        } catch (Throwable th4) {
            th = th4;
            if (connection != null) {
                connection.disconnect();
            }
            if (request != null) {
                request.close();
            }
            if (responseStream != null) {
                responseStream.close();
            }
            if (responseStreamReader != null) {
                responseStreamReader.close();
            }
            throw th;
        }
    }

    protected String getMimeType(String path) {
        String type = null;
        String extension = MimeTypeMap.getFileExtensionFromUrl(path);
        if (extension != null) {
            type = MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension.toLowerCase());
        }
        if (type == null) {
            return "*/*";
        }
        return type;
    }

    protected void stop() {
        this.mAbort.set(true);
    }
}
