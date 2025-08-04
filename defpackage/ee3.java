package defpackage;

/* loaded from: classes.dex */
public class ee3 implements utc {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;
    public final boolean g;

    public ee3(long j, long j2, int i, int i2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        this.g = z;
        if (j == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
        } else {
            long j3 = j - j2;
            this.d = j3;
            this.f = (Math.max(0L, j3) * 8000000) / i;
        }
    }

    @Override // defpackage.utc
    public final boolean c() {
        return this.d != -1 || this.g;
    }

    @Override // defpackage.utc
    public final stc e(long j) {
        long j2 = this.d;
        long j3 = this.b;
        if (j2 == -1 && !this.g) {
            ytc ytcVar = new ytc(0L, j3);
            return new stc(ytcVar, ytcVar);
        }
        int i = this.e;
        long j4 = this.c;
        long jMin = (((i * j) / 8000000) / j4) * j4;
        if (j2 != -1) {
            jMin = Math.min(jMin, j2 - j4);
        }
        long jMax = Math.max(jMin, 0L) + j3;
        long jMax2 = (Math.max(0L, jMax - j3) * 8000000) / i;
        ytc ytcVar2 = new ytc(jMax2, jMax);
        if (j2 != -1 && jMax2 < j) {
            long j5 = jMax + j4;
            if (j5 < this.a) {
                return new stc(ytcVar2, new ytc((Math.max(0L, j5 - j3) * 8000000) / i, j5));
            }
        }
        return new stc(ytcVar2, ytcVar2);
    }

    @Override // defpackage.utc
    public final long f() {
        return this.f;
    }
}
