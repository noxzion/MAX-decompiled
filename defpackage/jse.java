package defpackage;

/* loaded from: classes.dex */
public final class jse implements kl0 {
    public final cke a;
    public final int c;
    public final int o = 112800;
    public final ija b = new ija();

    public jse(int i, cke ckeVar) {
        this.c = i;
        this.a = ckeVar;
    }

    @Override // defpackage.kl0
    public final void c() {
        byte[] bArr = oze.f;
        ija ijaVar = this.b;
        ijaVar.getClass();
        ijaVar.E(bArr.length, bArr);
    }

    @Override // defpackage.kl0
    public final il0 k(r74 r74Var, long j) {
        long j2 = r74Var.o;
        int iMin = (int) Math.min(this.o, r74Var.c - j2);
        ija ijaVar = this.b;
        ijaVar.D(iMin);
        r74Var.r(ijaVar.a, 0, iMin, false);
        int i = ijaVar.c;
        long j3 = -1;
        long j4 = -1;
        long j5 = -9223372036854775807L;
        while (ijaVar.a() >= 188) {
            byte[] bArr = ijaVar.a;
            int i2 = ijaVar.b;
            while (i2 < i && bArr[i2] != 71) {
                i2++;
            }
            int i3 = i2 + 188;
            if (i3 > i) {
                break;
            }
            long jE = xie.E(ijaVar, i2, this.c);
            if (jE != -9223372036854775807L) {
                long jB = this.a.b(jE);
                if (jB > j) {
                    return j5 == -9223372036854775807L ? new il0(-1, jB, j2) : new il0(0, -9223372036854775807L, j2 + j4);
                }
                if (100000 + jB > j) {
                    return new il0(0, -9223372036854775807L, j2 + i2);
                }
                j5 = jB;
                j4 = i2;
            }
            ijaVar.G(i3);
            j3 = i3;
        }
        return j5 != -9223372036854775807L ? new il0(-2, j5, j2 + j3) : il0.e;
    }
}
