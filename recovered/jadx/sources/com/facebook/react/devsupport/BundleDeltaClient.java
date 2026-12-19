package com.facebook.react.devsupport;

import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Pair;
import com.facebook.react.bridge.NativeDeltaClient;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import javax.annotation.Nullable;
import okhttp3.Headers;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes.dex */
public abstract class BundleDeltaClient {
    private static final String METRO_DELTA_ID_HEADER = "X-Metro-Delta-ID";

    @Nullable
    private String mDeltaId;

    public enum ClientType {
        NONE,
        DEV_SUPPORT,
        NATIVE
    }

    public abstract boolean canHandle(ClientType clientType);

    protected abstract Pair<Boolean, NativeDeltaClient> processDelta(BufferedSource bufferedSource, File file) throws IOException;

    static boolean isDeltaUrl(String bundleUrl) {
        return bundleUrl.indexOf(".delta?") != -1;
    }

    @Nullable
    static BundleDeltaClient create(ClientType type) {
        switch (type) {
            case DEV_SUPPORT:
                return new BundleDeltaJavaClient();
            case NATIVE:
                return new BundleDeltaNativeClient();
            default:
                return null;
        }
    }

    public final String extendUrlForDelta(String bundleURL) {
        return this.mDeltaId != null ? bundleURL + "&deltaBundleId=" + this.mDeltaId : bundleURL;
    }

    public void reset() {
        this.mDeltaId = null;
    }

    public Pair<Boolean, NativeDeltaClient> processDelta(Headers headers, BufferedSource body, File outputFile) throws IOException {
        this.mDeltaId = headers.get(METRO_DELTA_ID_HEADER);
        return processDelta(body, outputFile);
    }

    private static class BundleDeltaJavaClient extends BundleDeltaClient {
        final LinkedHashMap<Number, byte[]> mDeltaModules;
        final LinkedHashMap<Number, byte[]> mPostModules;
        final LinkedHashMap<Number, byte[]> mPreModules;

        private BundleDeltaJavaClient() {
            this.mPreModules = new LinkedHashMap<>();
            this.mDeltaModules = new LinkedHashMap<>();
            this.mPostModules = new LinkedHashMap<>();
        }

        @Override // com.facebook.react.devsupport.BundleDeltaClient
        public boolean canHandle(ClientType type) {
            return type == ClientType.DEV_SUPPORT;
        }

        @Override // com.facebook.react.devsupport.BundleDeltaClient
        public void reset() {
            super.reset();
            this.mDeltaModules.clear();
            this.mPreModules.clear();
            this.mPostModules.clear();
        }

        @Override // com.facebook.react.devsupport.BundleDeltaClient
        public synchronized Pair<Boolean, NativeDeltaClient> processDelta(BufferedSource body, File outputFile) throws IOException {
            Pair<Boolean, NativeDeltaClient> pairCreate;
            JsonReader jsonReader = new JsonReader(new InputStreamReader(body.inputStream()));
            jsonReader.beginObject();
            int numChangedModules = 0;
            while (jsonReader.hasNext()) {
                String name = jsonReader.nextName();
                if (name.equals("pre")) {
                    numChangedModules += patchDelta(jsonReader, this.mPreModules);
                } else if (name.equals("post")) {
                    numChangedModules += patchDelta(jsonReader, this.mPostModules);
                } else if (name.equals("delta")) {
                    numChangedModules += patchDelta(jsonReader, this.mDeltaModules);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            jsonReader.close();
            if (numChangedModules == 0) {
                pairCreate = Pair.create(Boolean.FALSE, null);
            } else {
                FileOutputStream fileOutputStream = new FileOutputStream(outputFile);
                try {
                    for (byte[] code : this.mPreModules.values()) {
                        fileOutputStream.write(code);
                        fileOutputStream.write(10);
                    }
                    for (byte[] code2 : this.mDeltaModules.values()) {
                        fileOutputStream.write(code2);
                        fileOutputStream.write(10);
                    }
                    for (byte[] code3 : this.mPostModules.values()) {
                        fileOutputStream.write(code3);
                        fileOutputStream.write(10);
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    pairCreate = Pair.create(Boolean.TRUE, null);
                } catch (Throwable th) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    throw th;
                }
            }
            return pairCreate;
        }

        private static int patchDelta(JsonReader jsonReader, LinkedHashMap<Number, byte[]> map) throws IOException {
            jsonReader.beginArray();
            int numModules = 0;
            while (jsonReader.hasNext()) {
                jsonReader.beginArray();
                int moduleId = jsonReader.nextInt();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.skipValue();
                    map.remove(Integer.valueOf(moduleId));
                } else {
                    map.put(Integer.valueOf(moduleId), jsonReader.nextString().getBytes());
                }
                jsonReader.endArray();
                numModules++;
            }
            jsonReader.endArray();
            return numModules;
        }
    }

    private static class BundleDeltaNativeClient extends BundleDeltaClient {
        private final NativeDeltaClient nativeClient;

        private BundleDeltaNativeClient() {
            this.nativeClient = new NativeDeltaClient();
        }

        @Override // com.facebook.react.devsupport.BundleDeltaClient
        public boolean canHandle(ClientType type) {
            return type == ClientType.NATIVE;
        }

        @Override // com.facebook.react.devsupport.BundleDeltaClient
        protected Pair<Boolean, NativeDeltaClient> processDelta(BufferedSource body, File outputFile) throws IOException {
            this.nativeClient.processDelta(body);
            return Pair.create(Boolean.FALSE, this.nativeClient);
        }

        @Override // com.facebook.react.devsupport.BundleDeltaClient
        public void reset() {
            super.reset();
            this.nativeClient.reset();
        }
    }
}
