package defpackage;

/* loaded from: classes.dex */
public final class pq0 extends rd4 {
    public final z4b c;
    public final /* synthetic */ bie d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq0(bie bieVar, ah0 ah0Var, z4b z4bVar) {
        super(ah0Var);
        this.d = bieVar;
        this.c = z4bVar;
    }

    @Override // defpackage.rd4, defpackage.ah0
    public final void f(Throwable th) {
        ((y4b) this.d.c).a(this.b, this.c);
    }

    @Override // defpackage.ah0
    public final void h(int i, Object obj) {
        ax4 ax4Var = (ax4) obj;
        z4b z4bVar = this.c;
        tr6 tr6Var = ((ji0) z4bVar).a;
        boolean zA = ah0.a(i);
        boolean zB = vx3.B(ax4Var, tr6Var.i);
        ah0 ah0Var = this.b;
        if (ax4Var != null && (zB || tr6Var.f)) {
            if (zA && zB) {
                ah0Var.g(i, ax4Var);
            } else {
                ah0Var.g(i & (-2), ax4Var);
            }
        }
        if (!zA || zB || tr6Var.g) {
            return;
        }
        ax4.d(ax4Var);
        ((y4b) this.d.c).a(ah0Var, z4bVar);
    }
}
