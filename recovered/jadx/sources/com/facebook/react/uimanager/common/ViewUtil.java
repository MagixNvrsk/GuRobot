package com.facebook.react.uimanager.common;

/* JADX INFO: loaded from: classes.dex */
public class ViewUtil {
    public static int getUIManagerType(int reactTag) {
        return reactTag % 2 == 0 ? 2 : 1;
    }
}
