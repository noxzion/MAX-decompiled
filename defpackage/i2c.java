package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class i2c {
    public final t52 a;
    public final di3 b;
    public final qmc c;

    public i2c(t52 t52Var, di3 di3Var, qmc qmcVar) {
        this.a = t52Var;
        this.b = di3Var;
        this.c = qmcVar;
    }

    public final List a() {
        List listD = this.a.D(t52.I);
        udd.q("i2c", "getRecentContacts:");
        return (List) new ts9(new au9(new au9(new ps9(ms9.j(listD), new h2c(this, 1), 1).v().n(), new mb1(14, new xb4(16)), 3), z3d.g, 2).i(new lpa(7), Integer.MAX_VALUE), new lpa(5)).s(10).v().n().i(new ph0(this, listD), Integer.MAX_VALUE).v().e();
    }

    public final List b() {
        int i = 6;
        int i2 = 2;
        int i3 = 3;
        n73 n73Var = new n73(i3, new nv9[]{new au9(new ps9(ms9.j(this.a.D(t52.I)), new h2c(this, i2), 1), new lpa(i), i3), new au9(new ps9(new ps9(ms9.j(this.b.j(di3.r, di3.t)), new h2c(this, i), 1), new h2c(this, 0), 1), new lpa(8), i3)});
        ns7 ns7Var = z3d.g;
        return (List) new au9(new au9(new au9(n73Var.i(ns7Var, 2).v().n(), new mb1(14, c36.a), i3), ns7Var, i2).s(10), new lpa(10), i3).v().e();
    }
}
