package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.zzab;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class zzk {

    /* JADX INFO: renamed from: ep */
    private static final Lock f157ep = new ReentrantLock();

    /* JADX INFO: renamed from: eq */
    private static zzk f158eq;

    /* JADX INFO: renamed from: er */
    private final Lock f159er = new ReentrantLock();

    /* JADX INFO: renamed from: es */
    private final SharedPreferences f160es;

    zzk(Context context) {
        this.f160es = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static zzk zzbc(Context context) {
        zzab.zzy(context);
        f157ep.lock();
        try {
            if (f158eq == null) {
                f158eq = new zzk(context.getApplicationContext());
            }
            return f158eq;
        } finally {
            f157ep.unlock();
        }
    }

    private String zzy(String str, String str2) {
        String strValueOf = String.valueOf(":");
        return new StringBuilder(String.valueOf(str).length() + 0 + String.valueOf(strValueOf).length() + String.valueOf(str2).length()).append(str).append(strValueOf).append(str2).toString();
    }

    void zza(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        zzab.zzy(googleSignInAccount);
        zzab.zzy(googleSignInOptions);
        String strZzafm = googleSignInAccount.zzafm();
        zzx(zzy("googleSignInAccount", strZzafm), googleSignInAccount.zzafo());
        zzx(zzy("googleSignInOptions", strZzafm), googleSignInOptions.zzafn());
    }

    public GoogleSignInAccount zzagj() {
        return zzfs(zzfu("defaultGoogleSignInAccount"));
    }

    public GoogleSignInOptions zzagk() {
        return zzft(zzfu("defaultGoogleSignInAccount"));
    }

    public void zzagl() {
        String strZzfu = zzfu("defaultGoogleSignInAccount");
        zzfw("defaultGoogleSignInAccount");
        zzfv(strZzfu);
    }

    public void zzb(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        zzab.zzy(googleSignInAccount);
        zzab.zzy(googleSignInOptions);
        zzx("defaultGoogleSignInAccount", googleSignInAccount.zzafm());
        zza(googleSignInAccount, googleSignInOptions);
    }

    GoogleSignInAccount zzfs(String str) {
        String strZzfu;
        if (TextUtils.isEmpty(str) || (strZzfu = zzfu(zzy("googleSignInAccount", str))) == null) {
            return null;
        }
        try {
            return GoogleSignInAccount.zzfo(strZzfu);
        } catch (JSONException e) {
            return null;
        }
    }

    GoogleSignInOptions zzft(String str) {
        String strZzfu;
        if (TextUtils.isEmpty(str) || (strZzfu = zzfu(zzy("googleSignInOptions", str))) == null) {
            return null;
        }
        try {
            return GoogleSignInOptions.zzfq(strZzfu);
        } catch (JSONException e) {
            return null;
        }
    }

    protected String zzfu(String str) {
        this.f159er.lock();
        try {
            return this.f160es.getString(str, null);
        } finally {
            this.f159er.unlock();
        }
    }

    void zzfv(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        zzfw(zzy("googleSignInAccount", str));
        zzfw(zzy("googleSignInOptions", str));
    }

    protected void zzfw(String str) {
        this.f159er.lock();
        try {
            this.f160es.edit().remove(str).apply();
        } finally {
            this.f159er.unlock();
        }
    }

    protected void zzx(String str, String str2) {
        this.f159er.lock();
        try {
            this.f160es.edit().putString(str, str2).apply();
        } finally {
            this.f159er.unlock();
        }
    }
}
