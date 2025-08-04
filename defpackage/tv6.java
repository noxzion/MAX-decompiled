package defpackage;

import java.math.RoundingMode;

/* loaded from: classes.dex */
public final class tv6 implements duc {
    public long X;
    public final long a;
    public final lq7 b;
    public final lq7 c;
    public final int o;

    public tv6(long j, long j2, long j3) {
        this.X = j;
        this.a = j3;
        lq7 lq7Var = new lq7(1);
        this.b = lq7Var;
        lq7 lq7Var2 = new lq7(1);
        this.c = lq7Var2;
        lq7Var.a(0L);
        lq7Var2.a(j2);
        int i = -2147483647;
        if (j == -9223372036854775807L) {
            this.o = -2147483647;
            return;
        }
        long jA0 = oze.a0(j2 - j3, 8L, j, RoundingMode.HALF_UP);
        if (jA0 > 0 && jA0 <= 2147483647L) {
            i = (int) jA0;
        }
        this.o = i;
    }

    @Override // defpackage.duc
    public final long a() {
        return this.a;
    }

    @Override // defpackage.duc
    public final long b(long j) {
        return this.b.b(oze.c(this.c, j));
    }

    @Override // defpackage.vtc
    public final boolean c() {
        return true;
    }

    public final boolean d(long j) {
        lq7 lq7Var = this.b;
        return j - lq7Var.b(lq7Var.b - 1) < 100000;
    }

    @Override // defpackage.vtc
    public final ttc e(long j) {
        lq7 lq7Var = this.b;
        int iC = oze.c(lq7Var, j);
        long jB = lq7Var.b(iC);
        lq7 lq7Var2 = this.c;
        ztc ztcVar = new ztc(jB, lq7Var2.b(iC));
        if (jB == j || iC == lq7Var.b - 1) {
            return new ttc(ztcVar, ztcVar);
        }
        int i = iC + 1;
        return new ttc(ztcVar, new ztc(lq7Var.b(i), lq7Var2.b(i)));
    }

    @Override // defpackage.vtc
    public final long f() {
        return this.X;
    }

    @Override // defpackage.duc
    public final int h() {
        return this.o;
    }
}
