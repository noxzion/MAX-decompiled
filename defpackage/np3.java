package defpackage;

/* loaded from: classes.dex */
public final class np3 extends uh0 {
    public final int D0;
    public final long E0;
    public final ay2 F0;
    public long G0;
    public volatile boolean H0;
    public boolean I0;

    public np3(qz3 qz3Var, yz3 yz3Var, xu5 xu5Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, ay2 ay2Var) {
        super(qz3Var, yz3Var, xu5Var, i, obj, j, j2, j3, j4, j5);
        this.D0 = i2;
        this.E0 = j6;
        this.F0 = ay2Var;
    }

    @Override // defpackage.gj7
    public final void a() {
        this.H0 = true;
    }

    @Override // defpackage.y18
    public final long b() {
        return this.y0 + this.D0;
    }

    @Override // defpackage.y18
    public final boolean c() {
        return this.I0;
    }

    public final void e(otf otfVar) {
        xu5 xu5Var = this.o;
        if (c49.i(xu5Var.m)) {
            int i = xu5Var.I;
            int i2 = xu5Var.J;
            if ((i <= 1 && i2 <= 1) || i == -1 || i2 == -1) {
                return;
            }
            bpe bpeVarN = otfVar.N(4);
            int i3 = i * i2;
            long j = (this.w0 - this.Z) / i3;
            for (int i4 = 1; i4 < i3; i4++) {
                bpeVarN.b(new ija(), 0, 0);
                bpeVarN.a(i4 * j, 0, 0, 0, null);
            }
        }
    }

    @Override // defpackage.gj7
    public final void load() {
        otf otfVar = this.B0;
        oyb.l(otfVar);
        if (this.G0 == 0) {
            long j = this.E0;
            for (wjc wjcVar : (wjc[]) otfVar.b) {
                if (wjcVar.F != j) {
                    wjcVar.F = j;
                    wjcVar.z = true;
                }
            }
            ay2 ay2Var = this.F0;
            long j2 = this.z0;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.E0;
            long j4 = this.A0;
            ((qt0) ay2Var).b(otfVar, j3, j4 == -9223372036854775807L ? -9223372036854775807L : j4 - this.E0);
        }
        try {
            yz3 yz3VarB = this.b.b(this.G0);
            fsd fsdVar = this.x0;
            r74 r74Var = new r74(fsdVar, yz3VarB.f, fsdVar.G(yz3VarB));
            while (!this.H0) {
                try {
                    int iG = ((qt0) this.F0).a.g(r74Var, qt0.z0);
                    oyb.k(iG != 1);
                    if (!(iG == 0)) {
                        break;
                    }
                } finally {
                    this.G0 = r74Var.o - this.b.f;
                }
            }
            e(otfVar);
            this.G0 = r74Var.o - this.b.f;
            vx3.i(this.x0);
            this.I0 = !this.H0;
        } catch (Throwable th) {
            vx3.i(this.x0);
            throw th;
        }
    }
}
