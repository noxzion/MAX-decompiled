package defpackage;

/* loaded from: classes.dex */
public final class ac7 extends yb7 implements dc7 {
    public final pc7 a;
    public final hu3 b;

    public ac7(pc7 pc7Var, hu3 hu3Var) {
        this.a = pc7Var;
        this.b = hu3Var;
        if (pc7Var.d == ob7.a) {
            lp.d(hu3Var);
        }
    }

    @Override // defpackage.ou3
    public final hu3 getCoroutineContext() {
        return this.b;
    }

    @Override // defpackage.dc7
    public final void m(nc7 nc7Var, nb7 nb7Var) {
        pc7 pc7Var = this.a;
        if (pc7Var.d.compareTo(ob7.a) <= 0) {
            pc7Var.f(this);
            lp.d(this.b);
        }
    }
}
