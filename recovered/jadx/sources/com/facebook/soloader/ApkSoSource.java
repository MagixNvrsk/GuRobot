package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class ApkSoSource extends ExtractFromZipSoSource {
    private static final byte APK_SO_SOURCE_SIGNATURE_VERSION = 2;
    private static final byte LIBS_DIR_DOESNT_EXIST = 1;
    private static final byte LIBS_DIR_DONT_CARE = 0;
    private static final byte LIBS_DIR_SNAPSHOT = 2;
    public static final int PREFER_ANDROID_LIBS_DIRECTORY = 1;
    private static final String TAG = "ApkSoSource";
    private final Map<String, String> mExtractLogs;
    private final int mFlags;

    public ApkSoSource(Context context, String name, int flags) {
        super(context, name, new File(context.getApplicationInfo().sourceDir), "^lib/([^/]+)/([^/]+\\.so)$");
        this.mExtractLogs = new HashMap();
        this.mFlags = flags;
    }

    @Override // com.facebook.soloader.ExtractFromZipSoSource
    @Nullable
    protected String getExtractLogs(String soName) {
        return this.mExtractLogs.get(soName);
    }

    @Override // com.facebook.soloader.ExtractFromZipSoSource, com.facebook.soloader.UnpackingSoSource
    protected UnpackingSoSource.Unpacker makeUnpacker() throws IOException {
        return new ApkUnpacker(this);
    }

    protected class ApkUnpacker extends ExtractFromZipSoSource.ZipUnpacker {
        private final int mFlags;
        private File mLibDir;

        ApkUnpacker(ExtractFromZipSoSource soSource) throws IOException {
            super(soSource);
            this.mLibDir = new File(ApkSoSource.this.mContext.getApplicationInfo().nativeLibraryDir);
            this.mFlags = ApkSoSource.this.mFlags;
        }

        @Override // com.facebook.soloader.ExtractFromZipSoSource.ZipUnpacker
        protected boolean shouldExtract(ZipEntry ze, String soName) {
            String msg;
            boolean result;
            String zipPath = ze.getName();
            if ((this.mFlags & 1) == 0) {
                msg = "allowing consideration of " + zipPath + ": self-extraction preferred";
                result = true;
            } else {
                File sysLibFile = new File(this.mLibDir, soName);
                if (!sysLibFile.isFile()) {
                    msg = String.format("allowing considering of %s: %s not in system lib dir", zipPath, soName);
                    result = true;
                } else {
                    long sysLibLength = sysLibFile.length();
                    long apkLibLength = ze.getSize();
                    if (sysLibLength != apkLibLength) {
                        msg = String.format("allowing consideration of %s: sysdir file length is %s, but the file is %s bytes long in the APK", sysLibFile, Long.valueOf(sysLibLength), Long.valueOf(apkLibLength));
                        result = true;
                    } else {
                        msg = "not allowing consideration of " + zipPath + ": deferring to libdir";
                        result = false;
                    }
                }
            }
            ApkSoSource.this.mExtractLogs.put(soName, msg);
            Log.d(ApkSoSource.TAG, msg);
            return result;
        }
    }

    @Override // com.facebook.soloader.UnpackingSoSource
    protected byte[] getDepsBlock() throws IOException {
        byte[] bArrMarshall;
        File apkFile = this.mZipFileName.getCanonicalFile();
        Parcel parcel = Parcel.obtain();
        try {
            parcel.writeByte((byte) 2);
            parcel.writeString(apkFile.getPath());
            parcel.writeLong(apkFile.lastModified());
            parcel.writeInt(SysUtil.getAppVersionCode(this.mContext));
            if ((this.mFlags & 1) == 0) {
                parcel.writeByte(LIBS_DIR_DONT_CARE);
                bArrMarshall = parcel.marshall();
            } else {
                String nativeLibraryDir = this.mContext.getApplicationInfo().nativeLibraryDir;
                if (nativeLibraryDir == null) {
                    parcel.writeByte(LIBS_DIR_DOESNT_EXIST);
                    bArrMarshall = parcel.marshall();
                } else {
                    File canonicalFile = new File(nativeLibraryDir).getCanonicalFile();
                    if (canonicalFile.exists()) {
                        parcel.writeByte((byte) 2);
                        parcel.writeString(canonicalFile.getPath());
                        parcel.writeLong(canonicalFile.lastModified());
                        bArrMarshall = parcel.marshall();
                    } else {
                        parcel.writeByte(LIBS_DIR_DOESNT_EXIST);
                        bArrMarshall = parcel.marshall();
                    }
                }
            }
            return bArrMarshall;
        } finally {
            parcel.recycle();
        }
    }
}
