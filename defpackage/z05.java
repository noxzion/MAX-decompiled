package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class z05 implements yjc {
    public c15 X;
    public boolean Y;
    public int Z;
    public final xu5 a;
    public long[] c;
    public boolean o;
    public final b2b b = new b2b(17);
    public long w0 = -9223372036854775807L;

    public z05(c15 c15Var, xu5 xu5Var, boolean z) {
        this.a = xu5Var;
        this.X = c15Var;
        this.c = c15Var.b;
        a(c15Var, z);
    }

    public final void a(c15 c15Var, boolean z) {
        int i = this.Z;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.o = z;
        this.X = c15Var;
        long[] jArr = c15Var.b;
        this.c = jArr;
        long j3 = this.w0;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.Z = oze.b(jArr, j2, false);
            }
        } else {
            int iB = oze.b(jArr, j3, true);
            this.Z = iB;
            if (this.o && iB == this.c.length) {
                j = j3;
            }
            this.w0 = j;
        }
    }

    @Override // defpackage.yjc
    public final void c() {
    }

    @Override // defpackage.yjc
    public final boolean d() {
        return true;
    }

    @Override // defpackage.yjc
    public final int e(long j) {
        int iMax = Math.max(this.Z, oze.b(this.c, j, true));
        int i = iMax - this.Z;
        this.Z = iMax;
        return i;
    }

    @Override // defpackage.yjc
    public final int j(qe4 qe4Var, n24 n24Var, int i) throws IOException {
        int i2 = this.Z;
        boolean z = i2 == this.c.length;
        if (z && !this.o) {
            n24Var.b = 4;
            return -4;
        }
        if ((i & 2) != 0 || !this.Y) {
            qe4Var.c = this.a;
            this.Y = true;
            return -5;
        }
        if (z) {
            return -3;
        }
        if ((i & 1) == 0) {
            this.Z = i2 + 1;
        }
        if ((i & 4) == 0) {
            byte[] bArrU = this.b.u(this.X.a[i2]);
            n24Var.x(bArrU.length);
            n24Var.X.put(bArrU);
        }
        n24Var.Z = this.c[i2];
        n24Var.b = 1;
        return -4;
    }
}
