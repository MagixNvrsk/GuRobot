package com.learnium.RNDeviceInfo;

/* JADX INFO: loaded from: classes.dex */
public enum DeviceType {
    HANDSET("Handset"),
    TABLET("Tablet"),
    TV("Tv"),
    UNKNOWN("Unknown");

    private final String value;

    DeviceType(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }
}
