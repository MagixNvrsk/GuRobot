package com.rnfs;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.support.annotation.Nullable;
import android.util.Base64;
import android.util.SparseArray;
import com.facebook.common.util.UriUtil;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.RCTNativeAppEventEmitter;
import com.google.android.gms.gcm.Task;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.URL;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class RNFSManager extends ReactContextBaseJavaModule {
    private static final String RNFSCachesDirectoryPath = "RNFSCachesDirectoryPath";
    private static final String RNFSDocumentDirectory = "RNFSDocumentDirectory";
    private static final String RNFSDocumentDirectoryPath = "RNFSDocumentDirectoryPath";
    private static final String RNFSExternalCachesDirectoryPath = "RNFSExternalCachesDirectoryPath";
    private static final String RNFSExternalDirectoryPath = "RNFSExternalDirectoryPath";
    private static final String RNFSExternalStorageDirectoryPath = "RNFSExternalStorageDirectoryPath";
    private static final String RNFSFileTypeDirectory = "RNFSFileTypeDirectory";
    private static final String RNFSFileTypeRegular = "RNFSFileTypeRegular";
    private static final String RNFSPicturesDirectoryPath = "RNFSPicturesDirectoryPath";
    private static final String RNFSTemporaryDirectoryPath = "RNFSTemporaryDirectoryPath";
    private SparseArray<Downloader> downloaders;
    private ReactApplicationContext reactContext;
    private SparseArray<Uploader> uploaders;

    public RNFSManager(ReactApplicationContext reactContext) {
        super(reactContext);
        this.downloaders = new SparseArray<>();
        this.uploaders = new SparseArray<>();
        this.reactContext = reactContext;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNFSManager";
    }

    private Uri getFileUri(String filepath, boolean isDirectoryAllowed) throws IORejectionException {
        Uri uri = Uri.parse(filepath);
        if (uri.getScheme() == null) {
            File file = new File(filepath);
            if (!isDirectoryAllowed && file.isDirectory()) {
                throw new IORejectionException("EISDIR", "EISDIR: illegal operation on a directory, read '" + filepath + "'");
            }
            return Uri.parse("file://" + filepath);
        }
        return uri;
    }

    private String getOriginalFilepath(String filepath, boolean isDirectoryAllowed) throws IORejectionException {
        Uri uri = getFileUri(filepath, isDirectoryAllowed);
        if (!uri.getScheme().equals(UriUtil.LOCAL_CONTENT_SCHEME)) {
            return filepath;
        }
        try {
            Cursor cursor = this.reactContext.getContentResolver().query(uri, null, null, null, null);
            if (!cursor.moveToFirst()) {
                return filepath;
            }
            String originalFilepath = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
            return originalFilepath;
        } catch (IllegalArgumentException e) {
            return filepath;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InputStream getInputStream(String filepath) throws IORejectionException {
        Uri uri = getFileUri(filepath, false);
        try {
            InputStream stream = this.reactContext.getContentResolver().openInputStream(uri);
            if (stream == null) {
                throw new IORejectionException("ENOENT", "ENOENT: could not open an input stream for '" + filepath + "'");
            }
            return stream;
        } catch (FileNotFoundException e) {
            throw new IORejectionException("ENOENT", "ENOENT: no such file or directory, open '" + filepath + "'");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OutputStream getOutputStream(String filepath, boolean append) throws IORejectionException {
        Uri uri = getFileUri(filepath, false);
        try {
            OutputStream stream = this.reactContext.getContentResolver().openOutputStream(uri, append ? "wa" : "w");
            if (stream == null) {
                throw new IORejectionException("ENOENT", "ENOENT: could not open an output stream for '" + filepath + "'");
            }
            return stream;
        } catch (FileNotFoundException e) {
            throw new IORejectionException("ENOENT", "ENOENT: no such file or directory, open '" + filepath + "'");
        }
    }

    private static byte[] getInputStreamBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        while (true) {
            try {
                int len = inputStream.read(buffer);
                if (len == -1) {
                    break;
                }
                byteBuffer.write(buffer, 0, len);
            } catch (Throwable th) {
                try {
                    byteBuffer.close();
                } catch (IOException e) {
                }
                throw th;
            }
        }
        byte[] bytesResult = byteBuffer.toByteArray();
        try {
            byteBuffer.close();
        } catch (IOException e2) {
        }
        return bytesResult;
    }

    @ReactMethod
    public void writeFile(String filepath, String base64Content, ReadableMap options, Promise promise) {
        try {
            byte[] bytes = Base64.decode(base64Content, 0);
            OutputStream outputStream = getOutputStream(filepath, false);
            outputStream.write(bytes);
            outputStream.close();
            promise.resolve(null);
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, filepath, ex);
        }
    }

    @ReactMethod
    public void appendFile(String filepath, String base64Content, Promise promise) {
        try {
            byte[] bytes = Base64.decode(base64Content, 0);
            OutputStream outputStream = getOutputStream(filepath, true);
            outputStream.write(bytes);
            outputStream.close();
            promise.resolve(null);
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, filepath, ex);
        }
    }

    @ReactMethod
    public void write(String filepath, String base64Content, int position, Promise promise) {
        try {
            byte[] bytes = Base64.decode(base64Content, 0);
            if (position < 0) {
                OutputStream outputStream = getOutputStream(filepath, true);
                outputStream.write(bytes);
                outputStream.close();
            } else {
                RandomAccessFile file = new RandomAccessFile(filepath, "rw");
                file.seek(position);
                file.write(bytes);
                file.close();
            }
            promise.resolve(null);
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, filepath, ex);
        }
    }

    @ReactMethod
    public void exists(String filepath, Promise promise) {
        try {
            File file = new File(filepath);
            promise.resolve(Boolean.valueOf(file.exists()));
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, filepath, ex);
        }
    }

    @ReactMethod
    public void readFile(String filepath, Promise promise) {
        try {
            InputStream inputStream = getInputStream(filepath);
            byte[] inputData = getInputStreamBytes(inputStream);
            String base64Content = Base64.encodeToString(inputData, 2);
            promise.resolve(base64Content);
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, filepath, ex);
        }
    }

    @ReactMethod
    public void read(String filepath, int length, int position, Promise promise) {
        try {
            InputStream inputStream = getInputStream(filepath);
            byte[] buffer = new byte[length];
            inputStream.skip(position);
            int bytesRead = inputStream.read(buffer, 0, length);
            String base64Content = Base64.encodeToString(buffer, 0, bytesRead, 2);
            promise.resolve(base64Content);
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, filepath, ex);
        }
    }

    @ReactMethod
    public void readFileAssets(String filepath, Promise promise) {
        InputStream stream = null;
        try {
            try {
                AssetManager assetManager = getReactApplicationContext().getAssets();
                stream = assetManager.open(filepath, 0);
                if (stream == null) {
                    reject(promise, filepath, new Exception("Failed to open file"));
                    if (stream != null) {
                        try {
                            stream.close();
                        } catch (IOException e) {
                        }
                    }
                } else {
                    byte[] buffer = new byte[stream.available()];
                    stream.read(buffer);
                    String base64Content = Base64.encodeToString(buffer, 2);
                    promise.resolve(base64Content);
                    if (stream != null) {
                        try {
                            stream.close();
                        } catch (IOException e2) {
                        }
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                reject(promise, filepath, ex);
                if (stream != null) {
                    try {
                        stream.close();
                    } catch (IOException e3) {
                    }
                }
            }
        } catch (Throwable th) {
            if (stream != null) {
                try {
                    stream.close();
                } catch (IOException e4) {
                }
            }
            throw th;
        }
    }

    @ReactMethod
    public void hash(String filepath, String algorithm, Promise promise) {
        try {
            Map<String, String> algorithms = new HashMap<>();
            algorithms.put("md5", "MD5");
            algorithms.put("sha1", "SHA-1");
            algorithms.put("sha224", "SHA-224");
            algorithms.put("sha256", "SHA-256");
            algorithms.put("sha384", "SHA-384");
            algorithms.put("sha512", "SHA-512");
            if (!algorithms.containsKey(algorithm)) {
                throw new Exception("Invalid hash algorithm");
            }
            File file = new File(filepath);
            if (file.isDirectory()) {
                rejectFileIsDirectory(promise);
                return;
            }
            if (!file.exists()) {
                rejectFileNotFound(promise, filepath);
                return;
            }
            MessageDigest md = MessageDigest.getInstance(algorithms.get(algorithm));
            FileInputStream inputStream = new FileInputStream(filepath);
            byte[] buffer = new byte[Task.EXTRAS_LIMIT_BYTES];
            while (true) {
                int read = inputStream.read(buffer);
                if (read == -1) {
                    break;
                } else {
                    md.update(buffer, 0, read);
                }
            }
            StringBuilder hexString = new StringBuilder();
            for (byte digestByte : md.digest()) {
                hexString.append(String.format("%02x", Byte.valueOf(digestByte)));
            }
            promise.resolve(hexString.toString());
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, filepath, ex);
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.rnfs.RNFSManager$1] */
    @ReactMethod
    public void moveFile(final String filepath, String destPath, ReadableMap options, final Promise promise) {
        try {
            final File inFile = new File(filepath);
            if (!inFile.renameTo(new File(destPath))) {
                new CopyFileTask() { // from class: com.rnfs.RNFSManager.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super();
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    public void onPostExecute(Exception ex) {
                        if (ex == null) {
                            inFile.delete();
                            promise.resolve(true);
                        } else {
                            ex.printStackTrace();
                            RNFSManager.this.reject(promise, filepath, ex);
                        }
                    }
                }.execute(new String[]{filepath, destPath});
            } else {
                promise.resolve(true);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, filepath, ex);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.rnfs.RNFSManager$2] */
    @ReactMethod
    public void copyFile(final String filepath, String destPath, ReadableMap options, final Promise promise) {
        new CopyFileTask() { // from class: com.rnfs.RNFSManager.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(Exception ex) {
                if (ex == null) {
                    promise.resolve(null);
                } else {
                    ex.printStackTrace();
                    RNFSManager.this.reject(promise, filepath, ex);
                }
            }
        }.execute(new String[]{filepath, destPath});
    }

    private class CopyFileTask extends AsyncTask<String, Void, Exception> {
        private CopyFileTask() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Exception doInBackground(String... paths) {
            try {
                String filepath = paths[0];
                String destPath = paths[1];
                InputStream in = RNFSManager.this.getInputStream(filepath);
                OutputStream out = RNFSManager.this.getOutputStream(destPath, false);
                byte[] buffer = new byte[1024];
                while (true) {
                    int length = in.read(buffer);
                    if (length > 0) {
                        out.write(buffer, 0, length);
                        Thread.yield();
                    } else {
                        in.close();
                        out.close();
                        return null;
                    }
                }
            } catch (Exception e) {
                return e;
            }
        }
    }

    @ReactMethod
    public void readDir(String directory, Promise promise) {
        try {
            File file = new File(directory);
            if (!file.exists()) {
                throw new Exception("Folder does not exist");
            }
            File[] files = file.listFiles();
            WritableArray fileMaps = Arguments.createArray();
            for (File childFile : files) {
                WritableMap fileMap = Arguments.createMap();
                fileMap.putDouble("mtime", childFile.lastModified() / 1000.0d);
                fileMap.putString("name", childFile.getName());
                fileMap.putString("path", childFile.getAbsolutePath());
                fileMap.putInt("size", (int) childFile.length());
                fileMap.putInt("type", childFile.isDirectory() ? 1 : 0);
                fileMaps.pushMap(fileMap);
            }
            promise.resolve(fileMaps);
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, directory, ex);
        }
    }

    @ReactMethod
    public void readDirAssets(String directory, Promise promise) {
        try {
            AssetManager assetManager = getReactApplicationContext().getAssets();
            String[] list = assetManager.list(directory);
            WritableArray fileMaps = Arguments.createArray();
            for (String childFile : list) {
                WritableMap fileMap = Arguments.createMap();
                fileMap.putString("name", childFile);
                String path = directory.isEmpty() ? childFile : String.format("%s/%s", directory, childFile);
                fileMap.putString("path", path);
                int length = 0;
                boolean isDirectory = true;
                try {
                    AssetFileDescriptor assetFileDescriptor = assetManager.openFd(path);
                    if (assetFileDescriptor != null) {
                        length = (int) assetFileDescriptor.getLength();
                        assetFileDescriptor.close();
                        isDirectory = false;
                    }
                } catch (IOException ex) {
                    isDirectory = ex.getMessage().indexOf("compressed") == -1;
                }
                fileMap.putInt("size", length);
                fileMap.putInt("type", isDirectory ? 1 : 0);
                fileMaps.pushMap(fileMap);
            }
            promise.resolve(fileMaps);
        } catch (IOException e) {
            reject(promise, directory, e);
        }
    }

    @ReactMethod
    public void copyFileAssets(String assetPath, String destination, Promise promise) {
        AssetManager assetManager = getReactApplicationContext().getAssets();
        try {
            InputStream in = assetManager.open(assetPath);
            copyInputStream(in, assetPath, destination, promise);
        } catch (IOException e) {
            reject(promise, assetPath, new Exception(String.format("Asset '%s' could not be opened", assetPath)));
        }
    }

    @ReactMethod
    public void existsAssets(String filepath, Promise promise) {
        try {
            AssetManager assetManager = getReactApplicationContext().getAssets();
            try {
                String[] list = assetManager.list(filepath);
                if (list != null && list.length > 0) {
                    promise.resolve(true);
                    return;
                }
            } catch (Exception e) {
            }
            InputStream fileStream = null;
            try {
                try {
                    fileStream = assetManager.open(filepath);
                    promise.resolve(true);
                    if (fileStream != null) {
                        try {
                            fileStream.close();
                        } catch (Exception e2) {
                        }
                    }
                } catch (Exception e3) {
                    promise.resolve(false);
                    if (fileStream != null) {
                        try {
                            fileStream.close();
                        } catch (Exception e4) {
                        }
                    }
                }
            } catch (Throwable th) {
                if (fileStream != null) {
                    try {
                        fileStream.close();
                    } catch (Exception e5) {
                    }
                }
                throw th;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, filepath, ex);
        }
    }

    private void copyInputStream(InputStream in, String source, String destination, Promise promise) {
        OutputStream out = null;
        try {
            out = getOutputStream(destination, false);
            byte[] buffer = new byte[Task.EXTRAS_LIMIT_BYTES];
            while (true) {
                int read = in.read(buffer);
                if (read == -1) {
                    break;
                } else {
                    out.write(buffer, 0, read);
                }
            }
            promise.resolve(null);
        } catch (Exception ex) {
            reject(promise, source, new Exception(String.format("Failed to copy '%s' to %s (%s)", source, destination, ex.getLocalizedMessage())));
        } finally {
            if (in != null) {
                try {
                    in.close();
                } catch (IOException e) {
                }
            }
            if (out != null) {
                try {
                    out.close();
                } catch (IOException e2) {
                }
            }
        }
    }

    @ReactMethod
    public void setReadable(String filepath, Boolean readable, Boolean ownerOnly, Promise promise) {
        try {
            File file = new File(filepath);
            if (!file.exists()) {
                throw new Exception("File does not exist");
            }
            file.setReadable(readable.booleanValue(), ownerOnly.booleanValue());
            promise.resolve(true);
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, filepath, ex);
        }
    }

    @ReactMethod
    public void stat(String filepath, Promise promise) {
        try {
            String originalFilepath = getOriginalFilepath(filepath, true);
            File file = new File(originalFilepath);
            if (!file.exists()) {
                throw new Exception("File does not exist");
            }
            WritableMap statMap = Arguments.createMap();
            statMap.putInt("ctime", (int) (file.lastModified() / 1000));
            statMap.putInt("mtime", (int) (file.lastModified() / 1000));
            statMap.putInt("size", (int) file.length());
            statMap.putInt("type", file.isDirectory() ? 1 : 0);
            statMap.putString("originalFilepath", originalFilepath);
            promise.resolve(statMap);
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, filepath, ex);
        }
    }

    @ReactMethod
    public void unlink(String filepath, Promise promise) {
        try {
            File file = new File(filepath);
            if (!file.exists()) {
                throw new Exception("File does not exist");
            }
            DeleteRecursive(file);
            promise.resolve(null);
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, filepath, ex);
        }
    }

    private void DeleteRecursive(File fileOrDirectory) {
        if (fileOrDirectory.isDirectory()) {
            for (File child : fileOrDirectory.listFiles()) {
                DeleteRecursive(child);
            }
        }
        fileOrDirectory.delete();
    }

    @ReactMethod
    public void mkdir(String filepath, ReadableMap options, Promise promise) {
        try {
            File file = new File(filepath);
            file.mkdirs();
            boolean exists = file.exists();
            if (!exists) {
                throw new Exception("Directory could not be created");
            }
            promise.resolve(null);
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, filepath, ex);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(ReactContext reactContext, String eventName, @Nullable WritableMap params) {
        ((RCTNativeAppEventEmitter) reactContext.getJSModule(RCTNativeAppEventEmitter.class)).emit(eventName, params);
    }

    @ReactMethod
    public void downloadFile(final ReadableMap options, final Promise promise) {
        try {
            File file = new File(options.getString("toFile"));
            URL url = new URL(options.getString("fromUrl"));
            final int jobId = options.getInt("jobId");
            ReadableMap headers = options.getMap("headers");
            int progressDivider = options.getInt("progressDivider");
            int readTimeout = options.getInt("readTimeout");
            int connectionTimeout = options.getInt("connectionTimeout");
            DownloadParams params = new DownloadParams();
            params.src = url;
            params.dest = file;
            params.headers = headers;
            params.progressDivider = progressDivider;
            params.readTimeout = readTimeout;
            params.connectionTimeout = connectionTimeout;
            params.onTaskCompleted = new DownloadParams.OnTaskCompleted() { // from class: com.rnfs.RNFSManager.3
                @Override // com.rnfs.DownloadParams.OnTaskCompleted
                public void onTaskCompleted(DownloadResult res) {
                    if (res.exception != null) {
                        RNFSManager.this.reject(promise, options.getString("toFile"), res.exception);
                        return;
                    }
                    WritableMap infoMap = Arguments.createMap();
                    infoMap.putInt("jobId", jobId);
                    infoMap.putInt("statusCode", res.statusCode);
                    infoMap.putDouble("bytesWritten", res.bytesWritten);
                    promise.resolve(infoMap);
                }
            };
            params.onDownloadBegin = new DownloadParams.OnDownloadBegin() { // from class: com.rnfs.RNFSManager.4
                @Override // com.rnfs.DownloadParams.OnDownloadBegin
                public void onDownloadBegin(int statusCode, long contentLength, Map<String, String> headers2) {
                    WritableMap headersMap = Arguments.createMap();
                    for (Map.Entry<String, String> entry : headers2.entrySet()) {
                        headersMap.putString(entry.getKey(), entry.getValue());
                    }
                    WritableMap data = Arguments.createMap();
                    data.putInt("jobId", jobId);
                    data.putInt("statusCode", statusCode);
                    data.putDouble("contentLength", contentLength);
                    data.putMap("headers", headersMap);
                    RNFSManager.this.sendEvent(RNFSManager.this.getReactApplicationContext(), "DownloadBegin-" + jobId, data);
                }
            };
            params.onDownloadProgress = new DownloadParams.OnDownloadProgress() { // from class: com.rnfs.RNFSManager.5
                @Override // com.rnfs.DownloadParams.OnDownloadProgress
                public void onDownloadProgress(long contentLength, long bytesWritten) {
                    WritableMap data = Arguments.createMap();
                    data.putInt("jobId", jobId);
                    data.putDouble("contentLength", contentLength);
                    data.putDouble("bytesWritten", bytesWritten);
                    RNFSManager.this.sendEvent(RNFSManager.this.getReactApplicationContext(), "DownloadProgress-" + jobId, data);
                }
            };
            Downloader downloader = new Downloader();
            downloader.execute(params);
            this.downloaders.put(jobId, downloader);
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, options.getString("toFile"), ex);
        }
    }

    @ReactMethod
    public void stopDownload(int jobId) {
        Downloader downloader = this.downloaders.get(jobId);
        if (downloader != null) {
            downloader.stop();
        }
    }

    @ReactMethod
    public void uploadFiles(final ReadableMap options, final Promise promise) {
        try {
            ReadableArray files = options.getArray("files");
            URL url = new URL(options.getString("toUrl"));
            final int jobId = options.getInt("jobId");
            ReadableMap headers = options.getMap("headers");
            ReadableMap fields = options.getMap("fields");
            String method = options.getString("method");
            ArrayList<ReadableMap> fileList = new ArrayList<>();
            UploadParams params = new UploadParams();
            for (int i = 0; i < files.size(); i++) {
                fileList.add(files.getMap(i));
            }
            params.src = url;
            params.files = fileList;
            params.headers = headers;
            params.method = method;
            params.fields = fields;
            params.onUploadComplete = new UploadParams.onUploadComplete() { // from class: com.rnfs.RNFSManager.6
                @Override // com.rnfs.UploadParams.onUploadComplete
                public void onUploadComplete(UploadResult res) {
                    if (res.exception != null) {
                        RNFSManager.this.reject(promise, options.getString("toUrl"), res.exception);
                        return;
                    }
                    WritableMap infoMap = Arguments.createMap();
                    infoMap.putInt("jobId", jobId);
                    infoMap.putInt("statusCode", res.statusCode);
                    infoMap.putMap("headers", res.headers);
                    infoMap.putString("body", res.body);
                    promise.resolve(infoMap);
                }
            };
            params.onUploadBegin = new UploadParams.onUploadBegin() { // from class: com.rnfs.RNFSManager.7
                @Override // com.rnfs.UploadParams.onUploadBegin
                public void onUploadBegin() {
                    WritableMap data = Arguments.createMap();
                    data.putInt("jobId", jobId);
                    RNFSManager.this.sendEvent(RNFSManager.this.getReactApplicationContext(), "UploadBegin-" + jobId, data);
                }
            };
            params.onUploadProgress = new UploadParams.onUploadProgress() { // from class: com.rnfs.RNFSManager.8
                @Override // com.rnfs.UploadParams.onUploadProgress
                public void onUploadProgress(int totalBytesExpectedToSend, int totalBytesSent) {
                    WritableMap data = Arguments.createMap();
                    data.putInt("jobId", jobId);
                    data.putInt("totalBytesExpectedToSend", totalBytesExpectedToSend);
                    data.putInt("totalBytesSent", totalBytesSent);
                    RNFSManager.this.sendEvent(RNFSManager.this.getReactApplicationContext(), "UploadProgress-" + jobId, data);
                }
            };
            Uploader uploader = new Uploader();
            uploader.execute(params);
            this.uploaders.put(jobId, uploader);
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, options.getString("toUrl"), ex);
        }
    }

    @ReactMethod
    public void stopUpload(int jobId) {
        Uploader uploader = this.uploaders.get(jobId);
        if (uploader != null) {
            uploader.stop();
        }
    }

    @ReactMethod
    public void pathForBundle(String bundleNamed, Promise promise) {
    }

    @ReactMethod
    public void pathForGroup(String bundleNamed, Promise promise) {
    }

    @ReactMethod
    public void getFSInfo(Promise promise) {
        long totalSpace;
        long freeSpace;
        File path = Environment.getDataDirectory();
        StatFs stat = new StatFs(path.getPath());
        if (Build.VERSION.SDK_INT >= 18) {
            totalSpace = stat.getTotalBytes();
            freeSpace = stat.getFreeBytes();
        } else {
            long blockSize = stat.getBlockSize();
            totalSpace = blockSize * ((long) stat.getBlockCount());
            freeSpace = blockSize * ((long) stat.getAvailableBlocks());
        }
        WritableMap info = Arguments.createMap();
        info.putDouble("totalSpace", totalSpace);
        info.putDouble("freeSpace", freeSpace);
        promise.resolve(info);
    }

    @ReactMethod
    public void touch(String filepath, double mtime, double ctime, Promise promise) {
        try {
            File file = new File(filepath);
            promise.resolve(Boolean.valueOf(file.setLastModified((long) mtime)));
        } catch (Exception ex) {
            ex.printStackTrace();
            reject(promise, filepath, ex);
        }
    }

    @ReactMethod
    public void getAllExternalFilesDirs(Promise promise) {
        File[] allExternalFilesDirs = getReactApplicationContext().getExternalFilesDirs(null);
        WritableArray fs = Arguments.createArray();
        for (File f : allExternalFilesDirs) {
            fs.pushString(f.getAbsolutePath());
        }
        promise.resolve(fs);
    }

    @ReactMethod
    public void scanFile(String path, final Promise promise) {
        MediaScannerConnection.scanFile(getReactApplicationContext(), new String[]{path}, null, new MediaScannerConnection.MediaScannerConnectionClient() { // from class: com.rnfs.RNFSManager.9
            @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
            public void onMediaScannerConnected() {
            }

            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public void onScanCompleted(String path2, Uri uri) {
                promise.resolve(path2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reject(Promise promise, String filepath, Exception ex) {
        if (ex instanceof FileNotFoundException) {
            rejectFileNotFound(promise, filepath);
        } else if (ex instanceof IORejectionException) {
            IORejectionException ioRejectionException = (IORejectionException) ex;
            promise.reject(ioRejectionException.getCode(), ioRejectionException.getMessage());
        } else {
            promise.reject((String) null, ex.getMessage());
        }
    }

    private void rejectFileNotFound(Promise promise, String filepath) {
        promise.reject("ENOENT", "ENOENT: no such file or directory, open '" + filepath + "'");
    }

    private void rejectFileIsDirectory(Promise promise) {
        promise.reject("EISDIR", "EISDIR: illegal operation on a directory, read");
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        Map<String, Object> constants = new HashMap<>();
        constants.put(RNFSDocumentDirectory, 0);
        constants.put(RNFSDocumentDirectoryPath, getReactApplicationContext().getFilesDir().getAbsolutePath());
        constants.put(RNFSTemporaryDirectoryPath, getReactApplicationContext().getCacheDir().getAbsolutePath());
        constants.put(RNFSPicturesDirectoryPath, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath());
        constants.put(RNFSCachesDirectoryPath, getReactApplicationContext().getCacheDir().getAbsolutePath());
        constants.put(RNFSFileTypeRegular, 0);
        constants.put(RNFSFileTypeDirectory, 1);
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory != null) {
            constants.put(RNFSExternalStorageDirectoryPath, externalStorageDirectory.getAbsolutePath());
        } else {
            constants.put(RNFSExternalStorageDirectoryPath, null);
        }
        File externalDirectory = getReactApplicationContext().getExternalFilesDir(null);
        if (externalDirectory != null) {
            constants.put(RNFSExternalDirectoryPath, externalDirectory.getAbsolutePath());
        } else {
            constants.put(RNFSExternalDirectoryPath, null);
        }
        File externalCachesDirectory = getReactApplicationContext().getExternalCacheDir();
        if (externalCachesDirectory != null) {
            constants.put(RNFSExternalCachesDirectoryPath, externalCachesDirectory.getAbsolutePath());
        } else {
            constants.put(RNFSExternalCachesDirectoryPath, null);
        }
        return constants;
    }
}
