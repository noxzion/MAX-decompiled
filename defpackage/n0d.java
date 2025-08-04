package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class n0d extends f1d {
    public final long D0;
    public final String E0;
    public final List F0;

    public n0d(m0d m0dVar) {
        super(m0dVar);
        this.D0 = m0dVar.l;
        this.E0 = m0dVar.m;
        this.F0 = m0dVar.n;
    }

    @Override // defpackage.f1d, defpackage.c0d
    public final void x() {
        vo8 vo8VarQ;
        i22 i22VarB = b().B(this.c);
        if (i22VarB == null || (vo8VarQ = n().q(this.D0)) == null) {
            return;
        }
        ls8 ls8Var = ls8.DELETED;
        ls8 ls8Var2 = vo8VarQ.z0;
        if (ls8Var2 == ls8Var) {
            return;
        }
        n().x(vo8VarQ, bp8.X);
        d0d d0dVar = this.a;
        if (d0dVar == null) {
            d0dVar = null;
        }
        ((wr4) d0dVar.q.getValue()).a(this.D0, this.c, this.E0, this.F0, ls8.EDITED, null, false);
        ((gy9) a()).D(this.c, this.D0, i22VarB.b.a, vo8VarQ.c, this.E0, vo8VarQ.w0, ls8Var2, vo8VarQ.m() ? (List) vo8VarQ.D0.a : null, false, vo8VarQ.V0);
    }

    @Override // defpackage.f1d
    public final uo8 y() {
        uo8 uo8Var = new uo8();
        String str = this.E0;
        if (!r1g.p(str)) {
            uo8Var.g = str;
        }
        List list = this.F0;
        if (!list.isEmpty()) {
            uo8Var.F = list;
        }
        uo8Var.H = this.C0;
        return uo8Var;
    }
}
