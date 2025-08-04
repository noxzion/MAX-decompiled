package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public final class lid extends zh0 {
    public final yz3 h;
    public final nz3 i;
    public final xu5 j;
    public final mk9 l;
    public final did n;
    public final l68 o;
    public cqe p;
    public final long k = -9223372036854775807L;
    public final boolean m = true;

    public lid(h68 h68Var, nz3 nz3Var, mk9 mk9Var) {
        a68 a68Var;
        this.i = nz3Var;
        this.l = mk9Var;
        boolean z = true;
        r58 r58Var = new r58();
        q44 q44Var = new q44();
        List listEmptyList = Collections.emptyList();
        e8c e8cVar = e8c.X;
        x58 x58Var = new x58();
        d68 d68Var = d68.d;
        Uri uri = Uri.EMPTY;
        String string = h68Var.a.toString();
        string.getClass();
        ws6 ws6VarJ = ws6.j(ws6.n(h68Var));
        if (((Uri) q44Var.e) != null && ((UUID) q44Var.d) == null) {
            z = false;
        }
        oyb.k(z);
        if (uri != null) {
            a68Var = new a68(uri, null, ((UUID) q44Var.d) != null ? new w58(q44Var) : null, null, listEmptyList, null, ws6VarJ, null, -9223372036854775807L);
        } else {
            a68Var = null;
        }
        l68 l68Var = new l68(string, new v58(r58Var), a68Var, new z58(x58Var), z78.J, d68Var);
        this.o = l68Var;
        uu5 uu5Var = new uu5();
        String str = h68Var.b;
        uu5Var.m = c49.l(str == null ? "text/x-unknown" : str);
        uu5Var.d = h68Var.c;
        uu5Var.e = h68Var.d;
        uu5Var.f = h68Var.e;
        uu5Var.b = h68Var.f;
        String str2 = h68Var.g;
        uu5Var.a = str2 != null ? str2 : null;
        this.j = new xu5(uu5Var);
        Map mapEmptyMap = Collections.emptyMap();
        Uri uri2 = h68Var.a;
        oyb.m(uri2, "The uri must be set.");
        this.h = new yz3(uri2, 0L, 1, null, mapEmptyMap, 0L, -1L, null, 1, null);
        this.n = new did(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, 0L, 0L, true, false, false, null, l68Var, null);
    }

    @Override // defpackage.zh0
    public final s88 c(se8 se8Var, l34 l34Var, long j) {
        cqe cqeVar = this.p;
        jn jnVarB = b(se8Var);
        return new kid(this.h, this.i, cqeVar, this.j, this.k, this.l, jnVarB, this.m);
    }

    @Override // defpackage.zh0
    public final l68 i() {
        return this.o;
    }

    @Override // defpackage.zh0
    public final void k() {
    }

    @Override // defpackage.zh0
    public final void m(cqe cqeVar) {
        this.p = cqeVar;
        n(this.n);
    }

    @Override // defpackage.zh0
    public final void o(s88 s88Var) {
        ((kid) s88Var).x0.E(null);
    }

    @Override // defpackage.zh0
    public final void q() {
    }
}
