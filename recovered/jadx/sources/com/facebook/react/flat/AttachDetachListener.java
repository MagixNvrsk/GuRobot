package com.facebook.react.flat;

/* JADX INFO: loaded from: classes.dex */
interface AttachDetachListener {
    public static final AttachDetachListener[] EMPTY_ARRAY = new AttachDetachListener[0];

    void onAttached(FlatViewGroup.InvalidateCallback invalidateCallback);

    void onDetached();
}
