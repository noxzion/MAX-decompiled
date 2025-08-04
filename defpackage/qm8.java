package defpackage;

/* loaded from: classes.dex */
public final class qm8 implements r88, p88 {
    public final r88 a;
    public final long b;
    public p88 c;

    public qm8(r88 r88Var, long j) {
        this.a = r88Var;
        this.b = j;
    }

    @Override // defpackage.r88
    public final long D(long j, wtc wtcVar) {
        long j2 = this.b;
        return this.a.D(j - j2, wtcVar) + j2;
    }

    @Override // defpackage.jyc
    public final boolean F(long j) {
        return this.a.F(j - this.b);
    }

    @Override // defpackage.r88
    public final void L(p88 p88Var, long j) {
        this.c = p88Var;
        this.a.L(this, j - this.b);
    }

    @Override // defpackage.r88
    public final long M(f55[] f55VarArr, boolean[] zArr, xjc[] xjcVarArr, boolean[] zArr2, long j) {
        xjc[] xjcVarArr2 = new xjc[xjcVarArr.length];
        int i = 0;
        while (true) {
            xjc xjcVar = null;
            if (i >= xjcVarArr.length) {
                break;
            }
            rm8 rm8Var = (rm8) xjcVarArr[i];
            if (rm8Var != null) {
                xjcVar = rm8Var.a;
            }
            xjcVarArr2[i] = xjcVar;
            i++;
        }
        long j2 = this.b;
        long jM = this.a.M(f55VarArr, zArr, xjcVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < xjcVarArr.length; i2++) {
            xjc xjcVar2 = xjcVarArr2[i2];
            if (xjcVar2 == null) {
                xjcVarArr[i2] = null;
            } else {
                xjc xjcVar3 = xjcVarArr[i2];
                if (xjcVar3 == null || ((rm8) xjcVar3).a != xjcVar2) {
                    xjcVarArr[i2] = new rm8(xjcVar2, j2);
                }
            }
        }
        return jM + j2;
    }

    @Override // defpackage.jyc
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.hyc
    public final void c(jyc jycVar) {
        p88 p88Var = this.c;
        p88Var.getClass();
        p88Var.c(this);
    }

    @Override // defpackage.p88
    public final void d(r88 r88Var) {
        p88 p88Var = this.c;
        p88Var.getClass();
        p88Var.d(this);
    }

    @Override // defpackage.jyc
    public final long f() {
        long jF = this.a.f();
        if (jF == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.b + jF;
    }

    @Override // defpackage.r88
    public final void i() {
        this.a.i();
    }

    @Override // defpackage.r88
    public final long k(long j) {
        long j2 = this.b;
        return this.a.k(j - j2) + j2;
    }

    @Override // defpackage.r88
    public final long o() {
        long jO = this.a.o();
        if (jO == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.b + jO;
    }

    @Override // defpackage.r88
    public final voe p() {
        return this.a.p();
    }

    @Override // defpackage.jyc
    public final long r() {
        long jR = this.a.r();
        if (jR == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.b + jR;
    }

    @Override // defpackage.r88
    public final void s(long j, boolean z) {
        this.a.s(j - this.b, z);
    }

    @Override // defpackage.jyc
    public final void u(long j) {
        this.a.u(j - this.b);
    }
}
