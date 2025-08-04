package defpackage;

/* loaded from: classes.dex */
public final class cje implements yjc {
    public final yjc a;
    public final long b;

    public cje(yjc yjcVar, long j) {
        this.a = yjcVar;
        this.b = j;
    }

    @Override // defpackage.yjc
    public final void c() {
        this.a.c();
    }

    @Override // defpackage.yjc
    public final boolean d() {
        return this.a.d();
    }

    @Override // defpackage.yjc
    public final int e(long j) {
        return this.a.e(j - this.b);
    }

    @Override // defpackage.yjc
    public final int j(qe4 qe4Var, n24 n24Var, int i) {
        int iJ = this.a.j(qe4Var, n24Var, i);
        if (iJ == -4) {
            n24Var.Z += this.b;
        }
        return iJ;
    }
}
