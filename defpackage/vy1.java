package defpackage;

/* loaded from: classes2.dex */
public final class vy1 {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public vy1(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var3;
        this.b = t97Var;
        this.c = t97Var2;
    }

    public final Long a(long j, String str, d10 d10Var) {
        t97 t97Var = this.a;
        bv2 bv2Var = (bv2) t97Var.getValue();
        ((aw2) bv2Var).l().c(j, z52.b);
        if (((aw2) ((bv2) t97Var.getValue())).f(j, new uy1()) == null) {
            return new Long(0L);
        }
        ((tt0) this.c.getValue()).c(new mw2(hr1.o(j), false, false, null, null, 124));
        gy9 gy9Var = (gy9) ((pk) this.b.getValue());
        return new Long(((luf) gy9Var.e.getValue()).b(new wy1(((j2b) gy9Var.z()).a.n(), str, j, d10Var, lp.x(str))));
    }
}
