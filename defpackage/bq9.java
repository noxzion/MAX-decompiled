package defpackage;

/* loaded from: classes2.dex */
public final class bq9 extends gh0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ bq9(zv1 zv1Var, int i) {
        this.a = i;
        this.b = zv1Var;
    }

    @Override // defpackage.gh0, defpackage.zz3
    public final void d() {
        switch (this.a) {
            case 0:
                yv1 yv1Var = this.b;
                if (yv1Var.isActive()) {
                    yv1Var.cancel(new Throwable("Cancelled with fresco pipeline"));
                    break;
                }
                break;
            default:
                yv1 yv1Var2 = this.b;
                if (yv1Var2.isActive()) {
                    yv1Var2.cancel(new Throwable("Cancelled with fresco pipeline"));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.gh0
    public final void e(g0 g0Var) {
        switch (this.a) {
            case 0:
                yv1 yv1Var = this.b;
                if (yv1Var.isActive()) {
                    yv1Var.resumeWith(new kcc(new Throwable("Fetch failed", g0Var.c())));
                    break;
                }
                break;
            default:
                this.b.resumeWith(null);
                break;
        }
    }

    @Override // defpackage.gh0
    public final void f(g0 g0Var) {
        switch (this.a) {
            case 0:
                yv1 yv1Var = this.b;
                if (yv1Var.isActive()) {
                    yv1Var.resumeWith(jue.a);
                    break;
                }
                break;
            default:
                boolean zH = g0Var.h();
                yv1 yv1Var2 = this.b;
                if (!zH) {
                    yv1Var2.resumeWith(null);
                    break;
                } else {
                    e13 e13VarO = e13.o((e13) g0Var.e());
                    if (e13VarO != null) {
                        yv1Var2.resumeWith(e13VarO.e0());
                        break;
                    } else {
                        yv1Var2.resumeWith(null);
                        break;
                    }
                }
        }
    }
}
