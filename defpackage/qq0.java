package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.apache.http.HttpStatus;
import org.apache.http.auth.AUTH;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.protocol.HTTP;

/* loaded from: classes.dex */
public final class qq0 implements kz6 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ qq0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public static int d(xbc xbcVar, int i) {
        String strA = xbc.a(xbcVar, "Retry-After");
        if (strA == null) {
            return i;
        }
        if (Pattern.compile("\\d+").matcher(strA).matches()) {
            return Integer.valueOf(strA).intValue();
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x023f  */
    @Override // defpackage.kz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.xbc a(defpackage.e1c r32) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 918
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq0.a(e1c):xbc");
    }

    public lac b(xbc xbcVar, pd pdVar) throws ProtocolException {
        u93 u93Var;
        c1c c1cVar;
        qgc qgcVar = (pdVar == null || (c1cVar = (c1c) pdVar.b) == null) ? null : c1cVar.q;
        int i = xbcVar.o;
        String str = xbcVar.a.c;
        if (i != 307 && i != 308) {
            if (i == 401) {
                ((qw9) this.b).Z.getClass();
                return null;
            }
            if (i == 421) {
                if (pdVar == null || !(!hhd.f(((n15) pdVar.X).h.a.e, ((c1c) pdVar.b).q.a.a.e))) {
                    return null;
                }
                c1c c1cVar2 = (c1c) pdVar.b;
                synchronized (c1cVar2) {
                    c1cVar2.j = true;
                }
                return xbcVar.a;
            }
            if (i == 503) {
                xbc xbcVar2 = xbcVar.y0;
                if ((xbcVar2 == null || xbcVar2.o != 503) && d(xbcVar, Integer.MAX_VALUE) == 0) {
                    return xbcVar.a;
                }
                return null;
            }
            if (i == 407) {
                if (qgcVar.b.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                ((qw9) this.b).C0.getClass();
                return null;
            }
            if (i == 408) {
                if (!((qw9) this.b).Y) {
                    return null;
                }
                xbc xbcVar3 = xbcVar.y0;
                if ((xbcVar3 == null || xbcVar3.o != 408) && d(xbcVar, 0) <= 0) {
                    return xbcVar.a;
                }
                return null;
            }
            switch (i) {
                case HttpStatus.SC_MULTIPLE_CHOICES /* 300 */:
                case HttpStatus.SC_MOVED_PERMANENTLY /* 301 */:
                case HttpStatus.SC_MOVED_TEMPORARILY /* 302 */:
                case HttpStatus.SC_SEE_OTHER /* 303 */:
                    break;
                default:
                    return null;
            }
        }
        qw9 qw9Var = (qw9) this.b;
        if (!qw9Var.w0) {
            return null;
        }
        String strA = xbcVar.Y.a("Location");
        if (strA == null) {
            strA = null;
        }
        if (strA == null) {
            return null;
        }
        lac lacVar = xbcVar.a;
        sm6 sm6Var = lacVar.b;
        sm6Var.getClass();
        try {
            u93Var = new u93();
            u93Var.j(sm6Var, strA);
        } catch (IllegalArgumentException unused) {
            u93Var = null;
        }
        sm6 sm6VarB = u93Var != null ? u93Var.b() : null;
        if (sm6VarB == null) {
            return null;
        }
        if (!hhd.f(sm6VarB.b, lacVar.b.b) && !qw9Var.x0) {
            return null;
        }
        s86 s86VarA = lacVar.a();
        if (ez3.S(str)) {
            boolean zEquals = str.equals("PROPFIND");
            int i2 = xbcVar.o;
            boolean z = zEquals || i2 == 308 || i2 == 307;
            if (!(!str.equals("PROPFIND")) || i2 == 308 || i2 == 307) {
                s86VarA.m(str, z ? lacVar.e : null);
            } else {
                s86VarA.m(HttpGet.METHOD_NAME, null);
            }
            if (!z) {
                s86VarA.n(HTTP.TRANSFER_ENCODING);
                s86VarA.n(HTTP.CONTENT_LEN);
                s86VarA.n(HTTP.CONTENT_TYPE);
            }
        }
        if (!nze.a(lacVar.b, sm6VarB)) {
            s86VarA.n(AUTH.WWW_AUTH_RESP);
        }
        s86VarA.a = sm6VarB;
        return s86VarA.j();
    }

    public boolean c(IOException iOException, y0c y0cVar, lac lacVar, boolean z) {
        ga0 ga0Var;
        boolean zC;
        c1c c1cVar;
        if (!((qw9) this.b).Y) {
            return false;
        }
        if ((z && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException) || (!(iOException instanceof InterruptedIOException) ? !(((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) : (iOException instanceof SocketTimeoutException) && !z)) {
            return false;
        }
        n15 n15Var = y0cVar.Y;
        int i = n15Var.c;
        if (i == 0 && n15Var.d == 0 && n15Var.e == 0) {
            zC = false;
        } else if (n15Var.f != null) {
            zC = true;
        } else {
            qgc qgcVar = null;
            if (i <= 1 && n15Var.d <= 1 && n15Var.e <= 0 && (c1cVar = n15Var.i.Z) != null) {
                synchronized (c1cVar) {
                    if (c1cVar.k == 0 && nze.a(c1cVar.q.a.a, n15Var.h.a)) {
                        qgcVar = c1cVar.q;
                    }
                }
            }
            if (qgcVar != null) {
                n15Var.f = qgcVar;
            } else {
                cc4 cc4Var = n15Var.a;
                if ((cc4Var == null || !cc4Var.e()) && (ga0Var = n15Var.b) != null) {
                    zC = ga0Var.c();
                }
            }
            zC = true;
        }
        return zC;
    }
}
