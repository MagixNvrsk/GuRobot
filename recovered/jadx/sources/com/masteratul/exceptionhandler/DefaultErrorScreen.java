package com.masteratul.exceptionhandler;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.support.v4.app.NotificationCompat;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class DefaultErrorScreen extends Activity {
    private static String TAG = "RN_ERROR_HANDLER";
    private Button quitButton;
    private Button relaunchButton;
    private Button showDetailsButton;
    private TextView stackTraceView;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stackTraceString = "StackTrace unavailable";
        try {
            stackTraceString = getIntent().getExtras().getString("stack_trace_string");
        } catch (Exception e) {
            Log.e(TAG, String.format("Was not able to get StackTrace: %s", e.getMessage()));
        }
        setContentView(C0958R.layout.default_error_screen);
        this.quitButton = (Button) findViewById(C0958R.id.eh_quit_button);
        this.relaunchButton = (Button) findViewById(C0958R.id.eh_restart_button);
        this.showDetailsButton = (Button) findViewById(C0958R.id.eh_show_details_button);
        this.stackTraceView = (TextView) findViewById(C0958R.id.eh_stack_trace_text_view);
        this.stackTraceView.setText(stackTraceString);
        this.showDetailsButton.setOnClickListener(new View.OnClickListener() { // from class: com.masteratul.exceptionhandler.DefaultErrorScreen.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int stackTraceViewVisibility = DefaultErrorScreen.this.stackTraceView.getVisibility();
                if (stackTraceViewVisibility == 0) {
                    DefaultErrorScreen.this.stackTraceView.setVisibility(8);
                    DefaultErrorScreen.this.showDetailsButton.setText("SHOW DETAILS");
                } else {
                    DefaultErrorScreen.this.stackTraceView.setVisibility(0);
                    DefaultErrorScreen.this.showDetailsButton.setText("HIDE DETAILS");
                }
            }
        });
        this.relaunchButton.setOnClickListener(new View.OnClickListener() { // from class: com.masteratul.exceptionhandler.DefaultErrorScreen.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DefaultErrorScreen.doRestart(DefaultErrorScreen.this.getApplicationContext());
            }
        });
        this.quitButton.setOnClickListener(new View.OnClickListener() { // from class: com.masteratul.exceptionhandler.DefaultErrorScreen.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                System.exit(0);
            }
        });
    }

    public static void doRestart(Context c) {
        try {
            if (c != null) {
                PackageManager pm = c.getPackageManager();
                if (pm != null) {
                    Intent mStartActivity = pm.getLaunchIntentForPackage(c.getPackageName());
                    if (mStartActivity != null) {
                        mStartActivity.addFlags(67108864);
                        PendingIntent mPendingIntent = PendingIntent.getActivity(c, 654311, mStartActivity, 268435456);
                        AlarmManager mgr = (AlarmManager) c.getSystemService(NotificationCompat.CATEGORY_ALARM);
                        mgr.set(1, System.currentTimeMillis() + 100, mPendingIntent);
                        System.exit(0);
                        return;
                    }
                    throw new Exception("Was not able to restart application, mStartActivity null");
                }
                throw new Exception("Was not able to restart application, PM null");
            }
            throw new Exception("Was not able to restart application, Context null");
        } catch (Exception e) {
            Log.e(TAG, "Was not able to restart application");
        }
    }
}
