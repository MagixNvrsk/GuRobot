package com.facebook.react.uimanager;

/* JADX INFO: loaded from: classes.dex */
public class ReactRootViewTagGenerator {
    private static final int ROOT_VIEW_TAG_INCREMENT = 10;
    private static int sNextRootViewTag = 1;

    public static synchronized int getNextRootViewTag() {
        int tag;
        tag = sNextRootViewTag;
        sNextRootViewTag += 10;
        return tag;
    }
}
