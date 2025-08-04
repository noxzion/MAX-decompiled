package defpackage;

/* loaded from: classes.dex */
public final class sza extends ax5 {
    public final /* synthetic */ int f = 0;
    public final Object g;

    public sza(vje vjeVar, l68 l68Var) {
        super(vjeVar);
        this.g = l68Var;
    }

    @Override // defpackage.ax5, defpackage.vje
    public qje g(int i, qje qjeVar, boolean z) {
        switch (this.f) {
            case 0:
                vje vjeVar = this.e;
                qje qjeVarG = vjeVar.g(i, qjeVar, z);
                if (vjeVar.n(qjeVarG.c, (tje) this.g, 0L).a()) {
                    qjeVarG.j(qjeVar.a, qjeVar.b, qjeVar.c, qjeVar.d, qjeVar.e, w8.g, true);
                } else {
                    qjeVarG.f = true;
                }
                return qjeVarG;
            default:
                return super.g(i, qjeVar, z);
        }
    }

    @Override // defpackage.ax5, defpackage.vje
    public tje n(int i, tje tjeVar, long j) {
        switch (this.f) {
            case 1:
                super.n(i, tjeVar, j);
                l68 l68Var = (l68) this.g;
                tjeVar.c = l68Var;
                a68 a68Var = l68Var.b;
                tjeVar.b = a68Var != null ? a68Var.h : null;
                return tjeVar;
            default:
                return super.n(i, tjeVar, j);
        }
    }

    public sza(vje vjeVar) {
        super(vjeVar);
        this.g = new tje();
    }
}
