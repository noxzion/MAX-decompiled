package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class dd8 implements ld8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ md8 b;

    public /* synthetic */ dd8(md8 md8Var, int i) {
        this.a = i;
        this.b = md8Var;
    }

    @Override // defpackage.ld8
    public final void b(ic8 ic8Var) {
        switch (this.a) {
            case 0:
                this.b.f.s.K0();
                break;
            case 1:
                cd8 cd8Var = this.b.f;
                if (cd8Var.s.W() != null) {
                    cd8Var.s(ic8Var);
                    cd8Var.e.getClass();
                    swb.A(new p2d(-6));
                    break;
                }
                break;
            case 2:
                this.b.f.s.V();
                break;
            case 3:
                this.b.f.s.D();
                break;
            case 4:
                this.b.f.s.L0();
                break;
            case 5:
                this.b.f.s.prepare();
                break;
            case 6:
                this.b.f.s.stop();
                break;
            case 7:
                cd8 cd8Var2 = this.b.f;
                qza qzaVar = cd8Var2.s;
                if (!oze.c0(qzaVar, cd8Var2.p)) {
                    if (qzaVar != null && qzaVar.t1(1)) {
                        qzaVar.pause();
                        break;
                    }
                } else {
                    oze.I(qzaVar);
                    break;
                }
                break;
            case 8:
                this.b.f.s.J0();
                break;
            case 9:
                this.b.f.s.f0();
                break;
            case 10:
                this.b.f.g(ic8Var, true);
                break;
            default:
                qza qzaVar2 = this.b.f.s;
                if (qzaVar2 != null && qzaVar2.t1(1)) {
                    qzaVar2.pause();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dd8(md8 md8Var, ayb aybVar) {
        this.a = 1;
        this.b = md8Var;
    }
}
