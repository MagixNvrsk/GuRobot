package com.gurobot;

/**
 * JNI declaration intentionally matches the original GuRobot APK exactly.
 * Do not rename the package, class, method, or argument order.
 */
public final class AudioSound {
    public native void initSound(String ssid, String password, String outputPath);

    static {
        System.loadLibrary("sound");
    }
}
