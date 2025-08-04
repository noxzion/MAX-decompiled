package defpackage;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.datasource.HttpDataSource$HttpDataSourceException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.http.HttpHost;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.protocol.HTTP;

/* loaded from: classes.dex */
public final class l84 extends fh0 {
    public final u1b A0;
    public final boolean B0;
    public HttpURLConnection C0;
    public InputStream D0;
    public boolean E0;
    public int F0;
    public long G0;
    public long H0;
    public final boolean X;
    public final boolean Y;
    public final int Z;
    public final int w0;
    public final String x0;
    public final otf y0;
    public final otf z0;

    public l84(String str, int i, int i2, boolean z, otf otfVar) {
        super(true);
        this.x0 = str;
        this.Z = i;
        this.w0 = i2;
        this.X = z;
        this.Y = false;
        this.y0 = otfVar;
        this.A0 = null;
        this.z0 = new otf(19);
        this.B0 = false;
    }

    public static void l(HttpURLConnection httpURLConnection, long j) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (httpURLConnection == null || oze.a > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j <= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Class<? super Object> superclass = inputStream.getClass().getSuperclass();
                superclass.getClass();
                Method declaredMethod = superclass.getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0195  */
    @Override // defpackage.qz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long G(defpackage.yz3 r23) throws java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l84.G(yz3):long");
    }

    @Override // defpackage.qz3
    public final Map a() {
        HttpURLConnection httpURLConnection = this.C0;
        if (httpURLConnection == null) {
            return j8c.w0;
        }
        return new j84(1, httpURLConnection.getHeaderFields());
    }

