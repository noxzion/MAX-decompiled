package defpackage;

/* loaded from: classes.dex */
public final class nr1 extends vh8 {
    public yh7 m;
    public final Object n;

    public nr1(Object obj) {
        this.n = obj;
    }

    @Override // defpackage.yh7
    public final Object d() {
        yh7 yh7Var = this.m;
        return yh7Var == null ? this.n : yh7Var.d();
    }

    @Override // defpackage.vh8
    public final void l(yh7 yh7Var, cw9 cw9Var) {
        throw null;
    }

    public final void m(yh7 yh7Var) {
        uh8 uh8Var;
        yh7 yh7Var2 = this.m;
        if (yh7Var2 != null && (uh8Var = (uh8) this.l.c(yh7Var2)) != null) {
            uh8Var.a.j(uh8Var);
        }
        this.m = yh7Var;
        super.l(yh7Var, new mr1(0, this));
    }
}
