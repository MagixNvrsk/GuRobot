package com.gurobot;

import android.app.Application;
import android.content.Context;
import com.AlexanderZaytsev.RNI18n.RNI18nPackage;
import com.cmcewen.blurview.BlurViewPackage;
import com.facebook.react.ReactApplication;
import com.facebook.react.ReactNativeHost;
import com.facebook.react.ReactPackage;
import com.facebook.react.shell.MainReactPackage;
import com.facebook.soloader.SoLoader;
import com.gurobot.http.NativeHttpPackage;
import com.gurobot.opensettings.YxgOpenSettingsPackage;
import com.gurobot.tool.SpUtils;
import com.gurobot.tool.YxgToolsPackage;
import com.gurobot.udp.YxgUdpManagerPackage;
import com.gurobot.wifi.YxgWifiListPackage;
import com.learnium.RNDeviceInfo.RNDeviceInfo;
import com.masteratul.exceptionhandler.ReactNativeExceptionHandlerPackage;
import com.oblador.vectoricons.VectorIconsPackage;
import com.p002BV.LinearGradient.LinearGradientPackage;
import com.pusherman.networkinfo.RNNetworkInfoPackage;
import com.rnfs.RNFSPackage;
import com.rnim.p003rn.audio.ReactNativeAudioPackage;
import com.zmxv.RNSound.RNSoundPackage;
import java.util.Arrays;
import java.util.List;
import org.devio.p006rn.splashscreen.SplashScreenReactPackage;

/* JADX INFO: loaded from: classes.dex */
public class MainApplication extends Application implements ReactApplication {
    private static int activityVisibilityCount = 0;
    private final ReactNativeHost mReactNativeHost = new ReactNativeHost(this) { // from class: com.gurobot.MainApplication.1
        @Override // com.facebook.react.ReactNativeHost
        public boolean getUseDeveloperSupport() {
            return false;
        }

        @Override // com.facebook.react.ReactNativeHost
        protected List<ReactPackage> getPackages() {
            return Arrays.asList(new MainReactPackage(), new RNI18nPackage(), new RNDeviceInfo(), new ReactNativeExceptionHandlerPackage(), new SplashScreenReactPackage(), new RNSoundPackage(), new ReactNativeAudioPackage(), new RNFSPackage(), new RNNetworkInfoPackage(), new LinearGradientPackage(), new VectorIconsPackage(), new BlurViewPackage(), new YxgOpenSettingsPackage(), new YxgUdpManagerPackage(), new YxgToolsPackage(), new NativeHttpPackage(), new YxgWifiListPackage());
        }

        @Override // com.facebook.react.ReactNativeHost
        protected String getJSMainModuleName() {
            return "index";
        }
    };

    @Override // com.facebook.react.ReactApplication
    public ReactNativeHost getReactNativeHost() {
        return this.mReactNativeHost;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        SpUtils.init(this);
        SpUtils.putString("product", BuildConfig.FLAVOR);
        SoLoader.init((Context) this, false);
    }

    public static boolean isAppRunningFront() {
        return activityVisibilityCount > 0;
    }

    public static void setIsAppRunningFront(boolean isAppRunningFront) {
        if (isAppRunningFront) {
            activityVisibilityCount++;
        } else {
            activityVisibilityCount--;
        }
    }
}
