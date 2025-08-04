package defpackage;

/* loaded from: classes.dex */
public final class m03 implements xjc {
    public final xjc a;
    public boolean b;
    public final /* synthetic */ o03 c;

    public m03(o03 o03Var, xjc xjcVar) {
        this.c = o03Var;
        this.a = xjcVar;
    }

    @Override // defpackage.xjc
    public final void c() {
        this.a.c();
    }

    @Override // defpackage.xjc
    public final boolean d() {
        return !this.c.a() && this.a.d();
    }

    @Override // defpackage.xjc
    public final int e(long j) {
        if (this.c.a()) {
            return -3;
        }
        return this.a.e(j);
    }

    @Override // defpackage.xjc
    public final int h(otf otfVar, m24 m24Var, int i) {
        o03 o03Var = this.c;
        if (o03Var.a()) {
            return -3;
        }
        if (this.b) {
            m24Var.b = 4;
            return -4;
        }
        int iH = this.a.h(otfVar, m24Var, i);
        if (iH != -5) {
            long j = o03Var.Y;
            if (j == Long.MIN_VALUE || ((iH != -4 || m24Var.Y < j) && !(iH == -3 && o03Var.r() == Long.MIN_VALUE && !m24Var.X))) {
                return iH;
            }
            m24Var.v();
            m24Var.b = 4;
            this.b = true;
            return -4;
        }
        vu5 vu5Var = (vu5) otfVar.b;
        vu5Var.getClass();
        int i2 = vu5Var.R0;
        int i3 = vu5Var.Q0;
        if (i3 != 0 || i2 != 0) {
            if (o03Var.X != 0) {
                i3 = 0;
            }
            if (o03Var.Y != Long.MIN_VALUE) {
                i2 = 0;
            }
            tu5 tu5VarA = vu5Var.a();
            tu5VarA.A = i3;
            tu5VarA.B = i2;
            otfVar.b = tu5VarA.a();
        }
        return -5;
    }
}
