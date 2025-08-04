package defpackage;

/* loaded from: classes.dex */
public final class yhd extends dhd {
    public final /* synthetic */ int a;
    public final dhd b;
    public final qmc c;

    public /* synthetic */ yhd(dhd dhdVar, qmc qmcVar, int i) {
        this.a = i;
        this.b = dhdVar;
        this.c = qmcVar;
    }

    @Override // defpackage.dhd
    public final void l(zhd zhdVar) {
        switch (this.a) {
            case 0:
                this.b.k(new ux7(zhdVar, this.c, 1));
                break;
            default:
                e73 e73Var = new e73(zhdVar, this.b);
                zhdVar.d(e73Var);
                xi4 xi4VarB = this.c.b(e73Var);
                bw1 bw1Var = (bw1) e73Var.c;
                bw1Var.getClass();
                bj4.c(bw1Var, xi4VarB);
                break;
        }
    }
}
