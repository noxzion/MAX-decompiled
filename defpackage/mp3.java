package defpackage;

/* loaded from: classes.dex */
public final class mp3 extends th0 {
    public final int D0;
    public final long E0;
    public final pt0 F0;
    public long G0;
    public volatile boolean H0;
    public boolean I0;

    public mp3(oz3 oz3Var, xz3 xz3Var, vu5 vu5Var, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, pt0 pt0Var) {
        super(oz3Var, xz3Var, vu5Var, i, obj, j, j2, j3, j4, j5);
        this.D0 = i2;
        this.E0 = j6;
        this.F0 = pt0Var;
    }

    @Override // defpackage.fj7
    public final void a() {
        this.H0 = true;
    }

    @Override // defpackage.x18
    public final long b() {
        return this.y0 + this.D0;
    }

    @Override // defpackage.x18
    public final boolean c() {
        return this.I0;
    }

    @Override // defpackage.fj7
    public final void load() {
        if (this.G0 == 0) {
            afc afcVar = this.B0;
            swb.i(afcVar);
            long j = this.E0;
            for (vjc vjcVar : (vjc[]) afcVar.b) {
                if (vjcVar.F != j) {
                    vjcVar.F = j;
                    vjcVar.z = true;
                }
            }
            pt0 pt0Var = this.F0;
            long j2 = this.z0;
            long j3 = j2 == -9223372036854775807L ? -9223372036854775807L : j2 - this.E0;
            long j4 = this.A0;
            pt0Var.b(afcVar, j3, j4 != -9223372036854775807L ? j4 - this.E0 : -9223372036854775807L);
        }
        try {
            xz3 xz3VarB = this.b.b(this.G0);
            esd esdVar = this.x0;
            q74 q74Var = new q74(esdVar, xz3VarB.f, esdVar.N(xz3VarB));
            while (!this.H0) {
                try {
                    int i = this.F0.a.i(q74Var, pt0.y0);
                    swb.h(i != 1);
                    if (!(i == 0)) {
                        break;
                    }
                } finally {
                    this.G0 = q74Var.o - this.b.f;
                }
            }
            bm3.f(this.x0);
            this.I0 = !this.H0;
        } catch (Throwable th) {
            bm3.f(this.x0);
            throw th;
        }
    }
}
