package defpackage;

/* loaded from: classes.dex */
public final class tgd extends u2 {
    public final m45 c;
    public final ga3 o;

    public tgd(p35 p35Var) {
        super(2);
        ga3 ga3Var = new ga3(0, false);
        this.o = ga3Var;
        try {
            this.c = new m45(p35Var, this);
            ga3Var.g();
        } catch (Throwable th) {
            this.o.g();
            throw th;
        }
    }

    @Override // defpackage.u2, defpackage.kya
    public final int B() {
        Z1();
        return this.c.B();
    }

    @Override // defpackage.u2, defpackage.kya
    public final int O() {
        Z1();
        return this.c.O();
    }

    @Override // defpackage.u2
    public final uje O1() {
        Z1();
        return this.c.O1();
    }

    @Override // defpackage.u2
    public final void Q1() {
        Z1();
        this.c.s2();
    }

    @Override // defpackage.kya
    public final void Y(boolean z) {
        Z1();
        m45 m45Var = this.c;
        m45Var.s2();
        m45Var.s2();
        int iD = m45Var.M0.d(m45Var.o1.e, z);
        int i = 1;
        if (z && iD != 1) {
            i = 2;
        }
        m45Var.p2(iD, i, z);
    }

    public final void Z1() {
        this.o.b();
    }

    @Override // defpackage.u2, defpackage.kya
    public final long b0() {
        Z1();
        return this.c.b0();
    }

    @Override // defpackage.kya
    public final float e() {
        Z1();
        m45 m45Var = this.c;
        m45Var.s2();
        return m45Var.i1;
    }

    @Override // defpackage.u2, defpackage.kya
    public final int getRepeatMode() {
        Z1();
        m45 m45Var = this.c;
        m45Var.s2();
        return m45Var.R0;
    }

    @Override // defpackage.u2, defpackage.kya, defpackage.fe9
    public final long k() {
        Z1();
        return this.c.k();
    }

    @Override // defpackage.u2, defpackage.kya
    public final boolean n() {
        Z1();
        return this.c.n();
    }

    @Override // defpackage.u2, defpackage.kya
    public final int o0() {
        Z1();
        return this.c.o0();
    }

    @Override // defpackage.u2, defpackage.kya
    public final int p0() {
        Z1();
        return this.c.p0();
    }

    @Override // defpackage.u2, defpackage.kya
    public final long q() {
        Z1();
        return this.c.q();
    }

    @Override // defpackage.u2, defpackage.kya
    public final void r(int i, long j) {
        Z1();
        this.c.r(i, j);
    }
}
