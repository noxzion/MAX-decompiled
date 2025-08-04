package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public final class p0d extends f1d {
    public final long D0;
    public final long E0;
    public final long F0;

    public p0d(o0d o0dVar) {
        super(o0dVar);
        this.D0 = o0dVar.l;
        this.E0 = o0dVar.m;
        this.F0 = o0dVar.n;
    }

    @Override // defpackage.f1d
    public final uo8 y() {
        vo8 vo8VarQ = o().q(this.E0);
        if (d().B(this.D0) != null && vo8VarQ != null) {
            jj7 jj7Var = vo8VarQ.D0;
            int iV = jj7Var.v();
            for (int i = 0; i < iV; i++) {
                o10 o10VarU = jj7Var.u(i);
                if (o10VarU == null) {
                    return null;
                }
                boolean zF = o10VarU.f();
                a10 a10Var = o10VarU.b;
                long j = this.F0;
                if ((zF && a10Var.w0 == j) || ((o10VarU.i() && o10VarU.d.a == j) || ((o10VarU.h() && o10VarU.f.a == j) || (o10VarU.g() && o10VarU.g.a == j)))) {
                    if (o10VarU.f()) {
                        a10 a10VarA = a10Var.b().a();
                        m00 m00VarJ = o10VarU.j();
                        m00VarJ.b = a10VarA;
                        o10VarU = m00VarJ.a();
                    }
                    p10 p10Var = new p10();
                    p10Var.a = Collections.singletonList(o10VarU);
                    jj7 jj7VarC = p10Var.c();
                    String str = o10VarU.g() ? o10VarU.g.b : null;
                    uo8 uo8Var = new uo8();
                    uo8Var.g = str;
                    uo8Var.n = jj7VarC;
                    return uo8Var;
                }
            }
        }
        return null;
    }
}
