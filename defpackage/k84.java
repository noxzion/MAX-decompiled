package defpackage;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException;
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
public final class k84 extends eh0 implements ul6 {
    public final u1b A0;
    public xz3 B0;
    public HttpURLConnection C0;
    public InputStream D0;
    public boolean E0;
    public int F0;
    public long G0;
    public long H0;
    public final boolean X;
    public final int Y;
    public final int Z;
    public final String w0;
    public final afc x0;
    public final afc y0;
    public final boolean z0;

    public k84(String str, int i, int i2, afc afcVar) {
        super(true);
        this.w0 = str;
        this.Y = i;
        this.Z = i2;
        this.X = false;
        this.x0 = afcVar;
        this.A0 = null;
        this.y0 = new afc(20);
        this.z0 = false;
    }

    public static void l(HttpURLConnection httpURLConnection, long j) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i;
        if (httpURLConnection == null || (i = mze.a) < 19 || i > 20) {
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

    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f4  */
    @Override // defpackage.oz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long N(defpackage.xz3 r20) throws java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k84.N(xz3):long");
    }

    @Override // defpackage.oz3
    public final Map a() {
        HttpURLConnection httpURLConnection = this.C0;
        if (httpURLConnection == null) {
            return j8c.w0;
        }
        return new j84(0, httpURLConnection.getHeaderFields());
    }

    @Override // defpackage.oz3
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
                    xz3 xz3Var = this.B0;
                    int i = mze.a;
                    throw new HttpDataSource$HttpDataSourceException(e, xz3Var, 2000, 3);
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
                oyb.b("Unexpected error while disconnecting", e);
            }
            this.C0 = null;
        }
    }

    @Override // defpackage.oz3
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.C0;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    public final URL h(URL url, String str, xz3 xz3Var) throws HttpDataSource$HttpDataSourceException {
        if (str == null) {
            throw new HttpDataSource$HttpDataSourceException("Null location redirect", xz3Var, 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !HttpHost.DEFAULT_SCHEME_NAME.equals(protocol)) {
                String strValueOf = String.valueOf(protocol);
                throw new HttpDataSource$HttpDataSourceException(strValueOf.length() != 0 ? "Unsupported protocol redirect: ".concat(strValueOf) : new String("Unsupported protocol redirect: "), xz3Var, 2001);
            }
            if (this.X || protocol.equals(url.getProtocol())) {
                return url2;
            }
            String protocol2 = url.getProtocol();
            StringBuilder sb = new StringBuilder(protocol.length() + me4.e(41, protocol2));
            sb.append("Disallowed cross-protocol redirect (");
            sb.append(protocol2);
            sb.append(" to ");
            sb.append(protocol);
            sb.append(")");
            throw new HttpDataSource$HttpDataSourceException(sb.toString(), xz3Var, 2001);
        } catch (MalformedURLException e) {
            throw new HttpDataSource$HttpDataSourceException(e, xz3Var, 2001, 1);
        }
    }

    public final HttpURLConnection j(xz3 xz3Var) throws IOException {
        HttpURLConnection httpURLConnectionK;
        k84 k84Var;
        URL urlH;
        URL url = new URL(xz3Var.a.toString());
        int i = 0;
        boolean z = (xz3Var.i & 1) == 1;
        boolean z2 = this.X;
        boolean z3 = this.z0;
        int i2 = xz3Var.c;
        byte[] bArr = xz3Var.d;
        long j = xz3Var.f;
        long j2 = xz3Var.g;
        if (!z2 && !z3) {
            return k(url, i2, bArr, j, j2, z, true, xz3Var.e);
        }
        URL url2 = url;
        byte[] bArr2 = bArr;
        int i3 = i2;
        while (true) {
            int i4 = i + 1;
            if (i > 20) {
                throw new HttpDataSource$HttpDataSourceException(new NoRouteToHostException(m4b.h(31, i4, "Too many redirects: ")), xz3Var, 2001, 1);
            }
            int i5 = i3;
            long j3 = j2;
            URL url3 = url2;
            long j4 = j;
            httpURLConnectionK = k(url2, i3, bArr2, j, j2, z, false, xz3Var.e);
            int responseCode = httpURLConnectionK.getResponseCode();
            String headerField = httpURLConnectionK.getHeaderField("Location");
            if ((i5 == 1 || i5 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                k84Var = this;
                i3 = i5;
                httpURLConnectionK.disconnect();
                urlH = k84Var.h(url3, headerField, xz3Var);
            } else {
                if (i5 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                httpURLConnectionK.disconnect();
                if (z3 && responseCode == 302) {
                    k84Var = this;
                    i3 = i5;
                } else {
                    bArr2 = null;
                    k84Var = this;
                    i3 = 1;
                }
                urlH = k84Var.h(url3, headerField, xz3Var);
            }
            url2 = urlH;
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
        httpURLConnection.setConnectTimeout(this.Y);
        httpURLConnection.setReadTimeout(this.Z);
        HashMap map2 = new HashMap();
        afc afcVar = this.x0;
        if (afcVar != null) {
            map2.putAll(afcVar.y());
        }
        map2.putAll(this.y0.y());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = xm6.a;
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
        String str2 = this.w0;
        if (str2 != null) {
            httpURLConnection.setRequestProperty(HTTP.USER_AGENT, str2);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : HTTP.IDENTITY_CODING);
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        int i2 = xz3.k;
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

    public final void n(long j, xz3 xz3Var) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int iMin = (int) Math.min(j, 4096);
            InputStream inputStream = this.D0;
            int i = mze.a;
            int i2 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(new InterruptedIOException(), xz3Var, 2000, 1);
            }
            if (i2 == -1) {
                throw new HttpDataSource$HttpDataSourceException(2008);
            }
            j -= i2;
            b(i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0029 A[Catch: IOException -> 0x0034, TRY_LEAVE, TryCatch #0 {IOException -> 0x0034, blocks: (B:4:0x0004, B:6:0x000d, B:9:0x0018, B:10:0x001e, B:13:0x0029), top: B:19:0x0004 }] */
    @Override // defpackage.iz3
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
            int r1 = defpackage.mze.a     // Catch: java.io.IOException -> L34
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
            r7 = move-exception
            xz3 r6 = r6.B0
            int r8 = defpackage.mze.a
            r8 = 2
            com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException r6 = com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException.b(r7, r6, r8)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k84.read(byte[], int, int):int");
    }
}
