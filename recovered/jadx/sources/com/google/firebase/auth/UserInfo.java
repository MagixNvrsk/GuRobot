package com.google.firebase.auth;

import android.net.Uri;
import android.support.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface UserInfo {
    @Nullable
    String getDisplayName();

    @Nullable
    String getEmail();

    @Nullable
    Uri getPhotoUrl();

    String getProviderId();

    String getUid();
}
