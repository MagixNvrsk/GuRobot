package com.google.android.gms.internal;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* JADX INFO: loaded from: classes.dex */
public final class zzana {
    public zzamv zza(Reader reader) throws zzane, zzamw {
        try {
            zzaom zzaomVar = new zzaom(reader);
            zzamv zzamvVarZzh = zzh(zzaomVar);
            if (zzamvVarZzh.zzczj() || zzaomVar.mo117b() == zzaon.END_DOCUMENT) {
                return zzamvVarZzh;
            }
            throw new zzane("Did not consume the entire document.");
        } catch (zzaop e) {
            throw new zzane(e);
        } catch (IOException e2) {
            throw new zzamw(e2);
        } catch (NumberFormatException e3) {
            throw new zzane(e3);
        }
    }

    public zzamv zzh(zzaom zzaomVar) throws zzane, zzamw {
        boolean zIsLenient = zzaomVar.isLenient();
        zzaomVar.setLenient(true);
        try {
            try {
                zzamv zzamvVarZzh = zzanw.zzh(zzaomVar);
                zzaomVar.setLenient(zIsLenient);
                return zzamvVarZzh;
            } catch (OutOfMemoryError e) {
                String strValueOf = String.valueOf(zzaomVar);
                throw new zzamz(new StringBuilder(String.valueOf(strValueOf).length() + 36).append("Failed parsing JSON source: ").append(strValueOf).append(" to Json").toString(), e);
            } catch (StackOverflowError e2) {
                String strValueOf2 = String.valueOf(zzaomVar);
                throw new zzamz(new StringBuilder(String.valueOf(strValueOf2).length() + 36).append("Failed parsing JSON source: ").append(strValueOf2).append(" to Json").toString(), e2);
            }
        } catch (Throwable th) {
            zzaomVar.setLenient(zIsLenient);
            throw th;
        }
    }

    public zzamv zztp(String str) throws zzane {
        return zza(new StringReader(str));
    }
}
