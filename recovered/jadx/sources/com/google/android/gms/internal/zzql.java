package com.google.android.gms.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.v4.util.ArrayMap;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(11)
public final class zzql extends Fragment implements zzqk {

    /* JADX INFO: renamed from: vn */
    private static WeakHashMap<Activity, WeakReference<zzql>> f842vn = new WeakHashMap<>();

    /* JADX INFO: renamed from: vp */
    private Bundle f844vp;

    /* JADX INFO: renamed from: vo */
    private Map<String, zzqj> f843vo = new ArrayMap();
    private int zzblv = 0;

    private void zzb(final String str, @NonNull final zzqj zzqjVar) {
        if (this.zzblv > 0) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.android.gms.internal.zzql.1
                @Override // java.lang.Runnable
                public void run() {
                    if (zzql.this.zzblv >= 1) {
                        zzqjVar.onCreate(zzql.this.f844vp != null ? zzql.this.f844vp.getBundle(str) : null);
                    }
                    if (zzql.this.zzblv >= 2) {
                        zzqjVar.onStart();
                    }
                    if (zzql.this.zzblv >= 3) {
                        zzqjVar.onStop();
                    }
                }
            });
        }
    }

    public static zzql zzt(Activity activity) {
        zzql zzqlVar;
        WeakReference<zzql> weakReference = f842vn.get(activity);
        if (weakReference == null || (zzqlVar = weakReference.get()) == null) {
            try {
                zzqlVar = (zzql) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (zzqlVar == null || zzqlVar.isRemoving()) {
                    zzqlVar = new zzql();
                    activity.getFragmentManager().beginTransaction().add(zzqlVar, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                f842vn.put(activity, new WeakReference<>(zzqlVar));
            } catch (ClassCastException e) {
                throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
            }
        }
        return zzqlVar;
    }

    @Override // android.app.Fragment
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator<zzqj> it = this.f843vo.values().iterator();
        while (it.hasNext()) {
            it.next().dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator<zzqj> it = this.f843vo.values().iterator();
        while (it.hasNext()) {
            it.next().onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.zzblv = 1;
        this.f844vp = bundle;
        for (Map.Entry<String, zzqj> entry : this.f843vo.entrySet()) {
            entry.getValue().onCreate(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry<String, zzqj> entry : this.f843vo.entrySet()) {
            Bundle bundle2 = new Bundle();
            entry.getValue().onSaveInstanceState(bundle2);
            bundle.putBundle(entry.getKey(), bundle2);
        }
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStop();
        this.zzblv = 2;
        Iterator<zzqj> it = this.f843vo.values().iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.zzblv = 3;
        Iterator<zzqj> it = this.f843vo.values().iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }

    @Override // com.google.android.gms.internal.zzqk
    public <T extends zzqj> T zza(String str, Class<T> cls) {
        return cls.cast(this.f843vo.get(str));
    }

    @Override // com.google.android.gms.internal.zzqk
    public void zza(String str, @NonNull zzqj zzqjVar) {
        if (this.f843vo.containsKey(str)) {
            throw new IllegalArgumentException(new StringBuilder(String.valueOf(str).length() + 59).append("LifecycleCallback with tag ").append(str).append(" already added to this fragment.").toString());
        }
        this.f843vo.put(str, zzqjVar);
        zzb(str, zzqjVar);
    }

    @Override // com.google.android.gms.internal.zzqk
    public Activity zzaqt() {
        return getActivity();
    }
}
