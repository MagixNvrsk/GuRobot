package com.facebook.debug.debugoverlay.model;

import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public class DebugOverlayTag {
    public final int color;
    public final String description;
    public final String name;

    public DebugOverlayTag(String name, String description, int color) {
        this.name = name;
        this.description = description;
        this.color = color;
    }
}
