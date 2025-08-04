package defpackage;

import java.math.RoundingMode;

/* loaded from: classes.dex */
public final class yef implements vtc {
    public final long X;
    public final wef a;
    public final int b;
    public final long c;
    public final long o;

    public yef(wef wefVar, int i, long j, long j2) {
        this.a = wefVar;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / wefVar.c;
        this.o = j3;
        this.X = d(j3);
    }

    @Override // defpackage.vtc
    public final boolean c() {
        return true;
    }

    public final long d(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        int i = oze.a;
        return oze.a0(j2, 1000000L, j3, RoundingMode.FLOOR);
    }

    @Override // defpackage.vtc
    public final ttc e(long j) {
        wef wefVar = this.a;
        long j2 = this.o;
        long jK = oze.k((wefVar.b * j) / (this.b * 1000000), 0L, j2 - 1);
        long j3 = this.c;
        long jD = d(jK);
        ztc ztcVar = new ztc(jD, (wefVar.c * jK) + j3);
        if (jD >= j || jK == j2 - 1) {
            return new ttc(ztcVar, ztcVar);
        }
        long j4 = jK + 1;
        return new ttc(ztcVar, new ztc(d(j4), (wefVar.c * j4) + j3));
    }

    @Override // defpackage.vtc
    public final long f() {
        return this.X;
    }
}
