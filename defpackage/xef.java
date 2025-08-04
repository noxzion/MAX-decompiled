package defpackage;

/* loaded from: classes.dex */
public final class xef implements utc {
    public final wef a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public xef(wef wefVar, int i, long j, long j2) {
        this.a = wefVar;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / wefVar.c;
        this.d = j3;
        this.e = mze.J(j3 * i, 1000000L, wefVar.b);
    }

    @Override // defpackage.utc
    public final boolean c() {
        return true;
    }

    @Override // defpackage.utc
    public final stc e(long j) {
        wef wefVar = this.a;
        int i = this.b;
        long j2 = (wefVar.b * j) / (i * 1000000);
        long j3 = this.d - 1;
        long jK = mze.k(j2, 0L, j3);
        int i2 = wefVar.c;
        long j4 = this.c;
        long J = mze.J(jK * i, 1000000L, wefVar.b);
        ytc ytcVar = new ytc(J, (i2 * jK) + j4);
        if (J >= j || jK == j3) {
            return new stc(ytcVar, ytcVar);
        }
        long j5 = jK + 1;
        return new stc(ytcVar, new ytc(mze.J(j5 * i, 1000000L, wefVar.b), (i2 * j5) + j4));
    }

    @Override // defpackage.utc
    public final long f() {
        return this.e;
    }
}
