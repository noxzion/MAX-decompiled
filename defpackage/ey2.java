package defpackage;

/* loaded from: classes.dex */
public final class ey2 implements xjc {
    public final /* synthetic */ iy2 X;
    public final iy2 a;
    public final vjc b;
    public final int c;
    public boolean o;

    public ey2(iy2 iy2Var, iy2 iy2Var2, vjc vjcVar, int i) {
        this.X = iy2Var;
        this.a = iy2Var2;
        this.b = vjcVar;
        this.c = i;
    }

    public final void a() {
        if (this.o) {
            return;
        }
        iy2 iy2Var = this.X;
        af8 af8Var = iy2Var.Z;
        int[] iArr = iy2Var.b;
        int i = this.c;
        af8Var.b(iArr[i], iy2Var.c[i], 0, null, iy2Var.I0);
        this.o = true;
    }

    @Override // defpackage.xjc
    public final void c() {
    }

    @Override // defpackage.xjc
    public final boolean d() {
        iy2 iy2Var = this.X;
        return !iy2Var.n() && this.b.t(iy2Var.L0);
    }

    @Override // defpackage.xjc
    public final int e(long j) {
        iy2 iy2Var = this.X;
        if (iy2Var.n()) {
            return 0;
        }
        boolean z = iy2Var.L0;
        vjc vjcVar = this.b;
        int iQ = vjcVar.q(j, z);
        th0 th0Var = iy2Var.K0;
        if (th0Var != null) {
            iQ = Math.min(iQ, th0Var.d(this.c + 1) - vjcVar.o());
        }
        vjcVar.B(iQ);
        if (iQ > 0) {
            a();
        }
        return iQ;
    }

    @Override // defpackage.xjc
    public final int h(otf otfVar, m24 m24Var, int i) {
        iy2 iy2Var = this.X;
        if (iy2Var.n()) {
            return -3;
        }
        th0 th0Var = iy2Var.K0;
        vjc vjcVar = this.b;
        if (th0Var != null && th0Var.d(this.c + 1) <= vjcVar.o()) {
            return -3;
        }
        a();
        return vjcVar.y(otfVar, m24Var, i, iy2Var.L0);
    }
}
