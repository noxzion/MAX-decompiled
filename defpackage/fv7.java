package defpackage;

/* loaded from: classes.dex */
public final class fv7 implements r88, p88 {
    public r88 X;
    public p88 Y;
    public long Z = -9223372036854775807L;
    public final re8 a;
    public final long b;
    public final l34 c;
    public yh0 o;

    public fv7(re8 re8Var, l34 l34Var, long j) {
        this.a = re8Var;
        this.c = l34Var;
        this.b = j;
    }

    @Override // defpackage.r88
    public final long D(long j, wtc wtcVar) {
        r88 r88Var = this.X;
        int i = mze.a;
        return r88Var.D(j, wtcVar);
    }

    @Override // defpackage.jyc
    public final boolean F(long j) {
        r88 r88Var = this.X;
        return r88Var != null && r88Var.F(j);
    }

    @Override // defpackage.r88
    public final void L(p88 p88Var, long j) {
        this.Y = p88Var;
        r88 r88Var = this.X;
        if (r88Var != null) {
            long j2 = this.Z;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            r88Var.L(this, j2);
        }
    }

    @Override // defpackage.r88
    public final long M(f55[] f55VarArr, boolean[] zArr, xjc[] xjcVarArr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.Z;
        if (j3 == -9223372036854775807L || j != this.b) {
            j2 = j;
        } else {
            this.Z = -9223372036854775807L;
            j2 = j3;
        }
        r88 r88Var = this.X;
        int i = mze.a;
        return r88Var.M(f55VarArr, zArr, xjcVarArr, zArr2, j2);
    }

    public final long a(long j) {
        long j2 = this.Z;
        return j2 != -9223372036854775807L ? j2 : j;
    }

    @Override // defpackage.jyc
    public final boolean b() {
        r88 r88Var = this.X;
        return r88Var != null && r88Var.b();
    }

    @Override // defpackage.hyc
    public final void c(jyc jycVar) {
        p88 p88Var = this.Y;
        int i = mze.a;
        p88Var.c(this);
    }

    @Override // defpackage.p88
    public final void d(r88 r88Var) {
        p88 p88Var = this.Y;
        int i = mze.a;
        p88Var.d(this);
    }

    @Override // defpackage.jyc
    public final long f() {
        r88 r88Var = this.X;
        int i = mze.a;
        return r88Var.f();
    }

    @Override // defpackage.r88
    public final void i() {
        r88 r88Var = this.X;
        if (r88Var != null) {
            r88Var.i();
            return;
        }
        yh0 yh0Var = this.o;
        if (yh0Var != null) {
            yh0Var.g();
        }
    }

    @Override // defpackage.r88
    public final long k(long j) {
        r88 r88Var = this.X;
        int i = mze.a;
        return r88Var.k(j);
    }

    @Override // defpackage.r88
    public final long o() {
        r88 r88Var = this.X;
        int i = mze.a;
        return r88Var.o();
    }

    @Override // defpackage.r88
    public final voe p() {
        r88 r88Var = this.X;
        int i = mze.a;
        return r88Var.p();
    }

    @Override // defpackage.jyc
    public final long r() {
        r88 r88Var = this.X;
        int i = mze.a;
        return r88Var.r();
    }

    @Override // defpackage.r88
    public final void s(long j, boolean z) {
        r88 r88Var = this.X;
        int i = mze.a;
        r88Var.s(j, z);
    }

    @Override // defpackage.jyc
    public final void u(long j) {
        r88 r88Var = this.X;
        int i = mze.a;
        r88Var.u(j);
    }
}
