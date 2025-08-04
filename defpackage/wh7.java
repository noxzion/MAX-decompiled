package defpackage;

/* loaded from: classes.dex */
public final class wh7 extends xh7 implements dc7 {
    public final nc7 X;
    public final /* synthetic */ yh7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh7(yh7 yh7Var, nc7 nc7Var, cw9 cw9Var) {
        super(yh7Var, cw9Var);
        this.Y = yh7Var;
        this.X = nc7Var;
    }

    @Override // defpackage.xh7
    public final void b() {
        this.X.R().f(this);
    }

    @Override // defpackage.xh7
    public final boolean c(nc7 nc7Var) {
        return this.X == nc7Var;
    }

    @Override // defpackage.xh7
    public final boolean d() {
        return this.X.R().d.a(ob7.o);
    }

    @Override // defpackage.dc7
    public final void m(nc7 nc7Var, nb7 nb7Var) {
        nc7 nc7Var2 = this.X;
        ob7 ob7Var = nc7Var2.R().d;
        if (ob7Var == ob7.a) {
            this.Y.j(this.a);
            return;
        }
        ob7 ob7Var2 = null;
        while (ob7Var2 != ob7Var) {
            a(d());
            ob7Var2 = ob7Var;
            ob7Var = nc7Var2.R().d;
        }
    }
}
