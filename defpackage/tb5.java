package defpackage;

/* loaded from: classes2.dex */
public final class tb5 implements zz3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tb5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void e() {
    }

    private final void f(g0 g0Var) {
    }

    @Override // defpackage.zz3
    public final void a(g0 g0Var) {
        switch (this.a) {
            case 0:
                yv1 yv1Var = (yv1) this.b;
                if (!yv1Var.isCancelled() && g0Var.h()) {
                    yv1Var.resumeWith(g0Var.e());
                    break;
                }
                break;
            default:
                boolean zF = g0Var.f();
                pcc pccVar = (pcc) this.b;
                if (!zF) {
                    if (g0Var.h()) {
                        pccVar.getClass();
                        break;
                    }
                } else if (g0Var == pccVar.h) {
                    pccVar.l(null, false, g0Var.a);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.zz3
    public final void b(g0 g0Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                pcc pccVar = (pcc) this.b;
                if (g0Var == pccVar.h) {
                    pccVar.k(g0Var.d());
                    break;
                }
                break;
        }
    }

    @Override // defpackage.zz3
    public final void c(g0 g0Var) {
        switch (this.a) {
            case 0:
                yv1 yv1Var = (yv1) this.b;
                if (yv1Var.isActive()) {
                    Throwable thC = g0Var.c();
                    if (thC == null) {
                        thC = new IllegalStateException("fail");
                    }
                    yv1Var.resumeWith(new kcc(thC));
                    break;
                }
                break;
            default:
                ((pcc) this.b).getClass();
                break;
        }
    }

    @Override // defpackage.zz3
    public final void d() {
        switch (this.a) {
            case 0:
                yv1 yv1Var = (yv1) this.b;
                if (yv1Var.isActive()) {
                    yv1Var.cancel(null);
                    break;
                }
                break;
        }
    }
}
