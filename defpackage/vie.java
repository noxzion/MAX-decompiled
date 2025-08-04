package defpackage;

/* loaded from: classes.dex */
public final class vie extends rd4 {
    public final z4b c;
    public final int d;
    public final hbc e;
    public final /* synthetic */ v9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vie(v9 v9Var, ah0 ah0Var, z4b z4bVar, int i) {
        super(ah0Var);
        this.f = v9Var;
        this.c = z4bVar;
        this.d = i;
        this.e = ((ji0) z4bVar).a.i;
    }

    @Override // defpackage.rd4, defpackage.ah0
    public final void f(Throwable th) {
        int i = this.d + 1;
        v9 v9Var = this.f;
        ah0 ah0Var = this.b;
        if (v9Var.c(i, ah0Var, this.c)) {
            return;
        }
        ah0Var.e(th);
    }

    @Override // defpackage.ah0
    public final void h(int i, Object obj) {
        ax4 ax4Var = (ax4) obj;
        ah0 ah0Var = this.b;
        if (ax4Var != null && (ah0.b(i) || vx3.B(ax4Var, this.e))) {
            ah0Var.g(i, ax4Var);
            return;
        }
        if (ah0.a(i)) {
            ax4.d(ax4Var);
            if (this.f.c(this.d + 1, ah0Var, this.c)) {
                return;
            }
            ah0Var.g(1, null);
        }
    }
}
