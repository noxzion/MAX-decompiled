package defpackage;

/* loaded from: classes.dex */
public final class fy2 implements yjc {
    public final /* synthetic */ jy2 X;
    public final jy2 a;
    public final wjc b;
    public final int c;
    public boolean o;

    public fy2(jy2 jy2Var, jy2 jy2Var2, wjc wjcVar, int i) {
        this.X = jy2Var;
        this.a = jy2Var2;
        this.b = wjcVar;
        this.c = i;
    }

    public final void a() {
        if (this.o) {
            return;
        }
        jy2 jy2Var = this.X;
        jn jnVar = jy2Var.Z;
        int[] iArr = jy2Var.b;
        int i = this.c;
        jnVar.n(iArr[i], jy2Var.c[i], 0, null, jy2Var.I0);
        this.o = true;
    }

    public final void b() {
        jy2 jy2Var = this.X;
        boolean[] zArr = jy2Var.o;
        int i = this.c;
        oyb.k(zArr[i]);
        jy2Var.o[i] = false;
    }

    @Override // defpackage.yjc
    public final void c() {
    }

    @Override // defpackage.yjc
    public final boolean d() {
        jy2 jy2Var = this.X;
        return !jy2Var.w() && this.b.s(jy2Var.L0);
    }

    @Override // defpackage.yjc
    public final int e(long j) {
        jy2 jy2Var = this.X;
        if (jy2Var.w()) {
            return 0;
        }
        boolean z = jy2Var.L0;
        wjc wjcVar = this.b;
        int iP = wjcVar.p(j, z);
        uh0 uh0Var = jy2Var.K0;
        if (uh0Var != null) {
            iP = Math.min(iP, uh0Var.d(this.c + 1) - wjcVar.n());
        }
        wjcVar.B(iP);
        if (iP > 0) {
            a();
        }
        return iP;
    }

    @Override // defpackage.yjc
    public final int j(qe4 qe4Var, n24 n24Var, int i) {
        jy2 jy2Var = this.X;
        if (jy2Var.w()) {
            return -3;
        }
        uh0 uh0Var = jy2Var.K0;
        wjc wjcVar = this.b;
        if (uh0Var != null && uh0Var.d(this.c + 1) <= wjcVar.n()) {
            return -3;
        }
        a();
        return wjcVar.x(qe4Var, n24Var, i, jy2Var.L0);
    }
}
