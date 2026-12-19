package org.devio.p006rn.splashscreen;

import android.app.Activity;
import android.app.Dialog;
import android.os.Build;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class SplashScreen {
    private static WeakReference<Activity> mActivity;
    private static Dialog mSplashDialog;

    public static void show(final Activity activity, final int themeResId) {
        if (activity != null) {
            mActivity = new WeakReference<>(activity);
            activity.runOnUiThread(new Runnable() { // from class: org.devio.rn.splashscreen.SplashScreen.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!activity.isFinishing()) {
                        Dialog unused = SplashScreen.mSplashDialog = new Dialog(activity, themeResId);
                        SplashScreen.mSplashDialog.setContentView(C1037R.layout.launch_screen);
                        SplashScreen.mSplashDialog.setCancelable(false);
                        if (!SplashScreen.mSplashDialog.isShowing()) {
                            SplashScreen.mSplashDialog.show();
                        }
                    }
                }
            });
        }
    }

    public static void show(Activity activity, boolean fullScreen) {
        int resourceId = fullScreen ? C1037R.style.SplashScreen_Fullscreen : C1037R.style.SplashScreen_SplashTheme;
        show(activity, resourceId);
    }

    public static void show(Activity activity) {
        show(activity, false);
    }

    public static void hide(Activity activity) {
        if (activity == null) {
            if (mActivity != null) {
                activity = mActivity.get();
            } else {
                return;
            }
        }
        if (activity != null) {
            final Activity _activity = activity;
            _activity.runOnUiThread(new Runnable() { // from class: org.devio.rn.splashscreen.SplashScreen.2
                @Override // java.lang.Runnable
                public void run() {
                    if (SplashScreen.mSplashDialog != null && SplashScreen.mSplashDialog.isShowing()) {
                        boolean isDestroyed = false;
                        if (Build.VERSION.SDK_INT >= 17) {
                            isDestroyed = _activity.isDestroyed();
                        }
                        if (!_activity.isFinishing() && !isDestroyed) {
                            SplashScreen.mSplashDialog.dismiss();
                        }
                        Dialog unused = SplashScreen.mSplashDialog = null;
                    }
                }
            });
        }
    }
}
