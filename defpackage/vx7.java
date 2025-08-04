package defpackage;

/* loaded from: classes.dex */
public final class vx7 extends n2 {
    public final /* synthetic */ int b;
    public final qmc c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vx7(ay7 ay7Var, qmc qmcVar, int i) {
        super(ay7Var);
        this.b = i;
        this.c = qmcVar;
    }

    @Override // defpackage.ax7
    public final void g(wx7 wx7Var) {
        switch (this.b) {
            case 0:
                this.a.a(new ux7(wx7Var, this.c, 0));
                break;
            default:
                pn1 pn1Var = new pn1(wx7Var);
                wx7Var.d(pn1Var);
                xi4 xi4VarB = this.c.b(new q36(pn1Var, 8, this.a));
                bw1 bw1Var = (bw1) pn1Var.b;
                bw1Var.getClass();
                bj4.c(bw1Var, xi4VarB);
                break;
        }
    }
}
