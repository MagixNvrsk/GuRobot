package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.support.annotation.WorkerThread;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class zzq extends zzaa {

    @WorkerThread
    interface zza {
        void zza(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map);
    }

    @WorkerThread
    private static class zzb implements Runnable {

        /* JADX INFO: renamed from: aM */
        private final String f951aM;
        private final zza ajD;
        private final Throwable ajE;
        private final byte[] ajF;
        private final Map<String, List<String>> ajG;
        private final int zzblv;

        private zzb(String str, zza zzaVar, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
            com.google.android.gms.common.internal.zzab.zzy(zzaVar);
            this.ajD = zzaVar;
            this.zzblv = i;
            this.ajE = th;
            this.ajF = bArr;
            this.f951aM = str;
            this.ajG = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.ajD.zza(this.f951aM, this.zzblv, this.ajE, this.ajF, this.ajG);
        }
    }

    @WorkerThread
    private class zzc implements Runnable {

        /* JADX INFO: renamed from: aM */
        private final String f952aM;
        private final byte[] ajH;
        private final zza ajI;
        private final Map<String, String> ajJ;
        private final URL zzbij;

        public zzc(String str, URL url, byte[] bArr, Map<String, String> map, zza zzaVar) {
            com.google.android.gms.common.internal.zzab.zzhr(str);
            com.google.android.gms.common.internal.zzab.zzy(url);
            com.google.android.gms.common.internal.zzab.zzy(zzaVar);
            this.zzbij = url;
            this.ajH = bArr;
            this.ajI = zzaVar;
            this.f952aM = str;
            this.ajJ = map;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004c  */
        /* JADX WARN: Code duplicated, block: B:35:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:52:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:54:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            Throwable th;
            Map<String, List<String>> headerFields;
            HttpURLConnection httpURLConnectionZzc;
            OutputStream outputStream;
            Map<String, List<String>> map;
            int i;
            HttpURLConnection httpURLConnection;
            byte[] bArr = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            zzq.this.zzbrs();
            int responseCode = 0;
            try {
                zzq.this.zzet(this.f952aM);
                httpURLConnectionZzc = zzq.this.zzc(this.zzbij);
                try {
                    if (this.ajJ != null) {
                        for (Map.Entry<String, String> entry : this.ajJ.entrySet()) {
                            httpURLConnectionZzc.addRequestProperty(entry.getKey(), entry.getValue());
                        }
                    }
                    if (this.ajH != null) {
                        byte[] bArrZzj = zzq.this.zzbrz().zzj(this.ajH);
                        zzq.this.zzbsd().zzbtc().zzj("Uploading data. size", Integer.valueOf(bArrZzj.length));
                        httpURLConnectionZzc.setDoOutput(true);
                        httpURLConnectionZzc.addRequestProperty("Content-Encoding", "gzip");
                        httpURLConnectionZzc.setFixedLengthStreamingMode(bArrZzj.length);
                        httpURLConnectionZzc.connect();
                        outputStream = httpURLConnectionZzc.getOutputStream();
                        try {
                            outputStream.write(bArrZzj);
                            outputStream.close();
                        } catch (IOException e) {
                            e = e;
                            map = null;
                            i = 0;
                            httpURLConnection = httpURLConnectionZzc;
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e2) {
                                    zzq.this.zzbsd().zzbsv().zzj("Error closing HTTP compressed POST connection output stream", e2);
                                }
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            zzq.this.zzrp();
                            zzq.this.zzbsc().zzm(new zzb(this.f952aM, this.ajI, i, e, bArr, map));
                        } catch (Throwable th2) {
                            th = th2;
                            headerFields = null;
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e3) {
                                    zzq.this.zzbsd().zzbsv().zzj("Error closing HTTP compressed POST connection output stream", e3);
                                }
                            }
                            if (httpURLConnectionZzc != null) {
                                httpURLConnectionZzc.disconnect();
                            }
                            zzq.this.zzrp();
                            zzq.this.zzbsc().zzm(new zzb(this.f952aM, this.ajI, responseCode, objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, headerFields));
                            throw th;
                        }
                    }
                    responseCode = httpURLConnectionZzc.getResponseCode();
                    headerFields = httpURLConnectionZzc.getHeaderFields();
                    try {
                        byte[] bArrZzc = zzq.this.zzc(httpURLConnectionZzc);
                        if (httpURLConnectionZzc != null) {
                            httpURLConnectionZzc.disconnect();
                        }
                        zzq.this.zzrp();
                        zzq.this.zzbsc().zzm(new zzb(this.f952aM, this.ajI, responseCode, objArr2 == true ? 1 : 0, bArrZzc, headerFields));
                    } catch (IOException e4) {
                        e = e4;
                        map = headerFields;
                        i = responseCode;
                        outputStream = null;
                        httpURLConnection = httpURLConnectionZzc;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        zzq.this.zzrp();
                        zzq.this.zzbsc().zzm(new zzb(this.f952aM, this.ajI, i, e, bArr, map));
                    } catch (Throwable th3) {
                        th = th3;
                        outputStream = null;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnectionZzc != null) {
                            httpURLConnectionZzc.disconnect();
                        }
                        zzq.this.zzrp();
                        zzq.this.zzbsc().zzm(new zzb(this.f952aM, this.ajI, responseCode, objArr5 == true ? 1 : 0, objArr4 == true ? 1 : 0, headerFields));
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                    map = null;
                    i = responseCode;
                    outputStream = null;
                    httpURLConnection = httpURLConnectionZzc;
                } catch (Throwable th4) {
                    th = th4;
                    headerFields = null;
                    outputStream = null;
                }
            } catch (IOException e6) {
                e = e6;
                map = null;
                i = 0;
                outputStream = null;
                httpURLConnection = null;
            } catch (Throwable th5) {
                th = th5;
                headerFields = null;
                httpURLConnectionZzc = null;
                outputStream = null;
            }
        }
    }

    public zzq(zzx zzxVar) {
        super(zzxVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public byte[] zzc(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            inputStream = httpURLConnection.getInputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            return byteArrayOutputStream.toByteArray();
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @WorkerThread
    public void zza(String str, URL url, Map<String, String> map, zza zzaVar) {
        zzwu();
        zzzg();
        com.google.android.gms.common.internal.zzab.zzy(url);
        com.google.android.gms.common.internal.zzab.zzy(zzaVar);
        zzbsc().zzn(new zzc(str, url, null, map, zzaVar));
    }

    @WorkerThread
    public void zza(String str, URL url, byte[] bArr, Map<String, String> map, zza zzaVar) {
        zzwu();
        zzzg();
        com.google.android.gms.common.internal.zzab.zzy(url);
        com.google.android.gms.common.internal.zzab.zzy(bArr);
        com.google.android.gms.common.internal.zzab.zzy(zzaVar);
        zzbsc().zzn(new zzc(str, url, bArr, map, zzaVar));
    }

    public boolean zzadj() {
        NetworkInfo activeNetworkInfo;
        zzzg();
        try {
            activeNetworkInfo = ((ConnectivityManager) getContext().getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (SecurityException e) {
            activeNetworkInfo = null;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ void zzbrs() {
        super.zzbrs();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ com.google.android.gms.measurement.internal.zzc zzbrt() {
        return super.zzbrt();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzac zzbru() {
        return super.zzbru();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzn zzbrv() {
        return super.zzbrv();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzg zzbrw() {
        return super.zzbrw();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzad zzbrx() {
        return super.zzbrx();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zze zzbry() {
        return super.zzbry();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzal zzbrz() {
        return super.zzbrz();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzv zzbsa() {
        return super.zzbsa();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzaf zzbsb() {
        return super.zzbsb();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzw zzbsc() {
        return super.zzbsc();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzp zzbsd() {
        return super.zzbsd();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzt zzbse() {
        return super.zzbse();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ zzd zzbsf() {
        return super.zzbsf();
    }

    @WorkerThread
    protected HttpURLConnection zzc(URL url) throws IOException {
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
            throw new IOException("Failed to obtain HTTP connection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setDefaultUseCaches(false);
        httpURLConnection.setConnectTimeout((int) zzbsf().zzbrb());
        httpURLConnection.setReadTimeout((int) zzbsf().zzbrc());
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setDoInput(true);
        return httpURLConnection;
    }

    protected void zzet(String str) {
    }

    protected void zzrp() {
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ void zzwu() {
        super.zzwu();
    }

    @Override // com.google.android.gms.measurement.internal.zzaa
    protected void zzwv() {
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ void zzyv() {
        super.zzyv();
    }

    @Override // com.google.android.gms.measurement.internal.zzz
    public /* bridge */ /* synthetic */ com.google.android.gms.common.util.zze zzyw() {
        return super.zzyw();
    }
}
