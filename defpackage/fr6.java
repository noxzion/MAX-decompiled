package defpackage;

import android.net.Uri;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class fr6 {
    public static final CancellationException l = new CancellationException("Prefetching is not enabled");
    public final f5b a;
    public final o3e b;
    public final o3e c;
    public final xw5 d;
    public final ww5 e;
    public final el8 f;
    public final el8 g;
    public final m54 h;
    public final o3e i;
    public final AtomicLong j = new AtomicLong();
    public final hr6 k;

    static {
        new CancellationException("ImageRequest is null");
        new CancellationException("Modified URL is null");
    }

    public fr6(f5b f5bVar, Set set, Set set2, t3e t3eVar, qe4 qe4Var, qe4 qe4Var2, o3e o3eVar, m54 m54Var, o3e o3eVar2, hr6 hr6Var) {
        this.a = f5bVar;
        this.b = t3eVar;
        this.c = o3eVar;
        this.d = new xw5(set);
        this.e = new ww5(set2);
        this.f = qe4Var;
        this.g = qe4Var2;
        this.h = m54Var;
        this.i = o3eVar2;
        this.k = hr6Var;
    }

    public final g0 a(tr6 tr6Var, Object obj) {
        return b(tr6Var, obj, null, null, null);
    }

    public final g0 b(tr6 tr6Var, Object obj, sr6 sr6Var, tac tacVar, String str) {
        if (tr6Var == null) {
            return wx3.o(new NullPointerException());
        }
        try {
            y4b y4bVarC = this.a.c(tr6Var);
            if (sr6Var == null) {
                sr6Var = sr6.FULL_FETCH;
            }
            return h(y4bVarC, tr6Var, sr6Var, obj, tacVar, str);
        } catch (Exception e) {
            return wx3.o(e);
        }
    }

    public final g0 c(tr6 tr6Var) {
        if (tr6Var.b == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        try {
            y4b y4bVarE = this.a.e(tr6Var);
            if (tr6Var.i != null) {
                ur6 ur6VarB = ur6.b(tr6Var);
                ur6VarB.d = null;
                tr6Var = ur6VarB.a();
            }
            return h(y4bVarE, tr6Var, sr6.FULL_FETCH, null, null, null);
        } catch (Exception e) {
            return wx3.o(e);
        }
    }

    public final zm0 d(tr6 tr6Var, m18 m18Var) {
        n06.s();
        k1b k1bVar = tr6Var.q;
        m54 m54Var = this.h;
        return k1bVar != null ? m54Var.r(tr6Var, m18Var) : m54Var.l(tr6Var, m18Var);
    }

    public final xw5 e(tr6 tr6Var, tac tacVar) {
        if (tr6Var == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        xw5 xw5Var = this.d;
        tac tacVar2 = tr6Var.r;
        return tacVar == null ? tacVar2 == null ? xw5Var : new xw5(xw5Var, tacVar2) : tacVar2 == null ? new xw5(xw5Var, tacVar) : new xw5(xw5Var, tacVar, tacVar2);
    }

    public final g0 f(tr6 tr6Var, m18 m18Var) {
        n06.s();
        u3b u3bVar = u3b.b;
        CancellationException cancellationException = l;
        o3e o3eVar = this.i;
        hr6 hr6Var = this.k;
        if (!((Boolean) this.b.get()).booleanValue()) {
            return wx3.o(cancellationException);
        }
        try {
            hr6Var.v.getClass();
            if (tr6Var == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            Boolean bool = tr6Var.p;
            boolean zBooleanValue = bool != null ? !bool.booleanValue() : ((Boolean) o3eVar.get()).booleanValue();
            f5b f5bVar = this.a;
            return i(zBooleanValue ? f5bVar.d(tr6Var) : f5bVar.b(tr6Var), tr6Var, m18Var, u3bVar);
        } catch (Exception e) {
            return wx3.o(e);
        }
    }

    public final g0 g(tr6 tr6Var) {
        u3b u3bVar = u3b.c;
        if (!((Boolean) this.b.get()).booleanValue()) {
            return wx3.o(l);
        }
        if (tr6Var == null) {
            return wx3.o(new NullPointerException("imageRequest is null"));
        }
        try {
            return i(this.a.d(tr6Var), tr6Var, null, u3bVar);
        } catch (Exception e) {
            return wx3.o(e);
        }
    }

    public final g0 h(y4b y4bVar, tr6 tr6Var, sr6 sr6Var, Object obj, tac tacVar, String str) {
        n06.s();
        wz6 wz6Var = new wz6(e(tr6Var, tacVar), this.e);
        try {
            sr6 sr6Var2 = tr6Var.l;
            d4d d4dVar = new d4d(tr6Var, String.valueOf(this.j.getAndIncrement()), str, wz6Var, obj, sr6Var2.a > sr6Var.a ? sr6Var2 : sr6Var, false, tr6Var.e || !fye.e(tr6Var.b), tr6Var.k, this.k);
            n06.s();
            c13 c13Var = new c13(y4bVar, d4dVar, wz6Var, 0);
            n06.s();
            return c13Var;
        } catch (Exception e) {
            return wx3.o(e);
        }
    }

    public final g0 i(y4b y4bVar, tr6 tr6Var, m18 m18Var, u3b u3bVar) throws NumberFormatException {
        tr6 tr6VarA = tr6Var;
        sr6 sr6Var = sr6.FULL_FETCH;
        wz6 wz6Var = new wz6(e(tr6VarA, null), this.e);
        Uri uri = tr6VarA.b;
        if (!uri.equals(uri)) {
            ur6 ur6VarB = ur6.b(tr6Var);
            ur6VarB.a = uri;
            tr6VarA = ur6VarB.a();
        }
        tr6 tr6Var2 = tr6VarA;
        try {
            sr6 sr6Var2 = tr6Var2.l;
            sr6 sr6Var3 = sr6Var2.a > 1 ? sr6Var2 : sr6Var;
            String strValueOf = String.valueOf(this.j.getAndIncrement());
            hr6 hr6Var = this.k;
            di9 di9Var = hr6Var.v;
            return new c13(y4bVar, new d4d(tr6Var2, strValueOf, null, wz6Var, m18Var, sr6Var3, true, false, u3bVar, hr6Var), wz6Var, 1);
        } catch (Exception e) {
            return wx3.o(e);
        }
    }
}
