package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public final class i1d extends f1d {
    public final String D0;
    public final o10 E0;
    public final boolean F0;

    public i1d(h1d h1dVar) {
        super(h1dVar);
        this.D0 = h1dVar.m;
        this.E0 = (o10) h1dVar.o;
        this.F0 = h1dVar.n;
    }

    @Override // defpackage.f1d
    public final uo8 y() {
        boolean z = this.F0;
        o10 o10VarA = this.E0;
        if (z) {
            m00 m00VarJ = o10VarA.j();
            m00VarJ.w = c10.b;
            o10VarA = m00VarJ.a();
        }
        p10 p10Var = new p10();
        p10Var.a = Collections.singletonList(o10VarA);
        jj7 jj7VarC = p10Var.c();
        uo8 uo8Var = new uo8();
        uo8Var.n = jj7VarC;
        String str = this.D0;
        if (!r1g.p(str)) {
            uo8Var.g = str;
        }
        uo8Var.F = null;
        return uo8Var;
    }

    @Override // defpackage.f1d
    public final long z(long j, i22 i22Var) {
        long jZ = super.z(j, i22Var);
        if (this.F0) {
            pk pkVarA = a();
            gy9 gy9Var = (gy9) pkVarA;
            gy9.w(gy9Var, new j99(((j2b) gy9Var.z()).a.n(), this.E0.g.b, j));
        }
        return jZ;
    }
}
