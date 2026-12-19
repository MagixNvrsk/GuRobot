package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.support.annotation.Keep;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.support.v4.util.ArrayMap;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import java.io.IOException;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstanceId {
    private static Map<String, FirebaseInstanceId> aap = new ArrayMap();
    private static zze bat;
    private final FirebaseApp bau;
    private final zzd bav;
    private final String baw = zzcws();

    private FirebaseInstanceId(FirebaseApp firebaseApp, zzd zzdVar) {
        this.bau = firebaseApp;
        this.bav = zzdVar;
        if (this.baw == null) {
            throw new IllegalStateException("IID failing to initialize, FirebaseApp is missing project ID");
        }
        FirebaseInstanceIdService.zza(this.bau.getApplicationContext(), this);
    }

    public static FirebaseInstanceId getInstance() {
        return getInstance(FirebaseApp.getInstance());
    }

    @Keep
    public static synchronized FirebaseInstanceId getInstance(@NonNull FirebaseApp firebaseApp) {
        FirebaseInstanceId firebaseInstanceId;
        firebaseInstanceId = aap.get(firebaseApp.getOptions().getApplicationId());
        if (firebaseInstanceId == null) {
            zzd zzdVarZzb = zzd.zzb(firebaseApp.getApplicationContext(), null);
            if (bat == null) {
                bat = new zze(zzdVarZzb.zzcwy());
            }
            firebaseInstanceId = new FirebaseInstanceId(firebaseApp, zzdVarZzb);
            aap.put(firebaseApp.getOptions().getApplicationId(), firebaseInstanceId);
        }
        return firebaseInstanceId;
    }

    static String zza(KeyPair keyPair) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(keyPair.getPublic().getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException e) {
            Log.w("FirebaseInstanceId", "Unexpected error, device missing required alghorithms");
            return null;
        }
    }

    static void zza(Context context, zzg zzgVar) {
        zzgVar.zzbmd();
        Intent intent = new Intent();
        intent.putExtra("CMD", "RST");
        context.sendBroadcast(FirebaseInstanceIdInternalReceiver.zzh(context, intent));
    }

    static int zzdf(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            String strValueOf = String.valueOf(e);
            Log.w("FirebaseInstanceId", new StringBuilder(String.valueOf(strValueOf).length() + 38).append("Never happens: can't find own package ").append(strValueOf).toString());
            return 0;
        }
    }

    static String zzdg(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            String strValueOf = String.valueOf(e);
            Log.w("FirebaseInstanceId", new StringBuilder(String.valueOf(strValueOf).length() + 38).append("Never happens: can't find own package ").append(strValueOf).toString());
            return null;
        }
    }

    static void zzdh(Context context) {
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.putExtra("CMD", "SYNC");
        context.sendBroadcast(FirebaseInstanceIdInternalReceiver.zzh(context, intent));
    }

    static String zzem(Context context) {
        return getInstance().bau.getOptions().getApplicationId();
    }

    static String zzu(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    public void deleteInstanceId() throws IOException {
        this.bav.zzb("*", "*", null);
        this.bav.zzblx();
    }

    @WorkerThread
    public void deleteToken(String str, String str2) throws IOException {
        this.bav.zzb(str, str2, null);
    }

    public long getCreationTime() {
        return this.bav.getCreationTime();
    }

    public String getId() {
        return zza(this.bav.zzblw());
    }

    @Nullable
    public String getToken() {
        String strZzcwt = zzcwt();
        if (strZzcwt == null) {
            FirebaseInstanceIdService.zzen(this.bau.getApplicationContext());
        }
        return strZzcwt;
    }

    @WorkerThread
    public String getToken(String str, String str2) throws IOException {
        return this.bav.getToken(str, str2, null);
    }

    String zzcws() {
        String gcmSenderId = this.bau.getOptions().getGcmSenderId();
        if (gcmSenderId != null) {
            return gcmSenderId;
        }
        String applicationId = this.bau.getOptions().getApplicationId();
        if (!applicationId.startsWith("1:")) {
            return applicationId;
        }
        String[] strArrSplit = applicationId.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    @Nullable
    String zzcwt() {
        return this.bav.zzcwy().zzi("", this.baw, "*");
    }

    String zzcwu() throws IOException {
        return getToken(this.baw, "*");
    }

    zze zzcwv() {
        return bat;
    }

    public void zzsv(String str) {
        bat.zzsv(str);
        FirebaseInstanceIdService.zzen(this.bau.getApplicationContext());
    }

    void zzsw(String str) throws IOException {
        if (getToken() == null) {
            throw new IOException("token not available");
        }
        Bundle bundle = new Bundle();
        String strValueOf = String.valueOf("/topics/");
        String strValueOf2 = String.valueOf(str);
        bundle.putString("gcm.topic", strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
        zzd zzdVar = this.bav;
        String token = getToken();
        String strValueOf3 = String.valueOf("/topics/");
        String strValueOf4 = String.valueOf(str);
        zzdVar.getToken(token, strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3), bundle);
    }

    void zzsx(String str) throws IOException {
        if (getToken() == null) {
            throw new IOException("token not available");
        }
        Bundle bundle = new Bundle();
        String strValueOf = String.valueOf("/topics/");
        String strValueOf2 = String.valueOf(str);
        bundle.putString("gcm.topic", strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
        zzd zzdVar = this.bav;
        String token = getToken();
        String strValueOf3 = String.valueOf("/topics/");
        String strValueOf4 = String.valueOf(str);
        zzdVar.zzb(token, strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3), bundle);
    }
}
