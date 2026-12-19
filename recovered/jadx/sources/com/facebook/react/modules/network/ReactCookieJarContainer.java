package com.facebook.react.modules.network;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class ReactCookieJarContainer implements CookieJarContainer {

    @Nullable
    private CookieJar cookieJar = null;

    @Override // com.facebook.react.modules.network.CookieJarContainer
    public void setCookieJar(CookieJar cookieJar) {
        this.cookieJar = cookieJar;
    }

    @Override // com.facebook.react.modules.network.CookieJarContainer
    public void removeCookieJar() {
        this.cookieJar = null;
    }

    @Override // okhttp3.CookieJar
    public void saveFromResponse(HttpUrl url, List<Cookie> cookies) {
        if (this.cookieJar != null) {
            this.cookieJar.saveFromResponse(url, cookies);
        }
    }

    @Override // okhttp3.CookieJar
    public List<Cookie> loadForRequest(HttpUrl url) {
        if (this.cookieJar != null) {
            List<Cookie> cookies = this.cookieJar.loadForRequest(url);
            ArrayList<Cookie> validatedCookies = new ArrayList<>();
            for (Cookie cookie : cookies) {
                try {
                    Headers.Builder cookieChecker = new Headers.Builder();
                    cookieChecker.add(cookie.name(), cookie.value());
                    validatedCookies.add(cookie);
                } catch (IllegalArgumentException e) {
                }
            }
            return validatedCookies;
        }
        return Collections.emptyList();
    }
}
