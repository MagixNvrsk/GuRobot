package com.rnim.p003rn.audio;

import android.content.Context;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.Environment;
import android.support.v4.app.NotificationCompat;
import android.support.v4.content.ContextCompat;
import android.util.Base64;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
class AudioRecorderManager extends ReactContextBaseJavaModule {
    private static final String CachesDirectoryPath = "CachesDirectoryPath";
    private static final String DocumentDirectoryPath = "DocumentDirectoryPath";
    private static final String DownloadsDirectoryPath = "DownloadsDirectoryPath";
    private static final String LibraryDirectoryPath = "LibraryDirectoryPath";
    private static final String MainBundlePath = "MainBundlePath";
    private static final String MusicDirectoryPath = "MusicDirectoryPath";
    private static final String PicturesDirectoryPath = "PicturesDirectoryPath";
    private static final String TAG = "ReactNativeAudio";
    private Context context;
    private String currentOutputFile;
    private boolean includeBase64;
    private boolean isPauseResumeCapable;
    private boolean isPaused;
    private boolean isRecording;
    private Method pauseMethod;
    private MediaRecorder recorder;
    private Method resumeMethod;
    private StopWatch stopWatch;
    private Timer timer;

    public AudioRecorderManager(ReactApplicationContext reactContext) {
        super(reactContext);
        this.isRecording = false;
        this.isPaused = false;
        this.includeBase64 = false;
        this.isPauseResumeCapable = false;
        this.pauseMethod = null;
        this.resumeMethod = null;
        this.context = reactContext;
        this.stopWatch = new StopWatch();
        this.isPauseResumeCapable = Build.VERSION.SDK_INT > 23;
        if (this.isPauseResumeCapable) {
            try {
                this.pauseMethod = MediaRecorder.class.getMethod("pause", new Class[0]);
                this.resumeMethod = MediaRecorder.class.getMethod("resume", new Class[0]);
            } catch (NoSuchMethodException e) {
                Log.d("ERROR", "Failed to get a reference to pause and/or resume method");
            }
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        Map<String, Object> constants = new HashMap<>();
        constants.put(DocumentDirectoryPath, getReactApplicationContext().getFilesDir().getAbsolutePath());
        constants.put(PicturesDirectoryPath, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath());
        constants.put(MainBundlePath, "");
        constants.put(CachesDirectoryPath, getReactApplicationContext().getCacheDir().getAbsolutePath());
        constants.put(LibraryDirectoryPath, "");
        constants.put(MusicDirectoryPath, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC).getAbsolutePath());
        constants.put(DownloadsDirectoryPath, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath());
        return constants;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "AudioRecorderManager";
    }

    @ReactMethod
    public void checkAuthorizationStatus(Promise promise) {
        int permissionCheck = ContextCompat.checkSelfPermission(getCurrentActivity(), "android.permission.RECORD_AUDIO");
        boolean permissionGranted = permissionCheck == 0;
        promise.resolve(Boolean.valueOf(permissionGranted));
    }

    @ReactMethod
    public void prepareRecordingAtPath(String recordingPath, ReadableMap recordingSettings, Promise promise) {
        if (this.isRecording) {
            logAndRejectPromise(promise, "INVALID_STATE", "Please call stopRecording before starting recording");
        }
        File destFile = new File(recordingPath);
        if (destFile.getParentFile() != null) {
            destFile.getParentFile().mkdirs();
        }
        this.recorder = new MediaRecorder();
        try {
            this.recorder.setAudioSource(recordingSettings.getInt("AudioSource"));
            int outputFormat = getOutputFormatFromString(recordingSettings.getString("OutputFormat"));
            this.recorder.setOutputFormat(outputFormat);
            int audioEncoder = getAudioEncoderFromString(recordingSettings.getString("AudioEncoding"));
            this.recorder.setAudioEncoder(audioEncoder);
            this.recorder.setAudioSamplingRate(recordingSettings.getInt("SampleRate"));
            this.recorder.setAudioChannels(recordingSettings.getInt("Channels"));
            this.recorder.setAudioEncodingBitRate(recordingSettings.getInt("AudioEncodingBitRate"));
            this.recorder.setOutputFile(destFile.getPath());
            this.includeBase64 = recordingSettings.getBoolean("IncludeBase64");
            this.currentOutputFile = recordingPath;
            try {
                this.recorder.prepare();
                promise.resolve(this.currentOutputFile);
            } catch (Exception e) {
                logAndRejectPromise(promise, "COULDNT_PREPARE_RECORDING_AT_PATH " + recordingPath, e.getMessage());
            }
        } catch (Exception e2) {
            logAndRejectPromise(promise, "COULDNT_CONFIGURE_MEDIA_RECORDER", "Make sure you've added RECORD_AUDIO permission to your AndroidManifest.xml file " + e2.getMessage());
        }
    }

    private int getAudioEncoderFromString(String audioEncoder) {
        switch (audioEncoder) {
            case "aac":
                return 3;
            case "aac_eld":
                return 5;
            case "amr_nb":
                return 1;
            case "amr_wb":
                return 2;
            case "he_aac":
                return 4;
            case "vorbis":
                return 6;
            default:
                Log.d("INVALID_AUDIO_ENCODER", "USING MediaRecorder.AudioEncoder.DEFAULT instead of " + audioEncoder + ": 0");
                return 0;
        }
    }

