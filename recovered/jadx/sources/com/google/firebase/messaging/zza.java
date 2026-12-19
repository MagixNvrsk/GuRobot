package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceIdInternalReceiver;
import java.util.Arrays;
import java.util.List;
import java.util.MissingFormatArgumentException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
class zza {
    static zza baM;
    private final AtomicInteger baN = new AtomicInteger((int) SystemClock.elapsedRealtime());
    private final Context mContext;

    private zza(Context context) {
        this.mContext = context.getApplicationContext();
    }

    private PendingIntent zza(Bundle bundle, PendingIntent pendingIntent) {
        Intent intent = new Intent("com.google.firebase.messaging.NOTIFICATION_OPEN");
        zza(intent, bundle);
        intent.putExtra("pending_intent", pendingIntent);
        return PendingIntent.getBroadcast(this.mContext, zzblg(), FirebaseInstanceIdInternalReceiver.zzi(this.mContext, intent), 1073741824);
    }

    private void zza(Intent intent, Bundle bundle) {
        for (String str : bundle.keySet()) {
            if (str.startsWith("google.c.a.") || str.equals("from")) {
                intent.putExtra(str, bundle.getString(str));
            }
        }
    }

    private void zza(String str, Notification notification) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
        if (TextUtils.isEmpty(str)) {
            str = new StringBuilder(37).append("GCM-Notification:").append(SystemClock.uptimeMillis()).toString();
        }
        notificationManager.notify(str, 0, notification);
    }

    static boolean zzac(Bundle bundle) {
        return "1".equals(zzf(bundle, "gcm.n.e")) || zzf(bundle, "gcm.n.icon") != null;
    }

    private Notification zzaf(Bundle bundle) {
        String strZzg = zzg(bundle, "gcm.n.title");
        String strZzg2 = zzg(bundle, "gcm.n.body");
        int iZzka = zzka(zzf(bundle, "gcm.n.icon"));
        String strZzf = zzf(bundle, "gcm.n.color");
        Uri uriZzkb = zzkb(zzat(bundle));
        PendingIntent pendingIntentZzag = zzag(bundle);
        PendingIntent pendingIntentZzau = null;
        if (FirebaseMessagingService.zzav(bundle)) {
            pendingIntentZzag = zza(bundle, pendingIntentZzag);
            pendingIntentZzau = zzau(bundle);
        }
        NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(this.mContext).setAutoCancel(true).setSmallIcon(iZzka);
        if (TextUtils.isEmpty(strZzg)) {
            smallIcon.setContentTitle(this.mContext.getApplicationInfo().loadLabel(this.mContext.getPackageManager()));
        } else {
            smallIcon.setContentTitle(strZzg);
        }
        if (!TextUtils.isEmpty(strZzg2)) {
            smallIcon.setContentText(strZzg2);
            smallIcon.setStyle(new NotificationCompat.BigTextStyle().bigText(strZzg2));
        }
        if (!TextUtils.isEmpty(strZzf)) {
            smallIcon.setColor(Color.parseColor(strZzf));
        }
        if (uriZzkb != null) {
            smallIcon.setSound(uriZzkb);
        }
        if (pendingIntentZzag != null) {
            smallIcon.setContentIntent(pendingIntentZzag);
        }
        if (pendingIntentZzau != null) {
            smallIcon.setDeleteIntent(pendingIntentZzau);
        }
        return smallIcon.build();
    }

    private PendingIntent zzag(Bundle bundle) {
        Intent intent;
        String strZzf = zzf(bundle, "gcm.n.click_action");
        if (TextUtils.isEmpty(strZzf)) {
            Intent launchIntentForPackage = this.mContext.getPackageManager().getLaunchIntentForPackage(this.mContext.getPackageName());
            if (launchIntentForPackage == null) {
                Log.w("FirebaseMessaging", "No activity found to launch app");
                return null;
            }
            intent = launchIntentForPackage;
        } else {
            Intent intent2 = new Intent(strZzf);
            intent2.setPackage(this.mContext.getPackageName());
            intent2.setFlags(268435456);
            intent = intent2;
        }
        Bundle bundle2 = new Bundle(bundle);
        FirebaseMessagingService.zzab(bundle2);
        intent.putExtras(bundle2);
        for (String str : bundle2.keySet()) {
            if (str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                intent.removeExtra(str);
            }
        }
        return PendingIntent.getActivity(this.mContext, zzblg(), intent, 1073741824);
    }

    static String zzat(Bundle bundle) {
        String strZzf = zzf(bundle, "gcm.n.sound2");
        return TextUtils.isEmpty(strZzf) ? zzf(bundle, "gcm.n.sound") : strZzf;
    }

    private PendingIntent zzau(Bundle bundle) {
        Intent intent = new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS");
        zza(intent, bundle);
        return PendingIntent.getBroadcast(this.mContext, zzblg(), FirebaseInstanceIdInternalReceiver.zzi(this.mContext, intent), 1073741824);
    }

    private int zzblg() {
        return this.baN.incrementAndGet();
    }

    static boolean zzdc(Context context) {
        if (((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.importance == 100;
            }
        }
        return false;
    }

    static synchronized zza zzer(Context context) {
        if (baM == null) {
            baM = new zza(context);
        }
        return baM;
    }

    static String zzf(Bundle bundle, String str) {
        String string = bundle.getString(str);
        return string == null ? bundle.getString(str.replace("gcm.n.", "gcm.notification.")) : string;
    }

    private String zzg(Bundle bundle, String str) {
        String strZzf = zzf(bundle, str);
        if (!TextUtils.isEmpty(strZzf)) {
            return strZzf;
        }
        String strZzh = zzh(bundle, str);
        if (TextUtils.isEmpty(strZzh)) {
            return null;
        }
        Resources resources = this.mContext.getResources();
        int identifier = resources.getIdentifier(strZzh, "string", this.mContext.getPackageName());
        if (identifier == 0) {
            String strValueOf = String.valueOf(str);
            String strValueOf2 = String.valueOf("_loc_key");
            String strValueOf3 = String.valueOf(zzjz(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf)));
            Log.w("FirebaseMessaging", new StringBuilder(String.valueOf(strValueOf3).length() + 49 + String.valueOf(strZzh).length()).append(strValueOf3).append(" resource not found: ").append(strZzh).append(" Default value will be used.").toString());
            return null;
        }
        Object[] objArrZzi = zzi(bundle, str);
        if (objArrZzi == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArrZzi);
        } catch (MissingFormatArgumentException e) {
            String strValueOf4 = String.valueOf(Arrays.toString(objArrZzi));
            Log.w("FirebaseMessaging", new StringBuilder(String.valueOf(strZzh).length() + 58 + String.valueOf(strValueOf4).length()).append("Missing format argument for ").append(strZzh).append(": ").append(strValueOf4).append(" Default value will be used.").toString(), e);
            return null;
        }
    }

    static String zzh(Bundle bundle, String str) {
        String strValueOf = String.valueOf(str);
        String strValueOf2 = String.valueOf("_loc_key");
        return zzf(bundle, strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static Object[] zzi(Bundle bundle, String str) {
        String strValueOf = String.valueOf(str);
        String strValueOf2 = String.valueOf("_loc_args");
        String strZzf = zzf(bundle, strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
        if (TextUtils.isEmpty(strZzf)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(strZzf);
            String[] strArr = new String[jSONArray.length()];
            for (int i = 0; i < strArr.length; i++) {
                strArr[i] = jSONArray.opt(i);
            }
            return strArr;
        } catch (JSONException e) {
            String strValueOf3 = String.valueOf(str);
            String strValueOf4 = String.valueOf("_loc_args");
            String strValueOf5 = String.valueOf(zzjz(strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3)));
            Log.w("FirebaseMessaging", new StringBuilder(String.valueOf(strValueOf5).length() + 41 + String.valueOf(strZzf).length()).append("Malformed ").append(strValueOf5).append(": ").append(strZzf).append("  Default value will be used.").toString());
            return null;
        }
    }

    private static String zzjz(String str) {
        return str.substring("gcm.n.".length());
    }

    private int zzka(String str) {
        if (!TextUtils.isEmpty(str)) {
            Resources resources = this.mContext.getResources();
            int identifier = resources.getIdentifier(str, "drawable", this.mContext.getPackageName());
            if (identifier != 0) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str, "mipmap", this.mContext.getPackageName());
            if (identifier2 != 0) {
                return identifier2;
            }
            Log.w("FirebaseMessaging", new StringBuilder(String.valueOf(str).length() + 57).append("Icon resource ").append(str).append(" not found. Notification will use app icon.").toString());
        }
        int i = this.mContext.getApplicationInfo().icon;
        return i == 0 ? android.R.drawable.sym_def_app_icon : i;
    }

    private Uri zzkb(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if ("default".equals(str) || this.mContext.getResources().getIdentifier(str, "raw", this.mContext.getPackageName()) == 0) {
            return RingtoneManager.getDefaultUri(2);
        }
        String strValueOf = String.valueOf("android.resource://");
        String strValueOf2 = String.valueOf(this.mContext.getPackageName());
        return Uri.parse(new StringBuilder(String.valueOf(strValueOf).length() + 5 + String.valueOf(strValueOf2).length() + String.valueOf(str).length()).append(strValueOf).append(strValueOf2).append("/raw/").append(str).toString());
    }

    void zzas(Bundle bundle) {
        zza(zzf(bundle, "gcm.n.tag"), zzaf(bundle));
    }
}
