package com.facebook.react.animation;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public interface AnimationPropertyUpdater {
    void onFinish(View view);

    void onUpdate(View view, float f);

    void prepare(View view);
}
