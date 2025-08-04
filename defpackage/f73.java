package defpackage;

/* loaded from: classes.dex */
public final class f73 extends v63 {
    public final /* synthetic */ int a;
    public final v63 b;
    public final qmc c;

    public /* synthetic */ f73(v63 v63Var, qmc qmcVar, int i) {
        this.a = i;
        this.b = v63Var;
        this.c = qmcVar;
    }

    @Override // defpackage.v63
    public final void j(g73 g73Var) {
        switch (this.a) {
            case 0:
                this.b.i(new e73(g73Var, this.c));
                break;
            default:
                e73 e73Var = new e73(g73Var, this.b);
                g73Var.d(e73Var);
                xi4 xi4VarB = this.c.b(e73Var);
                bw1 bw1Var = (bw1) e73Var.c;
                bw1Var.getClass();
                bj4.c(bw1Var, xi4VarB);
                break;
        }
    }
}
