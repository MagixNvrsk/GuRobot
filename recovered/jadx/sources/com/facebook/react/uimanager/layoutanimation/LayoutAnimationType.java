package com.facebook.react.uimanager.layoutanimation;

/* JADX INFO: loaded from: classes.dex */
enum LayoutAnimationType {
    CREATE("create"),
    UPDATE("update"),
    DELETE("delete");

    private final String mName;

    LayoutAnimationType(String name) {
        this.mName = name;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mName;
    }
}
