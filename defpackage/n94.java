package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* loaded from: classes.dex */
public final class n94 implements qe8 {
    public final pd a;
    public nz3 b;
    public s1e c;
    public final long d;
    public final long e;
    public final long f;
    public final float g;
    public final float h;
    public boolean i;

    public n94(Context context, t74 t74Var) {
        f64 f64Var = new f64(context);
        this.b = f64Var;
        smc smcVar = new smc(9);
        this.c = smcVar;
        pd pdVar = new pd();
        pdVar.b = t74Var;
        pdVar.Y = smcVar;
        pdVar.c = new HashMap();
        pdVar.o = new HashMap();
        pdVar.a = true;
        this.a = pdVar;
        if (f64Var != ((nz3) pdVar.X)) {
            pdVar.X = f64Var;
            ((HashMap) pdVar.c).clear();
            ((HashMap) pdVar.o).clear();
        }
        this.d = -9223372036854775807L;
        this.e = -9223372036854775807L;
        this.f = -9223372036854775807L;
        this.g = -3.4028235E38f;
        this.h = -3.4028235E38f;
        this.i = true;
    }

    public static qe8 f(Class cls, nz3 nz3Var) {
        try {
            return (qe8) cls.getConstructor(nz3.class).newInstance(nz3Var);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // defpackage.qe8
    public final qe8 a() {
        oyb.h(null, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        throw null;
    }

    @Override // defpackage.qe8
    public final void b(boolean z) {
        this.i = z;
        pd pdVar = this.a;
        pdVar.a = z;
        ((k75) pdVar.b).k(z);
        Iterator it = ((HashMap) pdVar.o).values().iterator();
        while (it.hasNext()) {
            ((qe8) it.next()).b(z);
        }
    }

    @Override // defpackage.qe8
    public final qe8 c() {
        oyb.h(null, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        throw null;
    }

    @Override // defpackage.qe8
    public final void d(smc smcVar) {
        smcVar.getClass();
        this.c = smcVar;
        pd pdVar = this.a;
        pdVar.Y = smcVar;
        ((k75) pdVar.b).d(smcVar);
        Iterator it = ((HashMap) pdVar.o).values().iterator();
        while (it.hasNext()) {
            ((qe8) it.next()).d(smcVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qe8
    public final zh0 e(l68 l68Var) {
        int i;
        a68 a68Var;
        no4 no4VarU;
        no4 no4Var;
        l68 l68VarA = l68Var;
        int i2 = 1;
        l68VarA.b.getClass();
        String scheme = l68VarA.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        if (Objects.equals(l68VarA.b.b, "application/x-image-uri")) {
            long j = l68VarA.b.i;
            int i3 = oze.a;
            throw null;
        }
        a68 a68Var2 = l68VarA.b;
        int iJ = oze.J(a68Var2.a, a68Var2.b);
        if (l68VarA.b.i != -9223372036854775807L) {
            k75 k75Var = (k75) this.a.b;
            if (k75Var instanceof t74) {
                t74 t74Var = (t74) k75Var;
                synchronized (t74Var) {
                    t74Var.Z = 1;
                }
            }
        }
        try {
            qe8 qe8VarC = this.a.c(iJ);
            x58 x58VarA = l68VarA.c.a();
            z58 z58Var = l68VarA.c;
            if (z58Var.a == -9223372036854775807L) {
                x58VarA.a = this.d;
            }
            if (z58Var.d == -3.4028235E38f) {
                x58VarA.d = this.g;
            }
            if (z58Var.e == -3.4028235E38f) {
                x58VarA.e = this.h;
            }
            if (z58Var.b == -9223372036854775807L) {
                x58VarA.b = this.e;
            }
            if (z58Var.c == -9223372036854775807L) {
                x58VarA.c = this.f;
            }
            z58 z58Var2 = new z58(x58VarA);
            if (!z58Var2.equals(l68VarA.c)) {
                q58 q58VarA = l68Var.a();
                q58VarA.m = z58Var2.a();
                l68VarA = q58VarA.a();
            }
            zh0 zh0VarE = qe8VarC.e(l68VarA);
            ws6 ws6Var = l68VarA.b.g;
            if (!ws6Var.isEmpty()) {
                zh0[] zh0VarArr = new zh0[ws6Var.size() + 1];
                zh0VarArr[0] = zh0VarE;
                int i4 = 0;
                while (i4 < ws6Var.size()) {
                    if (this.i) {
                        uu5 uu5Var = new uu5();
                        uu5Var.m = c49.l(((h68) ws6Var.get(i4)).b);
                        uu5Var.d = ((h68) ws6Var.get(i4)).c;
                        uu5Var.e = ((h68) ws6Var.get(i4)).d;
                        uu5Var.f = ((h68) ws6Var.get(i4)).e;
                        uu5Var.b = ((h68) ws6Var.get(i4)).f;
                        uu5Var.a = ((h68) ws6Var.get(i4)).g;
                        e44 e44Var = new e44(this, i2, new xu5(uu5Var));
                        nz3 nz3Var = this.b;
                        ss8 ss8Var = new ss8(24, e44Var);
                        Object obj = new Object();
                        mk9 mk9Var = new mk9(9);
                        int i5 = i4 + 1;
                        String string = ((h68) ws6Var.get(i4)).a.toString();
                        r58 r58Var = new r58();
                        q44 q44Var = new q44();
                        List listEmptyList = Collections.emptyList();
                        e8c e8cVar = e8c.X;
                        x58 x58Var = new x58();
                        d68 d68Var = d68.d;
                        Uri uri = string == null ? null : Uri.parse(string);
                        oyb.k((((Uri) q44Var.e) == null || ((UUID) q44Var.d) != null) ? i2 : 0);
                        if (uri != null) {
                            a68Var = new a68(uri, null, ((UUID) q44Var.d) != null ? new w58(q44Var) : null, null, listEmptyList, null, e8cVar, null, -9223372036854775807L);
                        } else {
                            a68Var = null;
                        }
                        l68 l68Var2 = new l68("", new v58(r58Var), a68Var, new z58(x58Var), z78.J, d68Var);
                        a68Var.getClass();
                        l68Var2.b.getClass();
                        w58 w58Var = l68Var2.b.c;
                        if (w58Var == null) {
                            no4Var = no4.a;
                        } else {
                            synchronized (obj) {
                                try {
                                    no4VarU = !w58Var.equals(null) ? ydc.u(w58Var) : null;
                                    no4VarU.getClass();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            no4Var = no4VarU;
                        }
                        zh0VarArr[i5] = new dhb(l68Var2, nz3Var, ss8Var, no4Var, mk9Var, 1048576);
                        i = 1;
                    } else {
                        nz3 nz3Var2 = this.b;
                        nz3Var2.getClass();
                        i = 1;
                        zh0VarArr[i4 + 1] = new lid((h68) ws6Var.get(i4), nz3Var2, new mk9(9));
                    }
                    i4 += i;
                    i2 = i;
                }
                zh0VarE = new vm8(zh0VarArr);
            }
            zh0 t03Var = zh0VarE;
            v58 v58Var = l68VarA.e;
            long j2 = v58Var.b;
            if (j2 != 0 || v58Var.d != Long.MIN_VALUE || v58Var.f) {
                t03Var = new t03(t03Var, j2, v58Var.d, !v58Var.g, v58Var.e, v58Var.f);
            }
            l68VarA.b.getClass();
            if (l68VarA.b.d != null) {
                ez3.j0("Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            }
            return t03Var;
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }
}
