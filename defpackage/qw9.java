package defpackage;

import java.net.ProtocolException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.apache.http.protocol.HTTP;

/* loaded from: classes.dex */
public final class qw9 implements Cloneable, ex0 {
    public static final List S0 = nze.k(vhb.HTTP_2, vhb.HTTP_1_1);
    public static final List T0 = nze.k(pd3.e, pd3.f);
    public final Proxy A0;
    public final ProxySelector B0;
    public final y76 C0;
    public final SocketFactory D0;
    public final SSLSocketFactory E0;
    public final X509TrustManager F0;
    public final List G0;
    public final List H0;
    public final HostnameVerifier I0;
    public final iy1 J0;
    public final n06 K0;
    public final int L0;
    public final int M0;
    public final int N0;
    public final int O0;
    public final int P0;
    public final long Q0;
    public final ea6 R0;
    public final k2e X;
    public final boolean Y;
    public final y76 Z;
    public final stf a;
    public final gvf b;
    public final List c;
    public final List o;
    public final boolean w0;
    public final boolean x0;
    public final oa2 y0;
    public final lu7 z0;

    public qw9(pw9 pw9Var) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelector;
        this.a = pw9Var.a;
        this.b = pw9Var.b;
        this.c = nze.w(pw9Var.c);
        this.o = nze.w(pw9Var.d);
        this.X = pw9Var.e;
        this.Y = pw9Var.f;
        this.Z = pw9Var.g;
        this.w0 = pw9Var.h;
        this.x0 = pw9Var.i;
        this.y0 = pw9Var.j;
        this.z0 = pw9Var.k;
        Proxy proxy = pw9Var.l;
        this.A0 = proxy;
        if (proxy != null) {
            proxySelector = vr9.a;
        } else {
            proxySelector = pw9Var.m;
            proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
            if (proxySelector == null) {
                proxySelector = vr9.a;
            }
        }
        this.B0 = proxySelector;
        this.C0 = pw9Var.n;
        this.D0 = pw9Var.o;
        List list = pw9Var.r;
        this.G0 = list;
        this.H0 = pw9Var.s;
        this.I0 = pw9Var.t;
        this.L0 = pw9Var.w;
        this.M0 = pw9Var.x;
        this.N0 = pw9Var.y;
        this.O0 = pw9Var.z;
        this.P0 = pw9Var.A;
        this.Q0 = pw9Var.B;
        ea6 ea6Var = pw9Var.C;
        this.R0 = ea6Var == null ? new ea6(25) : ea6Var;
        if ((list instanceof Collection) && list.isEmpty()) {
            this.E0 = null;
            this.K0 = null;
            this.F0 = null;
            this.J0 = iy1.c;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((pd3) it.next()).a) {
                    SSLSocketFactory sSLSocketFactory = pw9Var.p;
                    if (sSLSocketFactory != null) {
                        this.E0 = sSLSocketFactory;
                        n06 n06Var = pw9Var.v;
                        this.K0 = n06Var;
                        this.F0 = pw9Var.q;
                        iy1 iy1Var = pw9Var.u;
                        this.J0 = hhd.f(iy1Var.b, n06Var) ? iy1Var : new iy1(iy1Var.a, n06Var);
                    } else {
                        kxa kxaVar = kxa.a;
                        X509TrustManager x509TrustManagerM = kxa.a.m();
                        this.F0 = x509TrustManagerM;
                        this.E0 = kxa.a.l(x509TrustManagerM);
                        n06 n06VarB = kxa.a.b(x509TrustManagerM);
                        this.K0 = n06VarB;
                        iy1 iy1Var2 = pw9Var.u;
                        this.J0 = hhd.f(iy1Var2.b, n06VarB) ? iy1Var2 : new iy1(iy1Var2.a, n06VarB);
                    }
                }
            }
            this.E0 = null;
            this.K0 = null;
            this.F0 = null;
            this.J0 = iy1.c;
        }
        List list2 = this.c;
        if (list2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        }
        if (!(!list2.contains(null))) {
            throw new IllegalStateException(("Null interceptor: " + list2).toString());
        }
        List list3 = this.o;
        if (list3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        }
        if (!(!list3.contains(null))) {
            throw new IllegalStateException(("Null network interceptor: " + list3).toString());
        }
        List list4 = this.G0;
        boolean z = list4 instanceof Collection;
        X509TrustManager x509TrustManager = this.F0;
        n06 n06Var2 = this.K0;
        SSLSocketFactory sSLSocketFactory2 = this.E0;
        if (!z || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((pd3) it2.next()).a) {
                    if (sSLSocketFactory2 == null) {
                        throw new IllegalStateException("sslSocketFactory == null".toString());
                    }
                    if (n06Var2 == null) {
                        throw new IllegalStateException("certificateChainCleaner == null".toString());
                    }
                    if (x509TrustManager == null) {
                        throw new IllegalStateException("x509TrustManager == null".toString());
                    }
                    return;
                }
            }
        }
        if (!(sSLSocketFactory2 == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (n06Var2 != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (x509TrustManager != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!hhd.f(this.J0, iy1.c)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final pw9 a() {
        pw9 pw9Var = new pw9();
        pw9Var.a = this.a;
        pw9Var.b = this.b;
        u23.K(this.c, pw9Var.c);
        u23.K(this.o, pw9Var.d);
        pw9Var.e = this.X;
        pw9Var.f = this.Y;
        pw9Var.g = this.Z;
        pw9Var.h = this.w0;
        pw9Var.i = this.x0;
        pw9Var.j = this.y0;
        pw9Var.k = this.z0;
        pw9Var.l = this.A0;
        pw9Var.m = this.B0;
        pw9Var.n = this.C0;
        pw9Var.o = this.D0;
        pw9Var.p = this.E0;
        pw9Var.q = this.F0;
        pw9Var.r = this.G0;
        pw9Var.s = this.H0;
        pw9Var.t = this.I0;
        pw9Var.u = this.J0;
        pw9Var.v = this.K0;
        pw9Var.w = this.L0;
        pw9Var.x = this.M0;
        pw9Var.y = this.N0;
        pw9Var.z = this.O0;
        pw9Var.A = this.P0;
        pw9Var.B = this.Q0;
        pw9Var.C = this.R0;
        return pw9Var;
    }

    public final y0c b(lac lacVar) {
        return new y0c(this, lacVar, false);
    }

    public final k1c c(lac lacVar, ple pleVar) {
        k1c k1cVar = new k1c(kee.h, lacVar, pleVar, new Random(), this.P0, this.Q0);
        if (lacVar.d.a("Sec-WebSocket-Extensions") != null) {
            k1cVar.c(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"));
        } else {
            pw9 pw9VarA = a();
            byte[] bArr = nze.a;
            pw9VarA.e = new k2e();
            ArrayList arrayList = new ArrayList(k1c.x);
            vhb vhbVar = vhb.H2_PRIOR_KNOWLEDGE;
            if (!arrayList.contains(vhbVar) && !arrayList.contains(vhb.HTTP_1_1)) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList).toString());
            }
            if (arrayList.contains(vhbVar) && arrayList.size() > 1) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList).toString());
            }
            if (!(!arrayList.contains(vhb.HTTP_1_0))) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + arrayList).toString());
            }
            if (!(!arrayList.contains(null))) {
                throw new IllegalArgumentException("protocols must not contain null".toString());
            }
            arrayList.remove(vhb.SPDY_3);
            if (!arrayList.equals(pw9VarA.s)) {
                pw9VarA.C = null;
            }
            pw9VarA.s = Collections.unmodifiableList(arrayList);
            qw9 qw9Var = new qw9(pw9VarA);
            s86 s86VarA = lacVar.a();
            ((xe6) s86VarA.c).n("Upgrade", "websocket");
            ((xe6) s86VarA.c).n(HTTP.CONN_DIRECTIVE, "Upgrade");
            ((xe6) s86VarA.c).n("Sec-WebSocket-Key", k1cVar.a);
            ((xe6) s86VarA.c).n("Sec-WebSocket-Version", "13");
            ((xe6) s86VarA.c).n("Sec-WebSocket-Extensions", "permessage-deflate");
            lac lacVarJ = s86VarA.j();
            y0c y0cVar = new y0c(qw9Var, lacVarJ, true);
            k1cVar.b = y0cVar;
            y0cVar.e(new j1c(k1cVar, 0, lacVarJ));
        }
        return k1cVar;
    }

    public final Object clone() {
        return super.clone();
    }

    public qw9() {
        this(new pw9());
    }
}
