package defpackage;

/* loaded from: classes.dex */
public final class ivf implements cuc {
    public final long a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final long[] f;

    public ivf(long j, int i, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.f = jArr;
        this.d = j3;
        this.e = j3 != -1 ? j + j3 : -1L;
    }

    @Override // defpackage.cuc
    public final long a() {
        return this.e;
    }

    @Override // defpackage.cuc
    public final long b(long j) {
        long j2 = j - this.a;
        if (!c() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = this.f;
        swb.i(jArr);
        double d = (j2 * 256.0d) / this.d;
        int iF = mze.f(jArr, (long) d, true);
        long j3 = this.c;
        long j4 = (iF * j3) / 100;
        long j5 = jArr[iF];
        int i = iF + 1;
        long j6 = (j3 * i) / 100;
        return Math.round((j5 == (iF == 99 ? 256L : jArr[i]) ? 0.0d : (d - j5) / (r0 - j5)) * (j6 - j4)) + j4;
    }

    @Override // defpackage.utc
    public final boolean c() {
        return this.f != null;
    }

    @Override // defpackage.utc
    public final stc e(long j) {
        double d;
        boolean zC = c();
        int i = this.b;
        long j2 = this.a;
        if (!zC) {
            ytc ytcVar = new ytc(0L, j2 + i);
            return new stc(ytcVar, ytcVar);
        }
        long jK = mze.k(j, 0L, this.c);
        double d2 = (jK * 100.0d) / this.c;
        double d3 = 0.0d;
        if (d2 <= 0.0d) {
            d = 256.0d;
        } else if (d2 >= 100.0d) {
            d = 256.0d;
            d3 = 256.0d;
        } else {
            int i2 = (int) d2;
            long[] jArr = this.f;
            swb.i(jArr);
            double d4 = jArr[i2];
            d3 = (((i2 == 99 ? 256.0d : jArr[i2 + 1]) - d4) * (d2 - i2)) + d4;
            d = 256.0d;
        }
        long j3 = this.d;
        ytc ytcVar2 = new ytc(jK, j2 + mze.k(Math.round((d3 / d) * j3), i, j3 - 1));
        return new stc(ytcVar2, ytcVar2);
    }

    @Override // defpackage.utc
    public final long f() {
        return this.c;
    }
}
