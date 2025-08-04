package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;
import org.apache.http.protocol.HTTP;

/* loaded from: classes.dex */
public final class hl6 implements m15 {
    public static final List Z = nze.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List w0 = nze.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final e1c X;
    public final gl6 Y;
    public volatile nl6 a;
    public final vhb b;
    public volatile boolean c;
    public final c1c o;

    public hl6(qw9 qw9Var, c1c c1cVar, e1c e1cVar, gl6 gl6Var) {
        this.o = c1cVar;
        this.X = e1cVar;
        this.Y = gl6Var;
        vhb vhbVar = vhb.H2_PRIOR_KNOWLEDGE;
        this.b = qw9Var.H0.contains(vhbVar) ? vhbVar : vhb.HTTP_2;
    }

    @Override // defpackage.m15
    public final tld a(xbc xbcVar) {
        return this.a.g;
    }

    @Override // defpackage.m15
    public final void b() {
        this.a.g().close();
    }

    @Override // defpackage.m15
    public final fjd c(lac lacVar, long j) {
        return this.a.g();
    }

    @Override // defpackage.m15
    public final void cancel() {
        this.c = true;
        nl6 nl6Var = this.a;
        if (nl6Var != null) {
            nl6Var.e(9);
        }
    }

    @Override // defpackage.m15
    public final long d(xbc xbcVar) {
        if (im6.a(xbcVar)) {
            return nze.j(xbcVar);
        }
        return 0L;
    }

    @Override // defpackage.m15
    public final wbc e(boolean z) throws NumberFormatException, IOException {
        ye6 ye6Var;
        nl6 nl6Var = this.a;
        synchronized (nl6Var) {
            nl6Var.i.i();
            while (nl6Var.e.isEmpty() && nl6Var.k == 0) {
                try {
                    nl6Var.k();
                } catch (Throwable th) {
                    nl6Var.i.m();
                    throw th;
                }
            }
            nl6Var.i.m();
            if (!(!nl6Var.e.isEmpty())) {
                IOException iOException = nl6Var.l;
                if (iOException != null) {
                    throw iOException;
                }
                throw new StreamResetException(nl6Var.k);
            }
            ye6Var = (ye6) nl6Var.e.removeFirst();
        }
        vhb vhbVar = this.b;
        ArrayList arrayList = new ArrayList(20);
        int size = ye6Var.size();
        jn jnVarC = null;
        for (int i = 0; i < size; i++) {
            String strB = ye6Var.b(i);
            String strD = ye6Var.d(i);
            if (hhd.f(strB, ":status")) {
                jnVarC = lp.C("HTTP/1.1 " + strD);
            } else if (!w0.contains(strB)) {
                arrayList.add(strB);
                arrayList.add(h0e.B0(strD).toString());
            }
        }
        if (jnVarC == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        wbc wbcVar = new wbc();
        wbcVar.b = vhbVar;
        wbcVar.c = jnVarC.b;
        wbcVar.d = (String) jnVarC.o;
        Object[] array = arrayList.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        xe6 xe6Var = new xe6(0);
        u23.M(xe6Var.a, (String[]) array);
        wbcVar.f = xe6Var;
        if (z && wbcVar.c == 100) {
            return null;
        }
        return wbcVar;
    }

    @Override // defpackage.m15
    public final c1c f() {
        return this.o;
    }

    @Override // defpackage.m15
    public final void g(lac lacVar) throws IOException {
        int i;
        nl6 nl6Var;
        boolean z;
        if (this.a != null) {
            return;
        }
        boolean z2 = lacVar.e != null;
        ye6 ye6Var = lacVar.d;
        ArrayList arrayList = new ArrayList(ye6Var.size() + 4);
        arrayList.add(new re6(re6.f, lacVar.c));
        uu0 uu0Var = re6.g;
        sm6 sm6Var = lacVar.b;
        String strB = sm6Var.b();
        String strD = sm6Var.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new re6(uu0Var, strB));
        String strA = ye6Var.a(HTTP.TARGET_HOST);
        if (strA != null) {
            arrayList.add(new re6(re6.i, strA));
        }
        arrayList.add(new re6(re6.h, sm6Var.b));
        int size = ye6Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strB2 = ye6Var.b(i2);
            Locale locale = Locale.US;
            if (strB2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = strB2.toLowerCase(locale);
            if (!Z.contains(lowerCase) || (lowerCase.equals("te") && hhd.f(ye6Var.d(i2), "trailers"))) {
                arrayList.add(new re6(lowerCase, ye6Var.d(i2)));
            }
        }
        gl6 gl6Var = this.Y;
        boolean z3 = !z2;
        synchronized (gl6Var.N0) {
            synchronized (gl6Var) {
                try {
                    if (gl6Var.Y > 1073741823) {
                        gl6Var.n(8);
                    }
                    if (gl6Var.Z) {
                        throw new ConnectionShutdownException();
                    }
                    i = gl6Var.Y;
                    gl6Var.Y = i + 2;
                    nl6Var = new nl6(i, gl6Var, z3, false, null);
                    z = !z2 || gl6Var.K0 >= gl6Var.L0 || nl6Var.c >= nl6Var.d;
                    if (nl6Var.i()) {
                        gl6Var.c.put(Integer.valueOf(i), nl6Var);
                    }
                } finally {
                }
            }
            ol6 ol6Var = gl6Var.N0;
            synchronized (ol6Var) {
                if (ol6Var.c) {
                    throw new IOException("closed");
                }
                ol6Var.o.d(arrayList);
                long j = ol6Var.a.b;
                long jMin = Math.min(ol6Var.b, j);
                int i3 = j == jMin ? 4 : 0;
                if (z3) {
                    i3 |= 1;
                }
                ol6Var.g(i, (int) jMin, 1, i3);
                ol6Var.X.N(ol6Var.a, jMin);
                if (j > jMin) {
                    ol6Var.U(i, j - jMin);
                }
            }
        }
        if (z) {
            gl6Var.N0.flush();
        }
        this.a = nl6Var;
        if (this.c) {
            this.a.e(9);
            throw new IOException("Canceled");
        }
        ml6 ml6Var = this.a.i;
        long j2 = this.X.d;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ml6Var.g(j2, timeUnit);
        this.a.j.g(this.X.e, timeUnit);
    }

    @Override // defpackage.m15
    public final void h() {
        this.Y.flush();
    }
}
