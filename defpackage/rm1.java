package defpackage;

/* loaded from: classes.dex */
public final class rm1 extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ sm1 o;

    /* JADX WARN: Illegal instructions before constructor call */
    public rm1(sm1 sm1Var, int i) {
        this.c = i;
        switch (i) {
            case 1:
                this.o = sm1Var;
                super(9, (Object) null);
                break;
            default:
                qm1 qm1Var = qm1.b;
                this.o = sm1Var;
                super(9, qm1Var);
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (((qm1) obj) != ((qm1) obj2)) {
                    sm1.F(this.o);
                    break;
                }
                break;
            default:
                pda pdaVarR = (pda) obj2;
                if (!hhd.f((pda) obj, pdaVarR)) {
                    sm1 sm1Var = this.o;
                    if (pdaVarR == null) {
                        pdaVarR = km4.y0.r(sm1Var);
                    }
                    sm1Var.onThemeChanged(pdaVarR);
                    break;
                }
                break;
        }
    }
}
