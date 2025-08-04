package defpackage;

/* loaded from: classes.dex */
public final class n03 implements yjc {
    public final yjc a;
    public boolean b;
    public final /* synthetic */ p03 c;

    public n03(p03 p03Var, yjc yjcVar) {
        this.c = p03Var;
        this.a = yjcVar;
    }

    @Override // defpackage.yjc
    public final void c() {
        this.a.c();
    }

    @Override // defpackage.yjc
    public final boolean d() {
        return !this.c.a() && this.a.d();
    }

    @Override // defpackage.yjc
    public final int e(long j) {
        if (this.c.a()) {
            return -3;
        }
        return this.a.e(j);
    }

    @Override // defpackage.yjc
    public final int j(qe4 qe4Var, n24 n24Var, int i) {
        p03 p03Var = this.c;
        if (p03Var.a()) {
            return -3;
        }
        if (this.b) {
            n24Var.b = 4;
            return -4;
        }
        long jR = p03Var.r();
        int iJ = this.a.j(qe4Var, n24Var, i);
        if (iJ != -5) {
            long j = p03Var.Y;
            if (j == Long.MIN_VALUE || ((iJ != -4 || n24Var.Z < j) && !(iJ == -3 && jR == Long.MIN_VALUE && !n24Var.Y))) {
                return iJ;
            }
            n24Var.v();
            n24Var.b = 4;
            this.b = true;
            return -4;
        }
        xu5 xu5Var = (xu5) qe4Var.c;
        xu5Var.getClass();
        int i2 = xu5Var.F;
        int i3 = xu5Var.E;
        if (i3 != 0 || i2 != 0) {
            if (p03Var.X != 0) {
                i3 = 0;
            }
            if (p03Var.Y != Long.MIN_VALUE) {
                i2 = 0;
            }
            uu5 uu5VarA = xu5Var.a();
            uu5VarA.D = i3;
            uu5VarA.E = i2;
            qe4Var.c = uu5VarA.a();
        }
        return -5;
    }
}
