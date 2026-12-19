package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.zzx;
import java.io.File;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class zzg {
    SharedPreferences aaT;
    Context zzagf;

    public zzg(Context context) {
        this(context, "com.google.android.gms.appid");
    }

    public zzg(Context context, String str) {
        this.zzagf = context;
        this.aaT = context.getSharedPreferences(str, 4);
        String strValueOf = String.valueOf(str);
        String strValueOf2 = String.valueOf("-no-backup");
        zzkf(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
    }

    private String zzh(String str, String str2, String str3) {
        String strValueOf = String.valueOf("|T|");
        return new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(strValueOf).length() + String.valueOf(str2).length() + String.valueOf(str3).length()).append(str).append(strValueOf).append(str2).append("|").append(str3).toString();
    }

    private void zzkf(String str) {
        File file = new File(zzx.getNoBackupFilesDir(this.zzagf), str);
        if (file.exists()) {
            return;
        }
        try {
            if (!file.createNewFile() || isEmpty()) {
                return;
            }
            Log.i("InstanceID/Store", "App restored, clearing state");
            FirebaseInstanceId.zza(this.zzagf, this);
        } catch (IOException e) {
            if (Log.isLoggable("InstanceID/Store", 3)) {
                String strValueOf = String.valueOf(e.getMessage());
                Log.d("InstanceID/Store", strValueOf.length() != 0 ? "Error creating file in no backup dir: ".concat(strValueOf) : new String("Error creating file in no backup dir: "));
            }
        }
    }

    synchronized String get(String str) {
        return this.aaT.getString(str, null);
    }

    synchronized String get(String str, String str2) {
        SharedPreferences sharedPreferences;
        String strValueOf;
        sharedPreferences = this.aaT;
        strValueOf = String.valueOf("|S|");
        return sharedPreferences.getString(new StringBuilder(String.valueOf(str).length() + 0 + String.valueOf(strValueOf).length() + String.valueOf(str2).length()).append(str).append(strValueOf).append(str2).toString(), null);
    }

    public boolean isEmpty() {
        return this.aaT.getAll().isEmpty();
    }

    synchronized void zza(SharedPreferences.Editor editor, String str, String str2, String str3) {
        String strValueOf = String.valueOf("|S|");
        editor.putString(new StringBuilder(String.valueOf(str).length() + 0 + String.valueOf(strValueOf).length() + String.valueOf(str2).length()).append(str).append(strValueOf).append(str2).toString(), str3);
    }

    public synchronized void zza(String str, String str2, String str3, String str4, String str5) {
        String strZzh = zzh(str, str2, str3);
        SharedPreferences.Editor editorEdit = this.aaT.edit();
        editorEdit.putString(strZzh, str4);
        editorEdit.putString("appVersion", str5);
        editorEdit.putString("lastToken", Long.toString(System.currentTimeMillis() / 1000));
        editorEdit.commit();
    }

    public synchronized void zzbmd() {
        this.aaT.edit().clear().commit();
    }

    public SharedPreferences zzcxb() {
        return this.aaT;
    }

    synchronized KeyPair zze(String str, long j) {
        KeyPair keyPairZzblv;
        keyPairZzblv = zza.zzblv();
        SharedPreferences.Editor editorEdit = this.aaT.edit();
        zza(editorEdit, str, "|P|", FirebaseInstanceId.zzu(keyPairZzblv.getPublic().getEncoded()));
        zza(editorEdit, str, "|K|", FirebaseInstanceId.zzu(keyPairZzblv.getPrivate().getEncoded()));
        zza(editorEdit, str, "cre", Long.toString(j));
        editorEdit.commit();
        return keyPairZzblv;
    }

    public synchronized String zzi(String str, String str2, String str3) {
        return this.aaT.getString(zzh(str, str2, str3), null);
    }

    public synchronized void zzj(String str, String str2, String str3) {
        String strZzh = zzh(str, str2, str3);
        SharedPreferences.Editor editorEdit = this.aaT.edit();
        editorEdit.remove(strZzh);
        editorEdit.commit();
    }

    public synchronized void zzkg(String str) {
        SharedPreferences.Editor editorEdit = this.aaT.edit();
        for (String str2 : this.aaT.getAll().keySet()) {
            if (str2.startsWith(str)) {
                editorEdit.remove(str2);
            }
        }
        editorEdit.commit();
    }

    public KeyPair zzkh(String str) {
        return zzkk(str);
    }

    void zzki(String str) {
        zzkg(String.valueOf(str).concat("|"));
    }

    public void zzkj(String str) {
        zzkg(String.valueOf(str).concat("|T|"));
    }

    KeyPair zzkk(String str) {
        String str2 = get(str, "|P|");
        String str3 = get(str, "|K|");
        if (str2 == null || str3 == null) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str2, 8);
            byte[] bArrDecode2 = Base64.decode(str3, 8);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            return new KeyPair(keyFactory.generatePublic(new X509EncodedKeySpec(bArrDecode)), keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArrDecode2)));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            String strValueOf = String.valueOf(e);
            Log.w("InstanceID/Store", new StringBuilder(String.valueOf(strValueOf).length() + 19).append("Invalid key stored ").append(strValueOf).toString());
            FirebaseInstanceId.zza(this.zzagf, this);
            return null;
        }
    }
}
