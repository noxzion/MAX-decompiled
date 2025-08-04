package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class hxe {
    public final ewe a;
    public final btd b;
    public final qmc c;
    public final nj4 d;

    public hxe(ewe eweVar, btd btdVar, qmc qmcVar, nj4 nj4Var) {
        this.a = eweVar;
        this.d = nj4Var;
        this.b = btdVar;
        this.c = qmcVar;
    }

    public static fwe b(ys8 ys8Var) {
        af8 af8Var = new af8();
        af8Var.d = r1g.p(ys8Var.f) ? ys8Var.a.c : ys8Var.f;
        af8Var.c = ys8Var.b;
        af8Var.b = ys8Var.d;
        af8Var.a = ys8Var.c;
        return new fwe(af8Var);
    }

    public final ov9 a(ys8 ys8Var) {
        au9 au9Var = new au9(ms9.m(ys8Var).e(new gxe(this, 0)), new gxe(this, 1), 3);
        ewe eweVar = this.a;
        Objects.requireNonNull(eweVar);
        return new kt9(au9Var.e(new yve(eweVar, 9)).e(new gxe(this, 3)), z3d.j, new joc(this, 12, ys8Var), z3d.i).o(Long.MAX_VALUE, new gxe(this, 2)).r(this.c);
    }
}
