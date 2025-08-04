package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class y05 implements xjc {
    public b15 X;
    public boolean Y;
    public int Z;
    public final vu5 a;
    public long[] c;
    public boolean o;
    public final mn b = new mn(15);
    public long w0 = -9223372036854775807L;

    public y05(b15 b15Var, vu5 vu5Var, boolean z) {
        this.a = vu5Var;
        this.X = b15Var;
        this.c = b15Var.b;
        a(b15Var, z);
    }

    public final void a(b15 b15Var, boolean z) {
        int i = this.Z;
        long j = -9223372036854775807L;
        long j2 = i == 0 ? -9223372036854775807L : this.c[i - 1];
        this.o = z;
        this.X = b15Var;
        long[] jArr = b15Var.b;
        this.c = jArr;
        long j3 = this.w0;
        if (j3 == -9223372036854775807L) {
            if (j2 != -9223372036854775807L) {
                this.Z = mze.b(jArr, j2, false);
            }
        } else {
            int iB = mze.b(jArr, j3, true);
            this.Z = iB;
            if (this.o && iB == this.c.length) {
                j = j3;
            }
            this.w0 = j;
        }
    }

    @Override // defpackage.xjc
    public final void c() {
    }

    @Override // defpackage.xjc
    public final boolean d() {
        return true;
    }

    @Override // defpackage.xjc
    public final int e(long j) {
        int iMax = Math.max(this.Z, mze.b(this.c, j, true));
        int i = iMax - this.Z;
        this.Z = iMax;
        return i;
    }

    @Override // defpackage.xjc
    public final int h(otf otfVar, m24 m24Var, int i) throws IOException {
        int i2 = this.Z;
        boolean z = i2 == this.c.length;
        if (z && !this.o) {
            m24Var.b = 4;
            return -4;
        }
        if ((i & 2) != 0 || !this.Y) {
            otfVar.b = this.a;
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
            byte[] bArrK = this.b.K(this.X.a[i2]);
            m24Var.x(bArrK.length);
            m24Var.o.put(bArrK);
        }
        m24Var.Y = this.c[i2];
        m24Var.b = 1;
        return -4;
    }
}
