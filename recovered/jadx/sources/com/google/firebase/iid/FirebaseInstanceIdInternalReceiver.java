package com.google.firebase.iid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.support.v4.content.WakefulBroadcastReceiver;
import android.util.Log;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseInstanceIdInternalReceiver extends WakefulBroadcastReceiver {
    private static final Queue<Intent> bax = new LinkedList();
    private static final Queue<Intent> bay = new LinkedList();

    private static Intent zza(Context context, String str, Intent intent) {
        Intent intent2 = new Intent(context, (Class<?>) FirebaseInstanceIdInternalReceiver.class);
        intent2.setAction(str);
        intent2.putExtra("wrapped_intent", intent);
        return intent2;
    }

    static int zzb(Context context, String str, Intent intent) {
        switch (str) {
            case "com.google.firebase.INSTANCE_ID_EVENT":
                bax.offer(intent);
                break;
            case "com.google.firebase.MESSAGING_EVENT":
                bay.offer(intent);
                break;
            default:
                String strValueOf = String.valueOf(str);
                Log.w("FirebaseInstanceId", strValueOf.length() != 0 ? "Unknown service action: ".concat(strValueOf) : new String("Unknown service action: "));
                return 500;
        }
        Intent intent2 = new Intent(str);
        intent2.setPackage(context.getPackageName());
        return zzj(context, intent2);
    }

    public static Intent zzcww() {
        return bax.poll();
    }

    public static Intent zzcwx() {
        return bay.poll();
    }

    private static void zzg(Context context, Intent intent) {
        ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
        if (resolveInfoResolveService == null || resolveInfoResolveService.serviceInfo == null) {
            Log.e("FirebaseInstanceId", "Failed to resolve target intent service, skipping classname enforcement");
            return;
        }
        ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
        if (!context.getPackageName().equals(serviceInfo.packageName) || serviceInfo.name == null) {
            String strValueOf = String.valueOf(serviceInfo.packageName);
            String strValueOf2 = String.valueOf(serviceInfo.name);
            Log.e("FirebaseInstanceId", new StringBuilder(String.valueOf(strValueOf).length() + 94 + String.valueOf(strValueOf2).length()).append("Error resolving target intent service, skipping classname enforcement. Resolved service was: ").append(strValueOf).append("/").append(strValueOf2).toString());
            return;
        }
        String strConcat = serviceInfo.name;
        if (strConcat.startsWith(".")) {
            String strValueOf3 = String.valueOf(context.getPackageName());
            String strValueOf4 = String.valueOf(strConcat);
            strConcat = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf5 = String.valueOf(strConcat);
            Log.d("FirebaseInstanceId", strValueOf5.length() != 0 ? "Restricting intent to a specific service: ".concat(strValueOf5) : new String("Restricting intent to a specific service: "));
        }
        intent.setClassName(context.getPackageName(), strConcat);
    }

    public static Intent zzh(Context context, Intent intent) {
        return zza(context, "com.google.firebase.INSTANCE_ID_EVENT", intent);
    }

    public static Intent zzi(Context context, Intent intent) {
        return zza(context, "com.google.firebase.MESSAGING_EVENT", intent);
    }

    private static int zzj(Context context, Intent intent) {
        ComponentName componentNameStartService;
        zzg(context, intent);
        try {
            if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                componentNameStartService = startWakefulService(context, intent);
            } else {
                componentNameStartService = context.startService(intent);
                Log.d("FirebaseInstanceId", "Missing wake lock permission, service start may be delayed");
            }
            if (componentNameStartService != null) {
                return -1;
            }
            Log.e("FirebaseInstanceId", "Error while delivering the message: ServiceIntent not found.");
            return 404;
        } catch (SecurityException e) {
            Log.e("FirebaseInstanceId", "Error while delivering the message to the serviceIntent", e);
            return 401;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Intent intent2 = (Intent) intent.getParcelableExtra("wrapped_intent");
        if (intent2 == null) {
            Log.w("FirebaseInstanceId", "Missing wrapped intent");
        } else {
            zzb(context, intent.getAction(), intent2);
        }
    }
}
