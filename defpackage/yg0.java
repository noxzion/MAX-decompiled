package defpackage;

import android.net.TrafficStats;
import android.os.SystemClock;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import javax.net.SocketFactory;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import one.me.net.client.impl.internal.SocketFactoryCreateException;
import one.me.net.ssl.api.InvalidSslSessionException;

/* loaded from: classes2.dex */
public abstract class yg0 implements zz2 {
    public static final Pattern i = Pattern.compile("^(([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5]).){3}([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])$");
    public final it4 a;
    public final yd3 b;
    public final und c;
    public Socket d;
    public nhd e;
    public final cd3 f;
    public rc3 g = new rc3(false);
    public final ConcurrentHashMap h = new ConcurrentHashMap();

    public yg0(it4 it4Var, cd3 cd3Var, und undVar, yd3 yd3Var) {
        this.a = it4Var;
        this.b = yd3Var;
        this.c = undVar;
        this.f = cd3Var;
    }

    public static Socket n(SocketFactory socketFactory) throws IOException {
        udd.q("yg0", "createSocket");
        Socket socketCreateSocket = null;
        try {
            socketCreateSocket = socketFactory.createSocket();
            if (socketCreateSocket != null) {
                TrafficStats.tagSocket(socketCreateSocket);
            }
            socketCreateSocket.setKeepAlive(false);
            socketCreateSocket.setTcpNoDelay(true);
            return socketCreateSocket;
        } catch (IOException e) {
            q(socketCreateSocket);
            throw e;
        } catch (Throwable th) {
            q(socketCreateSocket);
            throw new IOException("Failed to create socket", th);
        }
    }

