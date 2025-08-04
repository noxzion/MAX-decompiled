package defpackage;

/* loaded from: classes.dex */
public class fe3 implements vtc {
    public final int X;
    public final long Y;
    public final boolean Z;
    public final long a;
    public final long b;
    public final int c;
    public final long o;

    public fe3(long j, long j2, int i, int i2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.X = i;
        this.Z = z;
        if (j == -1) {
            this.o = -1L;
            this.Y = -9223372036854775807L;
        } else {
            long j3 = j - j2;
            this.o = j3;
            this.Y = (Math.max(0L, j3) * 8000000) / i;
        }
    }

    @Override // defpackage.vtc
    public final boolean c() {
        return this.o != -1 || this.Z;
    }

    @Override // defpackage.vtc
    public final ttc e(long j) {
        long j2 = this.o;
        long j3 = this.b;
        if (j2 == -1 && !this.Z) {
            ztc ztcVar = new ztc(0L, j3);
            return new ttc(ztcVar, ztcVar);
        }
        int i = this.X;
        long j4 = this.c;
        long jMin = (((i * j) / 8000000) / j4) * j4;
        if (j2 != -1) {
            jMin = Math.min(jMin, j2 - j4);
        }
        long jMax = Math.max(jMin, 0L) + j3;
        long jMax2 = (Math.max(0L, jMax - j3) * 8000000) / i;
        ztc ztcVar2 = new ztc(jMax2, jMax);
        if (j2 != -1 && jMax2 < j) {
            long j5 = jMax + j4;
            if (j5 < this.a) {
                return new ttc(ztcVar2, new ztc((Math.max(0L, j5 - j3) * 8000000) / i, j5));
            }
        }
        return new ttc(ztcVar2, ztcVar2);
    }

    @Override // defpackage.vtc
    public final long f() {
        return this.Y;
    }
}
