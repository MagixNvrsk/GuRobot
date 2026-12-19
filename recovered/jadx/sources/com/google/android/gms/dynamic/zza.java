package com.google.android.gms.dynamic;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.dynamic.LifecycleDelegate;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public abstract class zza<T extends LifecycleDelegate> {

    /* JADX INFO: renamed from: Ks */
    private T f559Ks;

    /* JADX INFO: renamed from: Kt */
    private Bundle f560Kt;

    /* JADX INFO: renamed from: Ku */
    private LinkedList<InterfaceC1054zza> f561Ku;

    /* JADX INFO: renamed from: Kv */
    private final zzf<T> f562Kv = (zzf<T>) new zzf<T>() { // from class: com.google.android.gms.dynamic.zza.1
        @Override // com.google.android.gms.dynamic.zzf
        public void zza(T t) {
            zza.this.f559Ks = t;
            Iterator it = zza.this.f561Ku.iterator();
            while (it.hasNext()) {
                ((InterfaceC1054zza) it.next()).zzb(zza.this.f559Ks);
            }
            zza.this.f561Ku.clear();
            zza.this.f560Kt = null;
        }
    };

    /* JADX INFO: renamed from: com.google.android.gms.dynamic.zza$zza, reason: collision with other inner class name */
    private interface InterfaceC1054zza {
        int getState();

        void zzb(LifecycleDelegate lifecycleDelegate);
    }

    private void zza(Bundle bundle, InterfaceC1054zza interfaceC1054zza) {
        if (this.f559Ks != null) {
            interfaceC1054zza.zzb(this.f559Ks);
            return;
        }
        if (this.f561Ku == null) {
            this.f561Ku = new LinkedList<>();
        }
        this.f561Ku.add(interfaceC1054zza);
        if (bundle != null) {
            if (this.f560Kt == null) {
                this.f560Kt = (Bundle) bundle.clone();
            } else {
                this.f560Kt.putAll(bundle);
            }
        }
        zza(this.f562Kv);
    }

    public static void zzb(FrameLayout frameLayout) {
        final Context context = frameLayout.getContext();
        final int iIsGooglePlayServicesAvailable = GooglePlayServicesUtil.isGooglePlayServicesAvailable(context);
        String strZzc = com.google.android.gms.common.internal.zzh.zzc(context, iIsGooglePlayServicesAvailable, GooglePlayServicesUtil.zzbv(context));
        String strZzh = com.google.android.gms.common.internal.zzh.zzh(context, iIsGooglePlayServicesAvailable);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strZzc);
        linearLayout.addView(textView);
        if (strZzh != null) {
            Button button = new Button(context);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strZzh);
            linearLayout.addView(button);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.gms.dynamic.zza.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    context.startActivity(GooglePlayServicesUtil.zzfd(iIsGooglePlayServicesAvailable));
                }
            });
        }
    }

    private void zznd(int i) {
        while (!this.f561Ku.isEmpty() && this.f561Ku.getLast().getState() >= i) {
            this.f561Ku.removeLast();
        }
    }

    public void onCreate(final Bundle bundle) {
        zza(bundle, new InterfaceC1054zza() { // from class: com.google.android.gms.dynamic.zza.3
            @Override // com.google.android.gms.dynamic.zza.InterfaceC1054zza
            public int getState() {
                return 1;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC1054zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                zza.this.f559Ks.onCreate(bundle);
            }
        });
    }

    public View onCreateView(final LayoutInflater layoutInflater, final ViewGroup viewGroup, final Bundle bundle) {
        final FrameLayout frameLayout = new FrameLayout(layoutInflater.getContext());
        zza(bundle, new InterfaceC1054zza() { // from class: com.google.android.gms.dynamic.zza.4
            @Override // com.google.android.gms.dynamic.zza.InterfaceC1054zza
            public int getState() {
                return 2;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC1054zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                frameLayout.removeAllViews();
                frameLayout.addView(zza.this.f559Ks.onCreateView(layoutInflater, viewGroup, bundle));
            }
        });
        if (this.f559Ks == null) {
            zza(frameLayout);
        }
        return frameLayout;
    }

    public void onDestroy() {
        if (this.f559Ks != null) {
            this.f559Ks.onDestroy();
        } else {
            zznd(1);
        }
    }

    public void onDestroyView() {
        if (this.f559Ks != null) {
            this.f559Ks.onDestroyView();
        } else {
            zznd(2);
        }
    }

    public void onInflate(final Activity activity, final Bundle bundle, final Bundle bundle2) {
        zza(bundle2, new InterfaceC1054zza() { // from class: com.google.android.gms.dynamic.zza.2
            @Override // com.google.android.gms.dynamic.zza.InterfaceC1054zza
            public int getState() {
                return 0;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC1054zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                zza.this.f559Ks.onInflate(activity, bundle, bundle2);
            }
        });
    }

    public void onLowMemory() {
        if (this.f559Ks != null) {
            this.f559Ks.onLowMemory();
        }
    }

    public void onPause() {
        if (this.f559Ks != null) {
            this.f559Ks.onPause();
        } else {
            zznd(5);
        }
    }

    public void onResume() {
        zza((Bundle) null, new InterfaceC1054zza() { // from class: com.google.android.gms.dynamic.zza.7
            @Override // com.google.android.gms.dynamic.zza.InterfaceC1054zza
            public int getState() {
                return 5;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC1054zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                zza.this.f559Ks.onResume();
            }
        });
    }

    public void onSaveInstanceState(Bundle bundle) {
        if (this.f559Ks != null) {
            this.f559Ks.onSaveInstanceState(bundle);
        } else if (this.f560Kt != null) {
            bundle.putAll(this.f560Kt);
        }
    }

    public void onStart() {
        zza((Bundle) null, new InterfaceC1054zza() { // from class: com.google.android.gms.dynamic.zza.6
            @Override // com.google.android.gms.dynamic.zza.InterfaceC1054zza
            public int getState() {
                return 4;
            }

            @Override // com.google.android.gms.dynamic.zza.InterfaceC1054zza
            public void zzb(LifecycleDelegate lifecycleDelegate) {
                zza.this.f559Ks.onStart();
            }
        });
    }

    public void onStop() {
        if (this.f559Ks != null) {
            this.f559Ks.onStop();
        } else {
            zznd(4);
        }
    }

    protected void zza(FrameLayout frameLayout) {
        zzb(frameLayout);
    }

    protected abstract void zza(zzf<T> zzfVar);

    public T zzbbt() {
        return this.f559Ks;
    }
}
