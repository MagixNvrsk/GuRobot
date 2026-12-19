package com.facebook.common.internal;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class Files {
    private Files() {
    }

    static byte[] readFile(InputStream in, long expectedSize) throws IOException {
        if (expectedSize > 2147483647L) {
            throw new OutOfMemoryError("file is too large to fit in a byte array: " + expectedSize + " bytes");
        }
        if (expectedSize == 0) {
            return ByteStreams.toByteArray(in);
        }
        return ByteStreams.toByteArray(in, (int) expectedSize);
    }

    public static byte[] toByteArray(File file) throws Throwable {
        FileInputStream in = null;
        try {
            FileInputStream in2 = new FileInputStream(file);
            try {
                byte[] file2 = readFile(in2, in2.getChannel().size());
                if (in2 != null) {
                    in2.close();
                }
                return file2;
            } catch (Throwable th) {
                th = th;
                in = in2;
                if (in != null) {
                    in.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