    private int getOutputFormatFromString(String outputFormat) {
        switch (outputFormat) {
            case "mpeg_4":
                return 2;
            case "aac_adts":
                return 6;
            case "amr_nb":
                return 3;
            case "amr_wb":
                return 4;
            case "three_gpp":
                return 1;
            case "webm":
                return 9;
            default:
                Log.d("INVALID_OUPUT_FORMAT", "USING MediaRecorder.OutputFormat.DEFAULT : 0");
                return 0;
        }
    }

    @ReactMethod
    public void startRecording(Promise promise) {
        if (this.recorder == null) {
            logAndRejectPromise(promise, "RECORDING_NOT_PREPARED", "Please call prepareRecordingAtPath before starting recording");
            return;
        }
        if (this.isRecording) {
            logAndRejectPromise(promise, "INVALID_STATE", "Please call stopRecording before starting recording");
            return;
        }
        this.recorder.start();
        this.stopWatch.reset();
        this.stopWatch.start();
        this.isRecording = true;
        this.isPaused = false;
        startTimer();
        promise.resolve(this.currentOutputFile);
    }

    @ReactMethod
    public void stopRecording(Promise promise) {
        if (!this.isRecording) {
            logAndRejectPromise(promise, "INVALID_STATE", "Please call startRecording before stopping recording");
            return;
        }
        stopTimer();
        this.isRecording = false;
        this.isPaused = false;
        try {
            try {
                this.recorder.stop();
                this.recorder.release();
                this.stopWatch.stop();
                this.recorder = null;
                promise.resolve(this.currentOutputFile);
                WritableMap result = Arguments.createMap();
                result.putString(NotificationCompat.CATEGORY_STATUS, "OK");
                result.putString("audioFileURL", "file://" + this.currentOutputFile);
                String base64 = "";
                if (this.includeBase64) {
                    try {
                        InputStream inputStream = new FileInputStream(this.currentOutputFile);
                        byte[] buffer = new byte[8192];
                        ByteArrayOutputStream output = new ByteArrayOutputStream();
                        while (true) {
                            try {
                                int bytesRead = inputStream.read(buffer);
                                if (bytesRead == -1) {
                                    break;
                                } else {
                                    output.write(buffer, 0, bytesRead);
                                }
                            } catch (IOException e) {
                                Log.e(TAG, "FAILED TO PARSE FILE");
                            }
                        }
                        byte[] bytes = output.toByteArray();
                        base64 = Base64.encodeToString(bytes, 0);
                    } catch (FileNotFoundException e2) {
                        Log.e(TAG, "FAILED TO FIND FILE");
                    }
                }
                result.putString("base64", base64);
                sendEvent("recordingFinished", result);
            } catch (RuntimeException e3) {
                logAndRejectPromise(promise, "RUNTIME_EXCEPTION", "No valid audio data received. You may be using a device that can't record audio.");
                this.recorder = null;
            }
        } catch (Throwable th) {
            this.recorder = null;
            throw th;
        }
    }

    @ReactMethod
    public void pauseRecording(Promise promise) {
        if (!this.isPauseResumeCapable || this.pauseMethod == null) {
            logAndRejectPromise(promise, "RUNTIME_EXCEPTION", "Method not available on this version of Android.");
            return;
        }
        if (!this.isPaused) {
            try {
                this.pauseMethod.invoke(this.recorder, new Object[0]);
                this.stopWatch.stop();
            } catch (IllegalAccessException | RuntimeException | InvocationTargetException e) {
                e.printStackTrace();
                logAndRejectPromise(promise, "RUNTIME_EXCEPTION", "Method not available on this version of Android.");
                return;
            }
        }
        this.isPaused = true;
        promise.resolve(null);
    }

    @ReactMethod
    public void resumeRecording(Promise promise) {
        if (!this.isPauseResumeCapable || this.resumeMethod == null) {
            logAndRejectPromise(promise, "RUNTIME_EXCEPTION", "Method not available on this version of Android.");
            return;
        }
        if (this.isPaused) {
            try {
                this.resumeMethod.invoke(this.recorder, new Object[0]);
                this.stopWatch.start();
            } catch (IllegalAccessException | RuntimeException | InvocationTargetException e) {
                e.printStackTrace();
                logAndRejectPromise(promise, "RUNTIME_EXCEPTION", "Method not available on this version of Android.");
                return;
            }
        }
        this.isPaused = false;
        promise.resolve(null);
    }

    private void startTimer() {
        this.timer = new Timer();
        this.timer.scheduleAtFixedRate(new TimerTask() { // from class: com.rnim.rn.audio.AudioRecorderManager.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (!AudioRecorderManager.this.isPaused) {
                    WritableMap body = Arguments.createMap();
                    body.putDouble("currentTime", AudioRecorderManager.this.stopWatch.getTimeSeconds());
                    AudioRecorderManager.this.sendEvent("recordingProgress", body);
                }
            }
        }, 0L, 1000L);
    }

    private void stopTimer() {
        if (this.timer != null) {
            this.timer.cancel();
            this.timer.purge();
            this.timer = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(String eventName, Object params) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(eventName, params);
    }

    private void logAndRejectPromise(Promise promise, String errorCode, String errorMessage) {
        Log.e(TAG, errorMessage);
        promise.reject(errorCode, errorMessage);
    }
}
