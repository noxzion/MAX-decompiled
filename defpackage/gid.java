package defpackage;

/* loaded from: classes.dex */
public final class gid extends th0 {
    public final int D0;
    public final vu5 E0;
    public long F0;
    public boolean G0;

    public gid(oz3 oz3Var, xz3 xz3Var, vu5 vu5Var, int i, Object obj, long j, long j2, long j3, int i2, vu5 vu5Var2) {
        super(oz3Var, xz3Var, vu5Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.D0 = i2;
        this.E0 = vu5Var2;
    }

    @Override // defpackage.fj7
    public final void a() {
    }

    @Override // defpackage.x18
    public final boolean c() {
        return this.G0;
    }

    @Override // defpackage.fj7
    public final void load() {
        ape xp4Var;
        esd esdVar = this.x0;
        afc afcVar = this.B0;
        swb.i(afcVar);
        vjc[] vjcVarArr = (vjc[]) afcVar.b;
        for (vjc vjcVar : vjcVarArr) {
            if (vjcVar.F != 0) {
                vjcVar.F = 0L;
                vjcVar.z = true;
            }
        }
        int i = 0;
        while (true) {
            int[] iArr = (int[]) afcVar.a;
            if (i >= iArr.length) {
                xp4Var = new xp4();
                break;
            }
            if (this.D0 == iArr[i]) {
                xp4Var = vjcVarArr[i];
                break;
            }
            i++;
        }
        ape apeVar = xp4Var;
        apeVar.d(this.E0);
        try {
            long jN = esdVar.N(this.b.b(this.F0));
            if (jN != -1) {
                jN += this.F0;
            }
            iz3 q74Var = new q74(this.x0, this.F0, jN);
            for (int iA = 0; iA != -1; iA = apeVar.a(q74Var, Integer.MAX_VALUE, true)) {
                this.F0 += iA;
            }
            apeVar.b(this.Z, 1, (int) this.F0, 0, null);
            bm3.f(esdVar);
            this.G0 = true;
        } catch (Throwable th) {
            bm3.f(esdVar);
            throw th;
        }
    }
}