    public static long p(int i2, boolean z) {
        if (i2 > 6) {
            i2 = 6;
        }
        double dPow = (long) (Math.pow(2.0d, i2) * 1000.0d);
        long jRandom = (long) (((dPow / 2.0d) * Math.random()) + dPow);
        if (z && jRandom > 15000) {
            jRandom = 15000;
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "yg0", "getConnectionTimeout: errorsCount: " + i2 + " timeout: " + jRandom, null);
        }
        return jRandom;
    }

    public static void q(Socket socket) {
        if (socket != null) {
            udd.q("yg0", "releaseSocketSafely");
            try {
                socket.close();
            } catch (Throwable th) {
                udd.S("yg0", "failed to close socket", th);
            }
        }
    }

    @Override // defpackage.zz2
    public final yd3 a() {
        return this.b;
    }

    @Override // defpackage.zz2
    public final void b() {
        this.h.clear();
    }

    @Override // defpackage.zz2
    public final void c(Socket socket) throws SocketException {
        if (socket != null) {
            TrafficStats.untagSocket(socket);
        }
    }

    @Override // defpackage.zz2
    public Socket connect() {
        String str;
        int i2;
        long j;
        udd.q("yg0", "connect ->");
        this.g = new rc3(true);
        TrafficStats.setThreadStatsTag((i() + d()).hashCode());
        String strI = i();
        int iD = d();
        try {
            SocketFactory socketFactory = (SocketFactory) this.h.computeIfAbsent(strI, new di(20, this));
            rc3 rc3Var = this.g;
            rc3Var.g = strI;
            rc3Var.h = iD;
            Socket socketM = m(socketFactory, strI, iD);
            this.d = socketM;
            if (!(socketM instanceof SSLSocket)) {
                rc3 rc3Var2 = this.g;
                rc3Var2.getClass();
                rc3Var2.b = System.currentTimeMillis();
                return this.d;
            }
            und undVar = this.c;
            SSLSocket sSLSocket = (SSLSocket) socketM;
            String str2 = i.matcher(strI).matches() ? this.f.a : strI;
            vnd vndVar = (vnd) undVar;
            String str3 = vndVar.a;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, str3, wn6.i("verifySocket, host=", str2, " ->"), null);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            wnd wndVar = (wnd) vndVar.d.b;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                try {
                    try {
                        SSLSession session = sSLSocket.getSession();
                        if (!session.isValid()) {
                            throw new InvalidSslSessionException("session is not valid " + session, 2);
                        }
                        if ("SSL_NULL_WITH_NULL_NULL".equalsIgnoreCase(session.getCipherSuite())) {
                            throw new InvalidSslSessionException("Illegal session cipher suite", 2);
                        }
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (jElapsedRealtime2 >= 0) {
                            wndVar.g = jElapsedRealtime2;
                            wndVar.h += jElapsedRealtime2;
                            wndVar.i++;
                        } else {
                            wndVar.getClass();
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        wnd wndVar2 = (wnd) vndVar.d.b;
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        try {
                            if (!HttpsURLConnection.getDefaultHostnameVerifier().verify(str2, sSLSocket.getSession())) {
                                throw new SSLPeerUnverifiedException("Failed to verify host=".concat(str2));
                            }
                            wndVar2.a(SystemClock.elapsedRealtime() - jElapsedRealtime3);
                            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                            String str4 = vndVar.a;
                            fn6 fn6Var2 = udd.e;
                            if (fn6Var2 != null && fn6Var2.c()) {
                                fn6Var2.d(tn7.X, str4, us8.j(jCurrentTimeMillis2 + jCurrentTimeMillis4, "<- verifySocket, took=", "ms"), null);
                            }
                            rc3 rc3Var3 = this.g;
                            rc3Var3.getClass();
                            rc3Var3.b = System.currentTimeMillis();
                            udd.q("yg0", "ssl session is ok");
                            nhd nhdVar = this.e;
                            if (nhdVar != null && ((ihd) nhdVar).h()) {
                                String str5 = "emitter was disposed " + strI + ":" + iD;
                                udd.q("yg0", str5);
                                throw new IOException(str5);
                            }
                            wnd wndVar3 = ((vnd) this.c).c;
                            long j2 = wndVar3.a;
                            int i3 = wndVar3.c;
                            long j3 = wndVar3.b;
                            if (i3 > 1) {
                                j3 /= wndVar3.c;
                            }
                            long j4 = j3;
                            int i4 = wndVar3.c;
                            long j5 = wndVar3.d;
                            long j6 = wndVar3.f > 1 ? wndVar3.e / wndVar3.f : wndVar3.e;
                            int i5 = wndVar3.f;
                            long j7 = wndVar3.g;
                            if (wndVar3.i > 1) {
                                str = strI;
                                i2 = iD;
                                j = wndVar3.h / wndVar3.i;
                            } else {
                                str = strI;
                                i2 = iD;
                                j = wndVar3.h;
                            }
                            xnd xndVar = new xnd(j2, j4, i4, j5, j6, i5, j7, j, wndVar3.i);
                            rc3 rc3Var4 = this.g;
                            long j8 = xndVar.l;
                            rc3Var4.getClass();
                            rc3Var4.f = Math.max(j8, 0L);
                            udd.p("yg0", "<- connect, socket connected to %s:%d, ssl_metrics=%s", str, Integer.valueOf(i2), xndVar.toString());
                            return this.d;
                        } catch (SSLPeerUnverifiedException e) {
                            wndVar2.a(SystemClock.elapsedRealtime() - jElapsedRealtime3);
                            udd.s(vndVar.a, ete.v(sSLSocket, str2), null);
                            throw e;
                        } catch (Throwable th) {
                            wndVar2.a(SystemClock.elapsedRealtime() - jElapsedRealtime3);
                            udd.s(vndVar.a, ete.v(sSLSocket, str2), null);
                            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException("Failed to verify host=".concat(str2));
                            sSLPeerUnverifiedException.initCause(th);
                            throw sSLPeerUnverifiedException;
                        }
                    } catch (Throwable th2) {
                        throw new InvalidSslSessionException("Failed to check session", th2);
                    }
                } catch (InvalidSslSessionException e2) {
                    throw e2;
                }
            } catch (Throwable th3) {
                long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (jElapsedRealtime4 >= 0) {
                    wndVar.g = jElapsedRealtime4;
                    wndVar.h += jElapsedRealtime4;
                    wndVar.i++;
                } else {
                    wndVar.getClass();
                }
                throw th3;
            }
        } catch (SocketFactoryCreateException e3) {
            throw e3.a;
        }
    }

    @Override // defpackage.zz2
    public final boolean e() {
        return true;
    }

    @Override // defpackage.zz2
    public final void f() {
        yd3 yd3Var = this.b;
        ((AtomicInteger) yd3Var.c).incrementAndGet();
        String name = yd3.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, wn6.h(((AtomicInteger) yd3Var.c).get(), "tryNextRequestTimeout "), null);
        }
    }

    @Override // defpackage.zz2
    public final long h(int i2) {
        return p(i2, ((rf4) this.a.a).d());
    }

    @Override // defpackage.zz2
    public final rc3 k() {
        return this.g;
    }

    public final void l(Socket socket, String str, int i2, int i3) throws IOException {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "yg0", String.format(Locale.ROOT, "connectSocket, socket=%s, host=%s:%d, timeout=%dms", socket, str, Integer.valueOf(i2), Integer.valueOf(i3)), null);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InetSocketAddress inetSocketAddress = new InetSocketAddress(str, i2);
        if (inetSocketAddress.getAddress() != null) {
            rc3 rc3Var = this.g;
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            rc3Var.getClass();
            rc3Var.d = Math.max(jCurrentTimeMillis2, 0L);
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        udd.q("Socket", "socket connect");
        socket.connect(inetSocketAddress, i3);
        udd.q("Socket", "socket connected");
        rc3 rc3Var2 = this.g;
        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
        rc3Var2.getClass();
        rc3Var2.e = Math.max(jCurrentTimeMillis4, 0L);
    }

    public Socket m(SocketFactory socketFactory, String str, int i2) throws IOException {
        udd.q("yg0", "createConnection");
        Socket socketN = n(socketFactory);
        try {
            l(socketN, str, i2, j());
            return socketN;
        } catch (IOException e) {
            q(socketN);
            throw e;
        } catch (Throwable th) {
            q(socketN);
            throw new IOException("Failed to create connection", th);
        }
    }

    public final kld o(String str) throws SSLException {
        ((rf4) this.a.a).e();
        vnd vndVar = (vnd) this.c;
        String str2 = vndVar.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str2, wn6.i("createSocketFactory, host=", str, " ->"), null);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            kld kldVar = new kld(vndVar.b, str);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            wnd wndVar = vndVar.c;
            if (jCurrentTimeMillis2 >= 0) {
                wndVar.a = jCurrentTimeMillis2;
                wndVar.b += jCurrentTimeMillis2;
                wndVar.c++;
            } else {
                wndVar.getClass();
            }
            String str3 = vndVar.a;
            fn6 fn6Var2 = udd.e;
            if (fn6Var2 != null && fn6Var2.c()) {
                fn6Var2.d(tn7.X, str3, us8.j(jCurrentTimeMillis2, "<- createSocketFactory, took=", "ms"), null);
            }
            return kldVar;
        } catch (SSLException e) {
            throw e;
        } catch (Throwable th) {
            throw new SSLException("Failed to create socket factory", th);
        }
    }
}
