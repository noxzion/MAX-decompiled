package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.internal.connection.RouteException;
import org.apache.http.HttpStatus;
import org.apache.http.auth.AUTH;
import org.apache.http.protocol.HTTP;

/* loaded from: classes.dex */
public final class c1c extends yk6 {
    public Socket b;
    public Socket c;
    public be6 d;
    public vhb e;
    public gl6 f;
    public v0c g;
    public u0c h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n = 1;
    public final ArrayList o = new ArrayList();
    public long p = Long.MAX_VALUE;
    public final qgc q;

    public c1c(qgc qgcVar) {
        this.q = qgcVar;
    }

    public static void d(qw9 qw9Var, qgc qgcVar, IOException iOException) {
        if (qgcVar.b.type() != Proxy.Type.DIRECT) {
            ca caVar = qgcVar.a;
            caVar.k.connectFailed(caVar.a.h(), qgcVar.b.address(), iOException);
        }
        ea6 ea6Var = qw9Var.R0;
        synchronized (ea6Var) {
            ((LinkedHashSet) ea6Var.b).add(qgcVar);
        }
    }

    @Override // defpackage.yk6
    public final synchronized void a(y5d y5dVar) {
        this.n = (y5dVar.a & 16) != 0 ? y5dVar.b[4] : Integer.MAX_VALUE;
    }

    @Override // defpackage.yk6
    public final void b(nl6 nl6Var) {
        nl6Var.c(8, null);
    }

