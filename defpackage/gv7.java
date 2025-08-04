package defpackage;

/* loaded from: classes.dex */
public final class gv7 implements s88, q88 {
    public s88 X;
    public q88 Y;
    public long Z = -9223372036854775807L;
    public final se8 a;
    public final long b;
    public final l34 c;
    public zh0 o;

    public gv7(se8 se8Var, l34 l34Var, long j) {
        this.a = se8Var;
        this.c = l34Var;
        this.b = j;
    }

    public final void a(se8 se8Var) {
        long j = this.Z;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        zh0 zh0Var = this.o;
        zh0Var.getClass();
        s88 s88VarC = zh0Var.c(se8Var, this.c, j);
        this.X = s88VarC;
        if (this.Y != null) {
            s88VarC.l(this, j);
        }
    }

    @Override // defpackage.kyc
    public final boolean b() {
        s88 s88Var = this.X;
        return s88Var != null && s88Var.b();
    }

    @Override // defpackage.q88
    public final void c(s88 s88Var) {
        q88 q88Var = this.Y;
        int i = oze.a;
        q88Var.c(this);
    }

    public final void d() {
        if (this.X != null) {
            zh0 zh0Var = this.o;
            zh0Var.getClass();
            zh0Var.o(this.X);
        }
    }

    @Override // defpackage.kyc
    public final long f() {
        s88 s88Var = this.X;
        int i = oze.a;
        return s88Var.f();
    }

    @Override // defpackage.s88
    public final long g(g55[] g55VarArr, boolean[] zArr, yjc[] yjcVarArr, boolean[] zArr2, long j) {
        long j2 = this.Z;
        long j3 = (j2 == -9223372036854775807L || j != this.b) ? j : j2;
        this.Z = -9223372036854775807L;
        s88 s88Var = this.X;
        int i = oze.a;
        return s88Var.g(g55VarArr, zArr, yjcVarArr, zArr2, j3);
    }

    @Override // defpackage.s88
    public final long h(long j, xtc xtcVar) {
        s88 s88Var = this.X;
        int i = oze.a;
        return s88Var.h(j, xtcVar);
    }

    @Override // defpackage.s88
    public final void i() {
        s88 s88Var = this.X;
        if (s88Var != null) {
            s88Var.i();
            return;
        }
        zh0 zh0Var = this.o;
        if (zh0Var != null) {
            zh0Var.k();
        }
    }

    @Override // defpackage.iyc
    public final void j(kyc kycVar) {
        q88 q88Var = this.Y;
        int i = oze.a;
        q88Var.j(this);
    }

    @Override // defpackage.s88
    public final long k(long j) {
        s88 s88Var = this.X;
        int i = oze.a;
        return s88Var.k(j);
    }

    @Override // defpackage.s88
    public final void l(q88 q88Var, long j) {
        this.Y = q88Var;
        s88 s88Var = this.X;
        if (s88Var != null) {
            long j2 = this.Z;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            s88Var.l(this, j2);
        }
    }

    @Override // defpackage.kyc
    public final boolean m(qj7 qj7Var) {
        s88 s88Var = this.X;
        return s88Var != null && s88Var.m(qj7Var);
    }

    @Override // defpackage.s88
    public final long o() {
        s88 s88Var = this.X;
        int i = oze.a;
        return s88Var.o();
    }

    @Override // defpackage.s88
    public final woe p() {
        s88 s88Var = this.X;
        int i = oze.a;
        return s88Var.p();
    }

    @Override // defpackage.kyc
    public final long r() {
        s88 s88Var = this.X;
        int i = oze.a;
        return s88Var.r();
    }

    @Override // defpackage.s88
    public final void s(long j, boolean z) {
        s88 s88Var = this.X;
        int i = oze.a;
        s88Var.s(j, z);
    }

    @Override // defpackage.kyc
    public final void u(long j) {
        s88 s88Var = this.X;
        int i = oze.a;
        s88Var.u(j);
    }
}
