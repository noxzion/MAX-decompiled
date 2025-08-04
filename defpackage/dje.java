package defpackage;

/* loaded from: classes.dex */
public final class dje implements s88, q88 {
    public final s88 a;
    public final long b;
    public q88 c;

    public dje(s88 s88Var, long j) {
        this.a = s88Var;
        this.b = j;
    }

    @Override // defpackage.kyc
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.q88
    public final void c(s88 s88Var) {
        q88 q88Var = this.c;
        q88Var.getClass();
        q88Var.c(this);
    }

    @Override // defpackage.kyc
    public final long f() {
        long jF = this.a.f();
        if (jF == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.b + jF;
    }

    @Override // defpackage.s88
    public final long g(g55[] g55VarArr, boolean[] zArr, yjc[] yjcVarArr, boolean[] zArr2, long j) {
        yjc[] yjcVarArr2 = new yjc[yjcVarArr.length];
        int i = 0;
        while (true) {
            yjc yjcVar = null;
            if (i >= yjcVarArr.length) {
                break;
            }
            cje cjeVar = (cje) yjcVarArr[i];
            if (cjeVar != null) {
                yjcVar = cjeVar.a;
            }
            yjcVarArr2[i] = yjcVar;
            i++;
        }
        long j2 = this.b;
        long jG = this.a.g(g55VarArr, zArr, yjcVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < yjcVarArr.length; i2++) {
            yjc yjcVar2 = yjcVarArr2[i2];
            if (yjcVar2 == null) {
                yjcVarArr[i2] = null;
            } else {
                yjc yjcVar3 = yjcVarArr[i2];
                if (yjcVar3 == null || ((cje) yjcVar3).a != yjcVar2) {
                    yjcVarArr[i2] = new cje(yjcVar2, j2);
                }
            }
        }
        return jG + j2;
    }

    @Override // defpackage.s88
    public final long h(long j, xtc xtcVar) {
        long j2 = this.b;
        return this.a.h(j - j2, xtcVar) + j2;
    }

    @Override // defpackage.s88
    public final void i() {
        this.a.i();
    }

    @Override // defpackage.iyc
    public final void j(kyc kycVar) {
        q88 q88Var = this.c;
        q88Var.getClass();
        q88Var.j(this);
    }

    @Override // defpackage.s88
    public final long k(long j) {
        long j2 = this.b;
        return this.a.k(j - j2) + j2;
    }

    @Override // defpackage.s88
    public final void l(q88 q88Var, long j) {
        this.c = q88Var;
        this.a.l(this, j - this.b);
    }

    @Override // defpackage.kyc
    public final boolean m(qj7 qj7Var) {
        pj7 pj7Var = new pj7();
        pj7Var.b = qj7Var.b;
        pj7Var.c = qj7Var.c;
        pj7Var.a = qj7Var.a - this.b;
        return this.a.m(new qj7(pj7Var));
    }

    @Override // defpackage.s88
    public final long o() {
        long jO = this.a.o();
        if (jO == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.b + jO;
    }

    @Override // defpackage.s88
    public final woe p() {
        return this.a.p();
    }

    @Override // defpackage.kyc
    public final long r() {
        long jR = this.a.r();
        if (jR == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.b + jR;
    }

    @Override // defpackage.s88
    public final void s(long j, boolean z) {
        this.a.s(j - this.b, z);
    }

    @Override // defpackage.kyc
    public final void u(long j) {
        this.a.u(j - this.b);
    }
}
