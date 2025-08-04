package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.TrafficStats;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.NoSuchElementException;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.apache.http.protocol.HTTP;

/* loaded from: classes2.dex */
public final class tm6 {
    public final Context a;
    public final String b;
    public final int c;
    public final int d = 0;
    public final int e = 0;

    public tm6(int i, Context context, String str) {
        this.a = context;
        this.b = str;
        this.c = i;
    }

    public static void a(HttpURLConnection httpURLConnection, int i, int i2, int i3) {
        int threadStatsTag;
        if (i != -1) {
            threadStatsTag = TrafficStats.getThreadStatsTag();
            TrafficStats.setThreadStatsTag(i);
        } else {
            threadStatsTag = -1;
        }
        try {
            if (i2 > 0) {
                try {
                    try {
                        try {
                            httpURLConnection.setConnectTimeout(i2);
                        } catch (IllegalArgumentException e) {
                            throw e;
                        }
                    } catch (NullPointerException e2) {
                        throw e2;
                    }
                } catch (SecurityException e3) {
                    Throwable cause = e3.getCause();
                    if (cause == null) {
                        throw e3;
                    }
                    String name = cause.getClass().getName();
                    if (!name.equals("libcore.io.GaiException") && !name.equals("android.system.GaiException")) {
                        throw e3;
                    }
                    throw new UnknownHostException();
                }
            }
            if (i3 > 0) {
                httpURLConnection.setReadTimeout(i3);
            }
            httpURLConnection.connect();
            if (threadStatsTag != -1) {
                TrafficStats.setThreadStatsTag(threadStatsTag);
            }
        } catch (Throwable th) {
            if (threadStatsTag != -1) {
                TrafficStats.setThreadStatsTag(threadStatsTag);
            }
            throw th;
        }
    }

    public final om6 b(jg8 jg8Var) {
        String str;
        BufferedInputStream bufferedInputStream;
        byte[] byteArray;
        String str2 = (String) jg8Var.b;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL((String) jg8Var.c).openConnection();
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            X509TrustManager x509TrustManager = (X509TrustManager) trustManagers[0];
            int i = usb.rootca_ssl_rsa2022;
            Resources resources = this.a.getApplicationContext().getResources();
            InputStream inputStreamOpenRawResource = resources.openRawResource(i);
            try {
                Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X509").generateCertificate(inputStreamOpenRawResource);
                urd.l(inputStreamOpenRawResource, null);
                String resourceEntryName = resources.getResourceEntryName(i);
                KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                keyStore.load(null, null);
                keyStore.setCertificateEntry(resourceEntryName, (X509Certificate) certificateGenerateCertificate);
                TrustManagerFactory trustManagerFactory2 = TrustManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
                trustManagerFactory2.init(keyStore);
                TrustManager[] trustManagers2 = trustManagerFactory2.getTrustManagers();
                if (trustManagers2.length == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                b93 b93Var = new b93(new X509TrustManager[]{x509TrustManager, (X509TrustManager) trustManagers2[0]});
                SSLContext sSLContext = SSLContext.getInstance("SSL");
                sSLContext.init(null, new TrustManager[]{b93Var}, null);
                httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
            } finally {
            }
        }
        try {
            httpURLConnection.setRequestMethod(str2);
            String str3 = this.b;
            if (str3 != null) {
                httpURLConnection.setRequestProperty(HTTP.USER_AGENT, str3);
            }
            nm6 nm6Var = (nm6) jg8Var.o;
            if (nm6Var != null) {
                httpURLConnection.setRequestProperty(HTTP.CONTENT_TYPE, nm6Var.getContentType());
                httpURLConnection.setDoOutput(true);
                if (nm6Var.getContentLength() >= 0) {
                    httpURLConnection.setFixedLengthStreamingMode(nm6Var.getContentLength());
                } else {
                    httpURLConnection.setChunkedStreamingMode(4096);
                }
            }
            a(httpURLConnection, this.c, this.d, this.e);
            if (nm6Var != null) {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    nm6Var.writeTo(outputStream);
                    urd.l(outputStream, null);
                } finally {
                }
            }
            try {
                int responseCode = httpURLConnection.getResponseCode();
                String responseMessage = httpURLConnection.getResponseMessage();
                List<String> list = httpURLConnection.getHeaderFields().get(HTTP.CONTENT_TYPE);
                if (list == null || (str = (String) o23.X(list)) == null) {
                    str = "application/octet-stream";
                }
                if (responseCode < 400) {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    bufferedInputStream = inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192);
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, bufferedInputStream.available()));
                        oyb.p(bufferedInputStream, byteArrayOutputStream, 8192);
                        byteArray = byteArrayOutputStream.toByteArray();
                        urd.l(bufferedInputStream, null);
                    } finally {
                    }
                } else {
                    InputStream errorStream = httpURLConnection.getErrorStream();
                    bufferedInputStream = errorStream instanceof BufferedInputStream ? (BufferedInputStream) errorStream : new BufferedInputStream(errorStream, 8192);
                    try {
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(Math.max(8192, bufferedInputStream.available()));
                        oyb.p(bufferedInputStream, byteArrayOutputStream2, 8192);
                        byteArray = byteArrayOutputStream2.toByteArray();
                        urd.l(bufferedInputStream, null);
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                return new om6(responseCode, responseMessage, new be5(str, 1, byteArray), 0);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new IOException(e);
            } catch (NullPointerException e2) {
                String message = e2.getMessage();
                if (message == null || !p0e.Q(message, "Attempt to read from field 'int com.android.okhttp.okio.Segment.limit'", false)) {
                    throw e2;
                }
                throw new IOException(e2);
            }
        } catch (IOException e3) {
            httpURLConnection.disconnect();
            throw e3;
        }
    }
}
