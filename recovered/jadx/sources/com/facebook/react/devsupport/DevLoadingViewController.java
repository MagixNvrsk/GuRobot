package com.facebook.react.devsupport;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.facebook.common.logging.FLog;
import com.facebook.react.C0425R;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.ReactConstants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Locale;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(3)
public class DevLoadingViewController {
    private static boolean sEnabled = true;

    @Nullable
    private PopupWindow mDevLoadingPopup;

    @Nullable
    private TextView mDevLoadingView;
    private final ReactInstanceManagerDevHelper mReactInstanceManagerHelper;

    public static void setDevLoadingEnabled(boolean enabled) {
        sEnabled = enabled;
    }

    public DevLoadingViewController(Context context, ReactInstanceManagerDevHelper reactInstanceManagerHelper) {
        this.mReactInstanceManagerHelper = reactInstanceManagerHelper;
    }

    public void showMessage(final String message) {
        if (sEnabled) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DevLoadingViewController.1
                @Override // java.lang.Runnable
                public void run() {
                    DevLoadingViewController.this.showInternal(message);
                }
            });
        }
    }

    public void showForUrl(String url) {
        Context context = getContext();
        if (context != null) {
            try {
                URL parsedURL = new URL(url);
                showMessage(context.getString(C0425R.string.catalyst_loading_from_url, parsedURL.getHost() + ":" + parsedURL.getPort()));
            } catch (MalformedURLException e) {
                FLog.m42e(ReactConstants.TAG, "Bundle url format is invalid. \n\n" + e.toString());
            }
        }
    }

    public void showForRemoteJSEnabled() {
        Context context = getContext();
        if (context != null) {
            showMessage(context.getString(C0425R.string.catalyst_remotedbg_message));
        }
    }

    public void updateProgress(@Nullable final String status, @Nullable final Integer done, @Nullable final Integer total) {
        if (sEnabled) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DevLoadingViewController.2
                @Override // java.lang.Runnable
                public void run() {
                    StringBuilder message = new StringBuilder();
                    message.append(status != null ? status : "Loading");
                    if (done != null && total != null && total.intValue() > 0) {
                        message.append(String.format(Locale.getDefault(), " %.1f%% (%d/%d)", Float.valueOf((done.intValue() / total.intValue()) * 100.0f), done, total));
                    }
                    message.append("…");
                    if (DevLoadingViewController.this.mDevLoadingView != null) {
                        DevLoadingViewController.this.mDevLoadingView.setText(message);
                    }
                }
            });
        }
    }

    public void hide() {
        if (sEnabled) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.DevLoadingViewController.3
                @Override // java.lang.Runnable
                public void run() {
                    DevLoadingViewController.this.hideInternal();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showInternal(String message) {
        if (this.mDevLoadingPopup == null || !this.mDevLoadingPopup.isShowing()) {
            Activity currentActivity = this.mReactInstanceManagerHelper.getCurrentActivity();
            if (currentActivity == null) {
                FLog.m42e(ReactConstants.TAG, "Unable to display loading message because react activity isn't available");
                return;
            }
            Rect rectangle = new Rect();
            currentActivity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rectangle);
            int topOffset = rectangle.top;
            LayoutInflater inflater = (LayoutInflater) currentActivity.getSystemService("layout_inflater");
            this.mDevLoadingView = (TextView) inflater.inflate(C0425R.layout.dev_loading_view, (ViewGroup) null);
            this.mDevLoadingView.setText(message);
            this.mDevLoadingPopup = new PopupWindow(this.mDevLoadingView, -1, -2);
            this.mDevLoadingPopup.setTouchable(false);
            this.mDevLoadingPopup.showAtLocation(currentActivity.getWindow().getDecorView(), 0, 0, topOffset);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideInternal() {
        if (this.mDevLoadingPopup != null && this.mDevLoadingPopup.isShowing()) {
            this.mDevLoadingPopup.dismiss();
            this.mDevLoadingPopup = null;
            this.mDevLoadingView = null;
        }
    }

    @Nullable
    private Context getContext() {
        return this.mReactInstanceManagerHelper.getCurrentActivity();
    }
}
