package com.google.android.gms.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class zzapu extends IOException {
    public zzapu(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: aE */
    static zzapu m166aE() {
        return new zzapu("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: aF */
    static zzapu m167aF() {
        return new zzapu("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: aG */
    static zzapu m168aG() {
        return new zzapu("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: aH */
    static zzapu m169aH() {
        return new zzapu("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: aI */
    static zzapu m170aI() {
        return new zzapu("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: aJ */
    static zzapu m171aJ() {
        return new zzapu("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: aK */
    static zzapu m172aK() {
        return new zzapu("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }
}
