package defpackage;

/* loaded from: classes.dex */
public final class nu9 extends w2 {
    public final qmc b;
    public final int c;

    public nu9(nv9 nv9Var, qmc qmcVar, int i) {
        super(nv9Var);
        this.b = qmcVar;
        this.c = i;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        qmc qmcVar = this.b;
        boolean z = qmcVar instanceof xpe;
        nv9 nv9Var = this.a;
        if (z) {
            nv9Var.a(bw9Var);
        } else {
            nv9Var.a(new mu9(bw9Var, qmcVar.a(), this.c));
        }
    }
}
