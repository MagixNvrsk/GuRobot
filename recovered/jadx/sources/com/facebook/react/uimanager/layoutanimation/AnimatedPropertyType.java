package com.facebook.react.uimanager.layoutanimation;

import com.facebook.react.uimanager.ViewProps;

/* JADX INFO: loaded from: classes.dex */
enum AnimatedPropertyType {
    OPACITY(ViewProps.OPACITY),
    SCALE_X("scaleX"),
    SCALE_Y("scaleY"),
    SCALE_XY("scaleXY");

    private final String mName;

    AnimatedPropertyType(String name) {
        this.mName = name;
    }

    public static AnimatedPropertyType fromString(String name) {
        for (AnimatedPropertyType property : values()) {
            if (property.toString().equalsIgnoreCase(name)) {
                return property;
            }
        }
        throw new IllegalArgumentException("Unsupported animated property : " + name);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mName;
    }
}