    @Override // defpackage.qz3
    public final void close() {
        try {
            InputStream inputStream = this.D0;
            if (inputStream != null) {
                long j = this.G0;
                long j2 = -1;
                if (j != -1) {
                    j2 = j - this.H0;
                }
                l(this.C0, j2);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    int i = oze.a;
                    throw new HttpDataSource$HttpDataSourceException(2000, 3, e);
                }
            }
        } finally {
            this.D0 = null;
            f();
            if (this.E0) {
                this.E0 = false;
                c();
            }
        }
    }

    public final void f() {
        HttpURLConnection httpURLConnection = this.C0;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                ez3.B("Unexpected error while disconnecting", e);
            }
            this.C0 = null;
        }
    }

    @Override // defpackage.qz3
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.C0;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final URL h(URL url, String str) throws HttpDataSource$HttpDataSourceException {
        if (str == null) {
            throw new HttpDataSource$HttpDataSourceException("Null location redirect", 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !HttpHost.DEFAULT_SCHEME_NAME.equals(protocol)) {
                throw new HttpDataSource$HttpDataSourceException(rf0.h("Unsupported protocol redirect: ", protocol), 2001);
            }
            if (this.X || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.Y) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e) {
                    throw new HttpDataSource$HttpDataSourceException(2001, 1, e);
                }
            }
            throw new HttpDataSource$HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", 2001);
        } catch (MalformedURLException e2) {
            throw new HttpDataSource$HttpDataSourceException(2001, 1, e2);
        }
    }

    public final HttpURLConnection j(yz3 yz3Var) throws IOException {
        HttpURLConnection httpURLConnectionK;
        yz3 yz3Var2 = yz3Var;
        URL url = new URL(yz3Var2.a.toString());
        int i = 0;
        boolean z = (yz3Var2.i & 1) == 1;
        boolean z2 = this.X;
        boolean z3 = this.B0;
        int i2 = yz3Var2.c;
        byte[] bArr = yz3Var2.d;
        long j = yz3Var2.f;
        long j2 = yz3Var2.g;
        if (!z2 && !this.Y && !z3) {
            return k(url, i2, bArr, j, j2, z, true, yz3Var2.e);
        }
        URL urlH = url;
        byte[] bArr2 = bArr;
        int i3 = i2;
        while (true) {
            int i4 = i + 1;
            if (i > 20) {
                throw new HttpDataSource$HttpDataSourceException(2001, 1, new NoRouteToHostException(wn6.h(i4, "Too many redirects: ")));
            }
            Map map = yz3Var2.e;
            int i5 = i3;
            long j3 = j2;
            URL url2 = urlH;
            long j4 = j;
            httpURLConnectionK = k(urlH, i3, bArr2, j, j2, z, false, map);
            int responseCode = httpURLConnectionK.getResponseCode();
            String headerField = httpURLConnectionK.getHeaderField("Location");
            if ((i5 == 1 || i5 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionK.disconnect();
                urlH = h(url2, headerField);
                i3 = i5;
            } else {
                if (i5 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                httpURLConnectionK.disconnect();
                if (z3 && responseCode == 302) {
                    i3 = i5;
                } else {
                    bArr2 = null;
                    i3 = 1;
                }
                urlH = h(url2, headerField);
            }
            yz3Var2 = yz3Var;
            i = i4;
            j2 = j3;
            j = j4;
        }
        return httpURLConnectionK;
    }

    public final HttpURLConnection k(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) throws IOException {
        String string;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.Z);
        httpURLConnection.setReadTimeout(this.w0);
        HashMap map2 = new HashMap();
        otf otfVar = this.y0;
        if (otfVar != null) {
            map2.putAll(otfVar.I());
        }
        map2.putAll(this.z0.I());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = ym6.a;
        if (j == 0 && j2 == -1) {
            string = null;
        } else {
            StringBuilder sbK = hr1.k(j, "bytes=", "-");
            if (j2 != -1) {
                sbK.append((j + j2) - 1);
            }
            string = sbK.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty("Range", string);
        }
        String str2 = this.x0;
        if (str2 != null) {
            httpURLConnection.setRequestProperty(HTTP.USER_AGENT, str2);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : HTTP.IDENTITY_CODING);
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        int i2 = yz3.k;
        if (i == 1) {
            str = HttpGet.METHOD_NAME;
        } else if (i == 2) {
            str = HttpPost.METHOD_NAME;
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            str = HttpHead.METHOD_NAME;
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr != null) {
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpURLConnection.connect();
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    public final void n(long j) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int iMin = (int) Math.min(j, 4096);
            InputStream inputStream = this.D0;
            int i = oze.a;
            int i2 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(2000, 1, new InterruptedIOException());
            }
            if (i2 == -1) {
                throw new HttpDataSource$HttpDataSourceException();
            }
            j -= i2;
            b(i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[Catch: IOException -> 0x0034, TRY_LEAVE, TryCatch #0 {IOException -> 0x0034, blocks: (B:4:0x0004, B:6:0x000d, B:9:0x0018, B:10:0x001e, B:13:0x0029), top: B:19:0x0004 }] */
    @Override // defpackage.jz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int read(byte[] r7, int r8, int r9) throws java.io.IOException {
        /*
            r6 = this;
            if (r9 != 0) goto L4
            r6 = 0
            goto L33
        L4:
            long r0 = r6.G0     // Catch: java.io.IOException -> L34
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = -1
            if (r2 == 0) goto L1e
            long r4 = r6.H0     // Catch: java.io.IOException -> L34
            long r0 = r0 - r4
            r4 = 0
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 != 0) goto L18
        L16:
            r6 = r3
            goto L33
        L18:
            long r4 = (long) r9     // Catch: java.io.IOException -> L34
            long r0 = java.lang.Math.min(r4, r0)     // Catch: java.io.IOException -> L34
            int r9 = (int) r0     // Catch: java.io.IOException -> L34
        L1e:
            java.io.InputStream r0 = r6.D0     // Catch: java.io.IOException -> L34
            int r1 = defpackage.oze.a     // Catch: java.io.IOException -> L34
            int r7 = r0.read(r7, r8, r9)     // Catch: java.io.IOException -> L34
            if (r7 != r3) goto L29
            goto L16
        L29:
            long r8 = r6.H0     // Catch: java.io.IOException -> L34
            long r0 = (long) r7     // Catch: java.io.IOException -> L34
            long r8 = r8 + r0
            r6.H0 = r8     // Catch: java.io.IOException -> L34
            r6.b(r7)     // Catch: java.io.IOException -> L34
            r6 = r7
        L33:
            return r6
        L34:
            r6 = move-exception
            int r7 = defpackage.oze.a
            r7 = 2
            androidx.media3.datasource.HttpDataSource$HttpDataSourceException r6 = androidx.media3.datasource.HttpDataSource$HttpDataSourceException.b(r7, r6)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l84.read(byte[], int, int):int");
    }
}
