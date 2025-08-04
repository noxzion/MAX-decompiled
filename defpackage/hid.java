package defpackage;

/* loaded from: classes.dex */
public final class hid extends uh0 {
    public final int D0;
    public final xu5 E0;
    public long F0;
    public boolean G0;

    public hid(qz3 qz3Var, yz3 yz3Var, xu5 xu5Var, int i, Object obj, long j, long j2, long j3, int i2, xu5 xu5Var2) {
        super(qz3Var, yz3Var, xu5Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.D0 = i2;
        this.E0 = xu5Var2;
    }

    @Override // defpackage.gj7
    public final void a() {
    }

    @Override // defpackage.y18
    public final boolean c() {
        return this.G0;
    }

    @Override // defpackage.gj7
    public final void load() {
        fsd fsdVar = this.x0;
        otf otfVar = this.B0;
        oyb.l(otfVar);
        for (wjc wjcVar : (wjc[]) otfVar.b) {
            if (wjcVar.F != 0) {
                wjcVar.F = 0L;
                wjcVar.z = true;
            }
        }
        bpe bpeVarN = otfVar.N(this.D0);
        bpeVarN.e(this.E0);
        try {
            long jG = fsdVar.G(this.b.b(this.F0));
            if (jG != -1) {
                jG += this.F0;
            }
            r74 r74Var = new r74(this.x0, this.F0, jG);
            for (int iC = 0; iC != -1; iC = bpeVarN.c(r74Var, Integer.MAX_VALUE, true)) {
                this.F0 += iC;
            }
            bpeVarN.a(this.Z, 1, (int) this.F0, 0, null);
            vx3.i(fsdVar);
            this.G0 = true;
        } catch (Throwable th) {
            vx3.i(fsdVar);
            throw th;
        }
    }
}
