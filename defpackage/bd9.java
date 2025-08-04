package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class bd9 implements of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fd9 b;

    public /* synthetic */ bd9(fd9 fd9Var, int i) {
        this.a = i;
        this.b = fd9Var;
    }

    @Override // defpackage.of3
    public final void accept(Object obj) {
        fd9 fd9Var = this.b;
        switch (this.a) {
            case 0:
                fd9Var.getClass();
                udd.n("fd9", "hideControls");
                o7f o7fVarA = fd9Var.D0.a();
                o7fVarA.a = false;
                p7f p7fVar = new p7f(o7fVarA);
                fd9Var.D0 = p7fVar;
                ((lf9) ((ge9) fd9Var.b)).d(p7fVar);
                ed9 ed9Var = fd9Var.y0;
                if (ed9Var != null) {
                    ed9Var.q(false);
                    break;
                }
                break;
            case 1:
                u2f u2fVar = (u2f) obj;
                d1c d1cVar = fd9Var.F0;
                if (d1cVar != null) {
                    d1cVar.d = u2fVar;
                    udd.q("d1c", "sendVideoRePlayStat");
                    int i = d1cVar.b;
                    d1cVar.f("replay", null, null, null, i == 1, d1cVar.a(), i == 5, i == 3 ? "auto" : null);
                }
                String str = fd9Var.E0.d;
                ((al7) fd9Var.c).r(u2fVar, fd9Var);
                o7f o7fVarA2 = fd9Var.D0.a();
                o7fVarA2.n = u2fVar;
                o7fVarA2.p = null;
                o7fVarA2.q = null;
                p7f p7fVar2 = new p7f(o7fVarA2);
                fd9Var.D0 = p7fVar2;
                lf9 lf9Var = (lf9) ((ge9) fd9Var.b);
                lf9Var.d(p7fVar2);
                fd9Var.n2();
                lf9Var.b(fd9Var);
                break;
            case 2:
                fd9Var.d2((Throwable) obj);
                break;
            case 3:
                fd9Var.getClass();
                o7f o7fVarA3 = fd9Var.D0.a();
                n10 n10Var = fd9Var.E0;
                g2b g2bVar = fd9Var.x0;
                o7fVarA3.h = ete.Z(g2bVar, n10Var);
                p7f p7fVar3 = new p7f(o7fVarA3);
                fd9Var.D0 = p7fVar3;
                ((lf9) ((ge9) fd9Var.b)).d(p7fVar3);
                if (!ete.O(g2bVar, fd9Var.E0)) {
                    tic.b(fd9Var.J0);
                    fd9Var.i2();
                    break;
                }
                break;
            default:
                fd9Var.getClass();
                o7f o7fVarA4 = fd9Var.D0.a();
                al7 al7Var = (al7) fd9Var.c;
                o7fVarA4.k = al7Var.e();
                o7fVarA4.l = al7Var.c();
                o7fVarA4.q = null;
                o7fVarA4.p = null;
                p7f p7fVar4 = new p7f(o7fVarA4);
                fd9Var.D0 = p7fVar4;
                ((lf9) ((ge9) fd9Var.b)).d(p7fVar4);
                break;
        }
    }
}
