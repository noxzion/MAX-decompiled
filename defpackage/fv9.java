package defpackage;

/* loaded from: classes.dex */
public final class fv9 extends w2 {
    public final v1b b;
    public final long c;

    public fv9(ms9 ms9Var, long j, v1b v1bVar) {
        super(ms9Var);
        this.b = v1bVar;
        this.c = j;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        bw1 bw1Var = new bw1(2);
        bw9Var.d(bw1Var);
        new ev9(bw9Var, this.c, this.b, bw1Var, this.a).a();
    }
}
