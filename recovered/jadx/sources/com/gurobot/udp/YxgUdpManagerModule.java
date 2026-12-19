package com.gurobot.udp;

import android.util.Log;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

/* JADX INFO: loaded from: classes.dex */
public class YxgUdpManagerModule extends ReactContextBaseJavaModule {
    private static final String PLUGIN_NAME = "YxgUdpManager";
    private boolean isCancel;
    private DatagramSocket server;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return PLUGIN_NAME;
    }

    @ReactMethod
    public void createUDPServer(int port, Callback cb) {
        startUdp(port, cb);
    }

    private void startUdp(final int port, final Callback cb) {
        new Thread(new Runnable() { // from class: com.gurobot.udp.YxgUdpManagerModule.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        if (YxgUdpManagerModule.this.server != null) {
                            YxgUdpManagerModule.this.server.disconnect();
                            YxgUdpManagerModule.this.server.close();
                            YxgUdpManagerModule.this.server = null;
                        }
                        YxgUdpManagerModule.this.server = new DatagramSocket(port);
                        YxgUdpManagerModule.this.server.setReuseAddress(true);
                        byte[] buf = new byte[1024];
                        DatagramPacket packet = new DatagramPacket(buf, buf.length);
                        Log.d("cyan", "start receive udp data...");
                        cb.invoke(0);
                        YxgUdpManagerModule.this.isCancel = false;
                        while (!YxgUdpManagerModule.this.isCancel) {
                            YxgUdpManagerModule.this.server.receive(packet);
                            String receiveMessage = new String(packet.getData(), 0, packet.getLength());
                            YxgUdpManagerModule.this.sendEventToJs("YxgReceiveUdpData", receiveMessage);
                        }
                        if (YxgUdpManagerModule.this.server != null) {
                            try {
                                YxgUdpManagerModule.this.server.setReuseAddress(true);
                            } catch (SocketException e) {
                                e.printStackTrace();
                            } finally {
                                YxgUdpManagerModule.this.server.disconnect();
                                YxgUdpManagerModule.this.server.close();
                                Log.d("cyan", "udp closed：" + port);
                            }
                        }
                    } catch (Throwable th) {
                        if (YxgUdpManagerModule.this.server != null) {
                            try {
                                YxgUdpManagerModule.this.server.setReuseAddress(true);
                            } catch (SocketException e2) {
                                e2.printStackTrace();
                            } finally {
                                YxgUdpManagerModule.this.server.disconnect();
                                YxgUdpManagerModule.this.server.close();
                                Log.d("cyan", "udp closed：" + port);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (YxgUdpManagerModule.this.server != null) {
                        try {
                            YxgUdpManagerModule.this.server.setReuseAddress(true);
                        } catch (SocketException e4) {
                            e4.printStackTrace();
                        } finally {
                            YxgUdpManagerModule.this.server.disconnect();
                            YxgUdpManagerModule.this.server.close();
                            Log.d("cyan", "udp closed：" + port);
                        }
                    }
                }
            }
        }).start();
    }

    public void sendEventToJs(String eventName, String obj) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(eventName, obj);
    }

    @ReactMethod
    public void close() {
        if (this.server != null) {
            if (this.server.isConnected()) {
                this.server.disconnect();
            }
            this.server.close();
        }
        this.isCancel = true;
    }

    public YxgUdpManagerModule(ReactApplicationContext reactContext) {
        super(reactContext);
        this.server = null;
        this.isCancel = false;
    }
}
