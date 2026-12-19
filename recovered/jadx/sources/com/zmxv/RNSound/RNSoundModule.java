package com.zmxv.RNSound;

import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class RNSoundModule extends ReactContextBaseJavaModule implements AudioManager.OnAudioFocusChangeListener {
    static final Object NULL = null;
    String category;
    ReactApplicationContext context;
    Double focusedPlayerKey;
    Boolean mixWithOthers;
    Map<Double, MediaPlayer> playerPool;
    Boolean wasPlayingBeforeFocusChange;

    public RNSoundModule(ReactApplicationContext context) {
        super(context);
        this.playerPool = new HashMap();
        this.mixWithOthers = true;
        this.wasPlayingBeforeFocusChange = false;
        this.context = context;
        this.category = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnPlay(boolean isPlaying, Double playerKey) {
        ReactContext reactContext = this.context;
        WritableMap params = Arguments.createMap();
        params.putBoolean("isPlaying", isPlaying);
        params.putDouble("playerKey", playerKey.doubleValue());
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("onPlayChange", params);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNSound";
    }

    @ReactMethod
    public void prepare(String fileName, Double key, ReadableMap options, final Callback callback) {
        MediaPlayer player = createMediaPlayer(fileName);
        if (player == null) {
            WritableMap e = Arguments.createMap();
            e.putInt("code", -1);
            e.putString("message", "resource not found");
            callback.invoke(e, NULL);
            return;
        }
        this.playerPool.put(key, player);
        if (this.category != null) {
            Integer category = null;
            switch (this.category) {
                case "Playback":
                    category = 3;
                    break;
                case "Ambient":
                    category = 5;
                    break;
                case "System":
                    category = 1;
                    break;
                case "Voice":
                    category = 0;
                    break;
                case "Ring":
                    category = 2;
                    break;
                default:
                    Log.e("RNSoundModule", String.format("Unrecognised category %s", this.category));
                    break;
            }
            if (category != null) {
                player.setAudioStreamType(category.intValue());
            }
        }
        player.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.zmxv.RNSound.RNSoundModule.1
            boolean callbackWasCalled = false;

            @Override // android.media.MediaPlayer.OnPreparedListener
            public synchronized void onPrepared(MediaPlayer mp) {
                try {
                    if (!this.callbackWasCalled) {
                        this.callbackWasCalled = true;
                        WritableMap props = Arguments.createMap();
                        props.putDouble("duration", ((double) mp.getDuration()) * 0.001d);
                        try {
                            callback.invoke(RNSoundModule.NULL, props);
                        } catch (RuntimeException runtimeException) {
                            Log.e("RNSoundModule", "Exception", runtimeException);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        });
        player.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.zmxv.RNSound.RNSoundModule.2
            boolean callbackWasCalled = false;

            @Override // android.media.MediaPlayer.OnErrorListener
            public synchronized boolean onError(MediaPlayer mp, int what, int extra) {
                try {
                    if (!this.callbackWasCalled) {
                        this.callbackWasCalled = true;
                        try {
                            WritableMap props = Arguments.createMap();
                            props.putInt("what", what);
                            props.putInt("extra", extra);
                            callback.invoke(props, RNSoundModule.NULL);
                        } catch (RuntimeException runtimeException) {
                            Log.e("RNSoundModule", "Exception", runtimeException);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
                return true;
            }
        });
        try {
            if (options.hasKey("loadSync") && options.getBoolean("loadSync")) {
                player.prepare();
            } else {
                player.prepareAsync();
            }
        } catch (Exception ignored) {
            Log.e("RNSoundModule", "Exception", ignored);
        }
    }

    protected MediaPlayer createMediaPlayer(String fileName) {
        int res = this.context.getResources().getIdentifier(fileName, "raw", this.context.getPackageName());
        MediaPlayer mediaPlayer = new MediaPlayer();
        if (res != 0) {
            try {
                AssetFileDescriptor afd = this.context.getResources().openRawResourceFd(res);
                mediaPlayer.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
                afd.close();
                return mediaPlayer;
            } catch (IOException e) {
                Log.e("RNSoundModule", "Exception", e);
                return null;
            }
        }
        if (fileName.startsWith("http://") || fileName.startsWith("https://")) {
            mediaPlayer.setAudioStreamType(3);
            Log.i("RNSoundModule", fileName);
            try {
                mediaPlayer.setDataSource(fileName);
                return mediaPlayer;
            } catch (IOException e2) {
                Log.e("RNSoundModule", "Exception", e2);
                return null;
            }
        }
        if (fileName.startsWith("asset:/")) {
            try {
                AssetFileDescriptor descriptor = this.context.getAssets().openFd(fileName.replace("asset:/", ""));
                mediaPlayer.setDataSource(descriptor.getFileDescriptor(), descriptor.getStartOffset(), descriptor.getLength());
                descriptor.close();
                return mediaPlayer;
            } catch (IOException e3) {
                Log.e("RNSoundModule", "Exception", e3);
                return null;
            }
        }
        File file = new File(fileName);
        if (!file.exists()) {
            return null;
        }
        mediaPlayer.setAudioStreamType(3);
        Log.i("RNSoundModule", fileName);
        try {
            mediaPlayer.setDataSource(fileName);
            return mediaPlayer;
        } catch (IOException e4) {
            Log.e("RNSoundModule", "Exception", e4);
            return null;
        }
    }

    @ReactMethod
    public void play(final Double key, final Callback callback) {
        MediaPlayer player = this.playerPool.get(key);
        if (player == null) {
            setOnPlay(false, key);
            if (callback != null) {
                callback.invoke(false);
                return;
            }
            return;
        }
        if (!player.isPlaying()) {
            if (!this.mixWithOthers.booleanValue()) {
                AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
                audioManager.requestAudioFocus(this, 3, 1);
                this.focusedPlayerKey = key;
            }
            player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.zmxv.RNSound.RNSoundModule.3
                boolean callbackWasCalled = false;

                @Override // android.media.MediaPlayer.OnCompletionListener
                public synchronized void onCompletion(MediaPlayer mp) {
                    if (!mp.isLooping()) {
                        RNSoundModule.this.setOnPlay(false, key);
                        if (!this.callbackWasCalled) {
                            this.callbackWasCalled = true;
                            try {
                                callback.invoke(true);
                            } catch (Exception e) {
                            }
                        }
                    }
                }
            });
            player.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.zmxv.RNSound.RNSoundModule.4
                boolean callbackWasCalled = false;

                @Override // android.media.MediaPlayer.OnErrorListener
                public synchronized boolean onError(MediaPlayer mp, int what, int extra) {
                    RNSoundModule.this.setOnPlay(false, key);
                    if (!this.callbackWasCalled) {
                        this.callbackWasCalled = true;
                        try {
                            callback.invoke(true);
                        } catch (Exception e) {
                        }
                    }
                    return true;
                }
            });
            player.start();
            setOnPlay(true, key);
        }
    }

    @ReactMethod
    public void pause(Double key, Callback callback) {
        MediaPlayer player = this.playerPool.get(key);
        if (player != null && player.isPlaying()) {
            player.pause();
        }
        if (callback != null) {
            callback.invoke(new Object[0]);
        }
    }

    @ReactMethod
    public void stop(Double key, Callback callback) {
        MediaPlayer player = this.playerPool.get(key);
        if (player != null && player.isPlaying()) {
            player.pause();
            player.seekTo(0);
        }
        if (!this.mixWithOthers.booleanValue() && key == this.focusedPlayerKey) {
            AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
            audioManager.abandonAudioFocus(this);
        }
        callback.invoke(new Object[0]);
    }

    @ReactMethod
    public void reset(Double key) {
        MediaPlayer player = this.playerPool.get(key);
        if (player != null) {
            player.reset();
        }
    }

    @ReactMethod
    public void release(Double key) {
        MediaPlayer player = this.playerPool.get(key);
        if (player != null) {
            player.reset();
            player.release();
            this.playerPool.remove(key);
            if (!this.mixWithOthers.booleanValue() && key == this.focusedPlayerKey) {
                AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
                audioManager.abandonAudioFocus(this);
            }
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void onCatalystInstanceDestroy() {
        Iterator<Map.Entry<Double, MediaPlayer>> it = this.playerPool.entrySet().iterator();
        while (it.hasNext()) {
            MediaPlayer player = it.next().getValue();
            if (player != null) {
                player.reset();
                player.release();
            }
            it.remove();
        }
    }

    @ReactMethod
    public void setVolume(Double key, Float left, Float right) {
        MediaPlayer player = this.playerPool.get(key);
        if (player != null) {
            player.setVolume(left.floatValue(), right.floatValue());
        }
    }

    @ReactMethod
    public void getSystemVolume(Callback callback) {
        try {
            AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
            callback.invoke(NULL, Float.valueOf(audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3)));
        } catch (Exception error) {
            WritableMap e = Arguments.createMap();
            e.putInt("code", -1);
            e.putString("message", error.getMessage());
            callback.invoke(e);
        }
    }

    @ReactMethod
    public void setSystemVolume(Float value) {
        AudioManager audioManager = (AudioManager) this.context.getSystemService("audio");
        int volume = Math.round(audioManager.getStreamMaxVolume(3) * value.floatValue());
        audioManager.setStreamVolume(3, volume, 0);
    }

    @ReactMethod
    public void setLooping(Double key, Boolean looping) {
        MediaPlayer player = this.playerPool.get(key);
        if (player != null) {
            player.setLooping(looping.booleanValue());
        }
    }

    @ReactMethod
    public void setSpeed(Double key, Float speed) {
        if (Build.VERSION.SDK_INT < 23) {
            Log.w("RNSoundModule", "setSpeed ignored due to sdk limit");
            return;
        }
        MediaPlayer player = this.playerPool.get(key);
        if (player != null) {
            player.setPlaybackParams(player.getPlaybackParams().setSpeed(speed.floatValue()));
        }
    }

    @ReactMethod
    public void setCurrentTime(Double key, Float sec) {
        MediaPlayer player = this.playerPool.get(key);
        if (player != null) {
            player.seekTo(Math.round(sec.floatValue() * 1000.0f));
        }
    }

    @ReactMethod
    public void getCurrentTime(Double key, Callback callback) {
        MediaPlayer player = this.playerPool.get(key);
        if (player == null) {
            callback.invoke(-1, false);
        } else {
            callback.invoke(Double.valueOf(((double) player.getCurrentPosition()) * 0.001d), Boolean.valueOf(player.isPlaying()));
        }
    }

    @ReactMethod
    public void setSpeakerphoneOn(Double key, Boolean speaker) {
        MediaPlayer player = this.playerPool.get(key);
        if (player != null) {
            player.setAudioStreamType(3);
            ReactApplicationContext reactApplicationContext = this.context;
            ReactApplicationContext reactApplicationContext2 = this.context;
            AudioManager audioManager = (AudioManager) reactApplicationContext.getSystemService("audio");
            if (speaker.booleanValue()) {
                audioManager.setMode(3);
            } else {
                audioManager.setMode(0);
            }
            audioManager.setSpeakerphoneOn(speaker.booleanValue());
        }
    }

    @ReactMethod
    public void setCategory(String category, Boolean mixWithOthers) {
        this.category = category;
        this.mixWithOthers = mixWithOthers;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int focusChange) {
        MediaPlayer player;
        if (!this.mixWithOthers.booleanValue() && (player = this.playerPool.get(this.focusedPlayerKey)) != null) {
            if (focusChange <= 0) {
                this.wasPlayingBeforeFocusChange = Boolean.valueOf(player.isPlaying());
                if (this.wasPlayingBeforeFocusChange.booleanValue()) {
                    pause(this.focusedPlayerKey, null);
                    return;
                }
                return;
            }
            if (this.wasPlayingBeforeFocusChange.booleanValue()) {
                play(this.focusedPlayerKey, null);
                this.wasPlayingBeforeFocusChange = false;
            }
        }
    }

    @ReactMethod
    public void enable(Boolean enabled) {
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        Map<String, Object> constants = new HashMap<>();
        constants.put("IsAndroid", true);
        return constants;
    }
}
