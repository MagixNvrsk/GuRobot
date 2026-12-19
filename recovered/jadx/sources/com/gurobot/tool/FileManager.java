package com.gurobot.tool;

import android.os.Environment;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class FileManager {
    private static final String DOWNLOAD = "Download";

    public static String getApkDownExternalStoragePath() {
        File parentFile = new File(Environment.getExternalStorageDirectory(), DOWNLOAD);
        File file = new File(parentFile.getPath(), "sound.wav");
        if (file.exists()) {
            file.delete();
        }
        return file.getAbsolutePath();
    }
}
