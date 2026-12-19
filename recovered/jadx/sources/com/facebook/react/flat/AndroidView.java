package com.facebook.react.flat;

/* JADX INFO: loaded from: classes.dex */
interface AndroidView {
    float getPadding(int i);

    boolean isPaddingChanged();

    boolean needsCustomLayoutForChildren();

    void resetPaddingChanged();
}
