package com.google.firebase.iid;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.annotation.WorkerThread;
import android.support.v4.app.NotificationCompat;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstanceIdService extends zzb {
    private static final Object baA = new Object();
    private static boolean baB = false;
    private static BroadcastReceiver baz;
    private boolean baC = false;

    static void zza(Context context, FirebaseInstanceId firebaseInstanceId) {
        synchronized (baA) {
            if (baB) {
                return;
            }
            if (firebaseInstanceId.zzcwt() == null || firebaseInstanceId.zzcwv().zzcxa() != null) {
                zzen(context);
            }
        }
    }

    private void zza(Intent intent, boolean z) {
        synchronized (baA) {
            baB = false;
        }
        if (zzf.zzdi(this) == null) {
            return;
        }
        FirebaseInstanceId firebaseInstanceId = FirebaseInstanceId.getInstance();
        zze zzeVarZzcwv = firebaseInstanceId.zzcwv();
        if (firebaseInstanceId.zzcwt() == null) {
            try {
                if (firebaseInstanceId.zzcwu() == null) {
                    zzd(intent, "returned token is null");
                    return;
                }
                if (this.baC) {
                    Log.d("FirebaseInstanceId", "get master token succeeded");
                }
                zza(this, firebaseInstanceId);
                onTokenRefresh();
                return;
            } catch (IOException e) {
                zzd(intent, e.getMessage());
                return;
            } catch (SecurityException e2) {
                Log.e("FirebaseInstanceId", "Unable to get master token", e2);
                return;
            }
        }
        for (String strZzcxa = zzeVarZzcwv.zzcxa(); strZzcxa != null; strZzcxa = zzeVarZzcwv.zzcxa()) {
            String[] strArrSplit = strZzcxa.split("!");
            if (strArrSplit.length == 2) {
                String str = strArrSplit[0];
                String str2 = strArrSplit[1];
                byte b = -1;
                try {
                    switch (str.hashCode()) {
                        case 83:
                            if (str.equals("S")) {
                                b = 0;
                            }
                            break;
                        case 85:
                            if (str.equals("U")) {
                                b = 1;
                            }
                            break;
                    }
                    switch (b) {
                        case 0:
                            FirebaseInstanceId.getInstance().zzsw(str2);
                            if (this.baC) {
                                Log.d("FirebaseInstanceId", "subscribe operation succeeded");
                            }
                            break;
                        case 1:
                            FirebaseInstanceId.getInstance().zzsx(str2);
                            if (this.baC) {
                                Log.d("FirebaseInstanceId", "unsubscribe operation succeeded");
                            }
                            break;
                    }
                } catch (IOException e3) {
                    zzd(intent, e3.getMessage());
                    return;
                }
            }
            zzeVarZzcwv.zzsz(strZzcxa);
        }
        Log.d("FirebaseInstanceId", "topic sync succeeded");
    }

    private void zza(zzf zzfVar, Bundle bundle) {
        String strZzdi = zzf.zzdi(this);
        if (strZzdi == null) {
            Log.w("FirebaseInstanceId", "Unable to respond to ping due to missing target package");
            return;
        }
        Intent intent = new Intent("com.google.android.gcm.intent.SEND");
        intent.setPackage(strZzdi);
        intent.putExtras(bundle);
        zzfVar.zzs(intent);
        intent.putExtra("google.to", "google.com/iid");
        intent.putExtra("google.message_id", zzf.zzbmc());
        sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    private String zzad(Intent intent) {
        String stringExtra = intent.getStringExtra("subtype");
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Intent zzafa(int i) {
        Context applicationContext = FirebaseApp.getInstance().getApplicationContext();
        Intent intent = new Intent("ACTION_TOKEN_REFRESH_RETRY");
        intent.putExtra("next_retry_delay_in_seconds", i);
        return FirebaseInstanceIdInternalReceiver.zzh(applicationContext, intent);
    }

    private void zzafb(int i) {
        ((AlarmManager) getSystemService(NotificationCompat.CATEGORY_ALARM)).set(3, SystemClock.elapsedRealtime() + ((long) (i * 1000)), PendingIntent.getBroadcast(this, 0, zzafa(i * 2), 268435456));
    }

    private int zzb(Intent intent, boolean z) {
        int intExtra = intent == null ? 10 : intent.getIntExtra("next_retry_delay_in_seconds", 0);
        if (intExtra < 10 && !z) {
            return 30;
        }
        if (intExtra < 10) {
            return 10;
        }
        if (intExtra > 28800) {
            return 28800;
        }
        return intExtra;
    }

    private void zzd(Intent intent, String str) {
        boolean zZzeo = zzeo(this);
        final int iZzb = zzb(intent, zZzeo);
        Log.d("FirebaseInstanceId", new StringBuilder(String.valueOf(str).length() + 47).append("background sync failed: ").append(str).append(", retry in ").append(iZzb).append("s").toString());
        synchronized (baA) {
            zzafb(iZzb);
            baB = true;
        }
        if (zZzeo) {
            return;
        }
        if (this.baC) {
            Log.d("FirebaseInstanceId", "device not connected. Connectivity change received registered");
        }
        if (baz == null) {
            baz = new BroadcastReceiver() { // from class: com.google.firebase.iid.FirebaseInstanceIdService.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent2) {
                    if (FirebaseInstanceIdService.zzeo(context)) {
                        if (FirebaseInstanceIdService.this.baC) {
                            Log.d("FirebaseInstanceId", "connectivity changed. starting background sync.");
                        }
                        FirebaseInstanceIdService.this.getApplicationContext().unregisterReceiver(this);
                        context.sendBroadcast(FirebaseInstanceIdService.zzafa(iZzb));
                    }
                }
            };
        }
        getApplicationContext().registerReceiver(baz, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    static void zzen(Context context) {
        if (zzf.zzdi(context) == null) {
            return;
        }
        synchronized (baA) {
            if (!baB) {
                context.sendBroadcast(zzafa(0));
                baB = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzeo(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    private zzd zzsy(String str) {
        if (str == null) {
            return zzd.zzb(this, null);
        }
        Bundle bundle = new Bundle();
        bundle.putString("subtype", str);
        return zzd.zzb(this, bundle);
    }

    @WorkerThread
    public void onTokenRefresh() {
    }

    @Override // com.google.firebase.iid.zzb
    protected Intent zzaa(Intent intent) {
        return FirebaseInstanceIdInternalReceiver.zzcww();
    }

    @Override // com.google.firebase.iid.zzb
    protected int zzab(Intent intent) {
        this.baC = Log.isLoggable("FirebaseInstanceId", 3);
        if (intent.getStringExtra("error") == null && intent.getStringExtra("registration_id") == null) {
            return super.zzab(intent);
        }
        String strZzad = zzad(intent);
        if (this.baC) {
            String strValueOf = String.valueOf(strZzad);
            Log.d("FirebaseInstanceId", strValueOf.length() != 0 ? "Register result in service ".concat(strValueOf) : new String("Register result in service "));
        }
        zzsy(strZzad).zzcwz().zzv(intent);
        zzble();
        return 2;
    }

    public void zzac(Intent intent) {
        String strZzad = zzad(intent);
        zzd zzdVarZzsy = zzsy(strZzad);
        String stringExtra = intent.getStringExtra("CMD");
        if (this.baC) {
            String strValueOf = String.valueOf(intent.getExtras());
            Log.d("FirebaseInstanceId", new StringBuilder(String.valueOf(strZzad).length() + 18 + String.valueOf(stringExtra).length() + String.valueOf(strValueOf).length()).append("Service command ").append(strZzad).append(" ").append(stringExtra).append(" ").append(strValueOf).toString());
        }
        if (intent.getStringExtra("unregistered") != null) {
            zzg zzgVarZzcwy = zzdVarZzsy.zzcwy();
            if (strZzad == null) {
                strZzad = "";
            }
            zzgVarZzcwy.zzkj(strZzad);
            zzdVarZzsy.zzcwz().zzv(intent);
            return;
        }
        if ("gcm.googleapis.com/refresh".equals(intent.getStringExtra("from"))) {
            zzdVarZzsy.zzcwy().zzkj(strZzad);
            zza(intent, false);
            return;
        }
        if ("RST".equals(stringExtra)) {
            zzdVarZzsy.zzblx();
            zzdVarZzsy.zzcwy().zzkj(strZzad);
            zza(intent, true);
        } else {
            if ("RST_FULL".equals(stringExtra)) {
                if (zzdVarZzsy.zzcwy().isEmpty()) {
                    return;
                }
                zzdVarZzsy.zzblx();
                zzdVarZzsy.zzcwy().zzbmd();
                zza(intent, true);
                return;
            }
            if ("SYNC".equals(stringExtra)) {
                zzdVarZzsy.zzcwy().zzkj(strZzad);
                zza(intent, false);
            } else if ("PING".equals(stringExtra)) {
                zza(zzdVarZzsy.zzcwz(), intent.getExtras());
            }
        }
    }

    @Override // com.google.firebase.iid.zzb
    public void zzm(Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            action = "";
        }
        switch (action) {
            case "ACTION_TOKEN_REFRESH_RETRY":
                zza(intent, false);
                break;
            default:
                zzac(intent);
                break;
        }
    }
}
