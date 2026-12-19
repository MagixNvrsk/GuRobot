package com.pusherman.networkinfo;

import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.util.Log;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import java.net.Inet4Address;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RNNetworkInfo extends ReactContextBaseJavaModule {
    public static List<String> DSLITE_LIST = Arrays.asList("192.0.0.0", "192.0.0.1", "192.0.0.2", "192.0.0.3", "192.0.0.4", "192.0.0.5", "192.0.0.6", "192.0.0.7");
    public static final String TAG = "RNNetworkInfo";
    WifiManager wifi;

    public RNNetworkInfo(ReactApplicationContext reactContext) {
        super(reactContext);
        this.wifi = (WifiManager) reactContext.getApplicationContext().getSystemService("wifi");
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return TAG;
    }

    @ReactMethod
    public void getSSID(Callback callback) {
        WifiInfo info = this.wifi.getConnectionInfo();
        String ssid = "error";
        if (info.getSupplicantState() == SupplicantState.COMPLETED) {
            ssid = info.getSSID();
            if (ssid.startsWith("\"") && ssid.endsWith("\"")) {
                ssid = ssid.substring(1, ssid.length() - 1);
            }
        }
        callback.invoke(ssid);
    }

    @ReactMethod
    public void getBSSID(Callback callback) {
        WifiInfo info = this.wifi.getConnectionInfo();
        String bssid = "error";
        if (info.getSupplicantState() == SupplicantState.COMPLETED) {
            bssid = this.wifi.getConnectionInfo().getBSSID();
        }
        callback.invoke(bssid);
    }

    @ReactMethod
    public void getBroadcast(Callback callback) {
        String ipAddress = "error";
        for (InterfaceAddress address : getInetAddresses()) {
            if (!address.getAddress().isLoopbackAddress()) {
                ipAddress = address.getBroadcast().toString();
            }
        }
        callback.invoke(ipAddress);
    }

    @ReactMethod
    public void getIPAddress(Callback callback) {
        String ipAddress = "error";
        for (InterfaceAddress address : getInetAddresses()) {
            if (!address.getAddress().isLoopbackAddress()) {
                String tmp = address.getAddress().getHostAddress().toString();
                if (!inDSLITERange(tmp).booleanValue()) {
                    ipAddress = tmp;
                }
            }
        }
        callback.invoke(ipAddress);
    }

    @ReactMethod
    public void getIPV4Address(Callback callback) {
        String ipAddress = "0.0.0.0";
        for (InterfaceAddress address : getInetAddresses()) {
            if (!address.getAddress().isLoopbackAddress() && (address.getAddress() instanceof Inet4Address)) {
                String tmp = address.getAddress().getHostAddress().toString();
                if (!inDSLITERange(tmp).booleanValue()) {
                    ipAddress = tmp;
                }
            }
        }
        callback.invoke(ipAddress);
    }

    private Boolean inDSLITERange(String ip) {
        return Boolean.valueOf(DSLITE_LIST.contains(ip));
    }

    private List<InterfaceAddress> getInetAddresses() {
        List<InterfaceAddress> addresses = new ArrayList<>();
        try {
            Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces();
            while (en.hasMoreElements()) {
                NetworkInterface intf = en.nextElement();
                for (InterfaceAddress interface_address : intf.getInterfaceAddresses()) {
                    addresses.add(interface_address);
                }
            }
        } catch (Exception ex) {
            Log.e(TAG, ex.toString());
        }
        return addresses;
    }
}