    public final void c(int i, int i2, int i3, int i4, boolean z, y0c y0cVar, j06 j06Var) throws Throwable {
        qgc qgcVar;
        if (this.e != null) {
            throw new IllegalStateException("already connected".toString());
        }
        ca caVar = this.q.a;
        List list = caVar.c;
        qd3 qd3Var = new qd3(list);
        if (caVar.f == null) {
            if (!list.contains(pd3.f)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.q.a.a.e;
            kxa kxaVar = kxa.a;
            if (!kxa.a.h(str)) {
                throw new RouteException(new UnknownServiceException(wn6.i("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (caVar.b.contains(vhb.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        do {
            try {
                qgc qgcVar2 = this.q;
                if (qgcVar2.a.f != null && qgcVar2.b.type() == Proxy.Type.HTTP) {
                    f(i, i2, i3, j06Var);
                    if (this.b == null) {
                    }
                    qgcVar = this.q;
                    if (qgcVar.a.f == null && qgcVar.b.type() == Proxy.Type.HTTP && this.b == null) {
                        throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
                    }
                    this.p = System.nanoTime();
                    return;
                }
                e(i, i2, j06Var);
                g(qd3Var, i4, j06Var);
                InetSocketAddress inetSocketAddress = this.q.c;
                qgcVar = this.q;
                if (qgcVar.a.f == null) {
                }
                this.p = System.nanoTime();
                return;
            } catch (IOException e) {
                Socket socket = this.c;
                if (socket != null) {
                    nze.d(socket);
                }
                Socket socket2 = this.b;
                if (socket2 != null) {
                    nze.d(socket2);
                }
                this.c = null;
                this.b = null;
                this.g = null;
                this.h = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.n = 1;
                InetSocketAddress inetSocketAddress2 = this.q.c;
                if (routeException == null) {
                    routeException = new RouteException(e);
                } else {
                    jjd.d(routeException.b, e);
                    routeException.a = e;
                }
                if (!z) {
                    throw routeException;
                }
                qd3Var.c = true;
                if (!qd3Var.b) {
                    throw routeException;
                }
                if (e instanceof ProtocolException) {
                    throw routeException;
                }
                if (e instanceof InterruptedIOException) {
                    throw routeException;
                }
                if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                    throw routeException;
                }
                if (e instanceof SSLPeerUnverifiedException) {
                    throw routeException;
                }
            }
        } while (e instanceof SSLException);
        throw routeException;
    }

    public final void e(int i, int i2, j06 j06Var) throws IOException {
        int i3;
        int i4 = 0;
        int i5 = 2;
        int i6 = 1;
        qgc qgcVar = this.q;
        Proxy proxy = qgcVar.b;
        ca caVar = qgcVar.a;
        Proxy.Type type = proxy.type();
        Socket socketCreateSocket = (type != null && ((i3 = z0c.$EnumSwitchMapping$0[type.ordinal()]) == 1 || i3 == 2)) ? caVar.e.createSocket() : new Socket(proxy);
        this.b = socketCreateSocket;
        InetSocketAddress inetSocketAddress = this.q.c;
        j06Var.getClass();
        socketCreateSocket.setSoTimeout(i2);
        try {
            kxa kxaVar = kxa.a;
            kxa.a.e(socketCreateSocket, this.q.c, i);
            try {
                Logger logger = tw9.a;
                ml6 ml6Var = new ml6(i5, socketCreateSocket);
                this.g = new v0c(new zw(ml6Var, i4, new zw(socketCreateSocket.getInputStream(), i6, ml6Var)));
                ml6 ml6Var2 = new ml6(i5, socketCreateSocket);
                this.h = new u0c(new yw(ml6Var2, i4, new yw(socketCreateSocket.getOutputStream(), i6, ml6Var2)));
            } catch (NullPointerException e) {
                if (hhd.f(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.q.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(int i, int i2, int i3, j06 j06Var) throws IOException, NumberFormatException {
        s86 s86Var = new s86();
        qgc qgcVar = this.q;
        s86Var.a = qgcVar.a.a;
        s86Var.m("CONNECT", null);
        ca caVar = qgcVar.a;
        ((xe6) s86Var.c).n(HTTP.TARGET_HOST, nze.v(caVar.a, true));
        ((xe6) s86Var.c).n("Proxy-Connection", HTTP.CONN_KEEP_ALIVE);
        ((xe6) s86Var.c).n(HTTP.USER_AGENT, "okhttp/4.9.2");
        lac lacVarJ = s86Var.j();
        wbc wbcVar = new wbc();
        wbcVar.a = lacVarJ;
        wbcVar.b = vhb.HTTP_1_1;
        wbcVar.c = HttpStatus.SC_PROXY_AUTHENTICATION_REQUIRED;
        wbcVar.d = "Preemptive Authenticate";
        wbcVar.g = nze.c;
        wbcVar.k = -1L;
        wbcVar.l = -1L;
        wbcVar.f.n(AUTH.PROXY_AUTH, "OkHttp-Preemptive");
        wbcVar.a();
        caVar.i.getClass();
        e(i, i2, j06Var);
        String str = "CONNECT " + nze.v(lacVarJ.b, true) + " HTTP/1.1";
        v0c v0cVar = this.g;
        u0c u0cVar = this.h;
        b9 b9Var = new b9(null, this, v0cVar, u0cVar);
        xje xjeVarP = v0cVar.c.p();
        long j = i2;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xjeVarP.g(j, timeUnit);
        u0cVar.c.p().g(i3, timeUnit);
        b9Var.S(lacVarJ.d, str);
        b9Var.b();
        wbc wbcVarE = b9Var.e(false);
        wbcVarE.a = lacVarJ;
        xbc xbcVarA = wbcVarE.a();
        long j2 = nze.j(xbcVarA);
        if (j2 != -1) {
            tk6 tk6VarG = b9Var.G(j2);
            nze.t(tk6VarG, Integer.MAX_VALUE, timeUnit);
            tk6VarG.close();
        }
        int i4 = xbcVarA.o;
        if (i4 != 200) {
            if (i4 != 407) {
                throw new IOException(wn6.h(i4, "Unexpected response code for CONNECT: "));
            }
            caVar.i.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!v0cVar.a.B() || !u0cVar.a.B()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(defpackage.qd3 r17, int r18, defpackage.j06 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c1c.g(qd3, int, j06):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a7, code lost:
    
        if (defpackage.ow9.c(r0, (java.security.cert.X509Certificate) r10) != false) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h(defpackage.ca r9, java.util.ArrayList r10) {
        /*
            r8 = this;
            byte[] r0 = defpackage.nze.a
            java.util.ArrayList r0 = r8.o
            int r0 = r0.size()
            int r1 = r8.n
            r2 = 0
            if (r0 >= r1) goto Ld2
            boolean r0 = r8.i
            if (r0 == 0) goto L13
            goto Ld2
        L13:
            qgc r0 = r8.q
            ca r1 = r0.a
            boolean r1 = r1.a(r9)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            sm6 r1 = r9.a
            java.lang.String r3 = r1.e
            ca r4 = r0.a
            sm6 r5 = r4.a
            java.lang.String r5 = r5.e
            boolean r3 = defpackage.hhd.f(r3, r5)
            r5 = 1
            if (r3 == 0) goto L30
            return r5
        L30:
            gl6 r3 = r8.f
            if (r3 != 0) goto L35
            return r2
        L35:
            if (r10 == 0) goto Ld2
            boolean r3 = r10.isEmpty()
            if (r3 == 0) goto L3f
            goto Ld2
        L3f:
            java.util.Iterator r10 = r10.iterator()
        L43:
            boolean r3 = r10.hasNext()
            if (r3 == 0) goto Ld2
            java.lang.Object r3 = r10.next()
            qgc r3 = (defpackage.qgc) r3
            java.net.Proxy r6 = r3.b
            java.net.Proxy$Type r6 = r6.type()
            java.net.Proxy$Type r7 = java.net.Proxy.Type.DIRECT
            if (r6 != r7) goto L43
            java.net.Proxy r6 = r0.b
            java.net.Proxy$Type r6 = r6.type()
            if (r6 != r7) goto L43
            java.net.InetSocketAddress r3 = r3.c
            java.net.InetSocketAddress r6 = r0.c
            boolean r3 = defpackage.hhd.f(r6, r3)
            if (r3 == 0) goto L43
            ow9 r10 = defpackage.ow9.a
            javax.net.ssl.HostnameVerifier r0 = r9.g
            if (r0 == r10) goto L72
            return r2
        L72:
            byte[] r10 = defpackage.nze.a
            sm6 r10 = r4.a
            int r0 = r10.f
            int r3 = r1.f
            if (r3 == r0) goto L7d
            goto Ld2
        L7d:
            java.lang.String r0 = r1.e
            java.lang.String r10 = r10.e
            boolean r10 = defpackage.hhd.f(r0, r10)
            if (r10 == 0) goto L88
            goto La9
        L88:
            boolean r10 = r8.j
            if (r10 != 0) goto Ld2
            be6 r10 = r8.d
            if (r10 == 0) goto Ld2
            java.util.List r10 = r10.a()
            boolean r1 = r10.isEmpty()
            r1 = r1 ^ r5
            if (r1 == 0) goto Ld2
            java.lang.Object r10 = r10.get(r2)
            if (r10 == 0) goto Lca
            java.security.cert.X509Certificate r10 = (java.security.cert.X509Certificate) r10
            boolean r10 = defpackage.ow9.c(r0, r10)
            if (r10 == 0) goto Ld2
        La9:
            iy1 r9 = r9.h     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lc9
            be6 r8 = r8.d     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lc9
            r8.a()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lc9
            r9.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lc9
            java.util.Set r8 = r9.a     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lc9
            java.util.Iterator r8 = r8.iterator()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lc9
            boolean r9 = r8.hasNext()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lc9
            if (r9 != 0) goto Lc0
            return r5
        Lc0:
            java.lang.Object r8 = r8.next()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lc9
            defpackage.hr1.r(r8)     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lc9
            r8 = 0
            throw r8     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lc9
        Lc9:
            return r2
        Lca:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            r8.<init>(r9)
            throw r8
        Ld2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c1c.h(ca, java.util.ArrayList):boolean");
    }

    public final boolean i(boolean z) throws SocketException {
        long j;
        byte[] bArr = nze.a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.b;
        Socket socket2 = this.c;
        v0c v0cVar = this.g;
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        gl6 gl6Var = this.f;
        if (gl6Var != null) {
            synchronized (gl6Var) {
                if (gl6Var.Z) {
                    return false;
                }
                if (gl6Var.E0 < gl6Var.D0) {
                    if (jNanoTime >= gl6Var.F0) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.p;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                boolean z2 = !v0cVar.B();
                socket2.setSoTimeout(soTimeout);
                return z2;
            } catch (Throwable th) {
                socket2.setSoTimeout(soTimeout);
                throw th;
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final m15 j(qw9 qw9Var, e1c e1cVar) throws SocketException {
        Socket socket = this.c;
        v0c v0cVar = this.g;
        u0c u0cVar = this.h;
        gl6 gl6Var = this.f;
        if (gl6Var != null) {
            return new hl6(qw9Var, this, e1cVar, gl6Var);
        }
        int i = e1cVar.d;
        socket.setSoTimeout(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        v0cVar.c.p().g(i, timeUnit);
        u0cVar.c.p().g(e1cVar.e, timeUnit);
        return new b9(qw9Var, this, v0cVar, u0cVar);
    }

    public final synchronized void k() {
        this.i = true;
    }

    public final void l(int i) throws SocketException {
        Socket socket = this.c;
        v0c v0cVar = this.g;
        u0c u0cVar = this.h;
        socket.setSoTimeout(0);
        kee keeVar = kee.h;
        ga0 ga0Var = new ga0();
        ga0Var.g = keeVar;
        ga0Var.f = yk6.a;
        String str = this.q.a.a.e;
        ga0Var.c = socket;
        ga0Var.a = nze.g + ' ' + str;
        ga0Var.d = v0cVar;
        ga0Var.e = u0cVar;
        ga0Var.f = this;
        ga0Var.b = i;
        gl6 gl6Var = new gl6(ga0Var);
        this.f = gl6Var;
        y5d y5dVar = gl6.Q0;
        this.n = (y5dVar.a & 16) != 0 ? y5dVar.b[4] : Integer.MAX_VALUE;
        ol6 ol6Var = gl6Var.N0;
        synchronized (ol6Var) {
            try {
                if (ol6Var.c) {
                    throw new IOException("closed");
                }
                if (ol6Var.Y) {
                    Logger logger = ol6.Z;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(nze.h(">> CONNECTION " + vk6.a.d(), new Object[0]));
                    }
                    ol6Var.X.M(vk6.a);
                    ol6Var.X.flush();
                }
            } finally {
            }
        }
        ol6 ol6Var2 = gl6Var.N0;
        y5d y5dVar2 = gl6Var.G0;
        synchronized (ol6Var2) {
            try {
                if (ol6Var2.c) {
                    throw new IOException("closed");
                }
                ol6Var2.g(0, Integer.bitCount(y5dVar2.a) * 6, 4, 0);
                int i2 = 0;
                while (i2 < 10) {
                    boolean z = true;
                    if (((1 << i2) & y5dVar2.a) == 0) {
                        z = false;
                    }
                    if (z) {
                        ol6Var2.X.y(i2 != 4 ? i2 != 7 ? i2 : 4 : 3);
                        ol6Var2.X.A(y5dVar2.b[i2]);
                    }
                    i2++;
                }
                ol6Var2.X.flush();
            } finally {
            }
        }
        if (gl6Var.G0.a() != 65535) {
            gl6Var.N0.S(0, r8 - 65535);
        }
        keeVar.f().c(new el6(gl6Var.O0, gl6Var.o, 2), 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        qgc qgcVar = this.q;
        sb.append(qgcVar.a.a.e);
        sb.append(':');
        sb.append(qgcVar.a.a.f);
        sb.append(", proxy=");
        sb.append(qgcVar.b);
        sb.append(" hostAddress=");
        sb.append(qgcVar.c);
        sb.append(" cipherSuite=");
        be6 be6Var = this.d;
        if (be6Var == null || (obj = be6Var.c) == null) {
            obj = "none";
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.e);
        sb.append('}');
        return sb.toString();
    }
}
