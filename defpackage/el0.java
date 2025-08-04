package defpackage;

/* loaded from: classes.dex */
public final class el0 implements vtc {
    public final long X;
    public final long Y;
    public final long Z;
    public final hl0 a;
    public final long b;
    public final long c = 0;
    public final long o;

    public el0(hl0 hl0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = hl0Var;
        this.b = j;
        this.o = j2;
        this.X = j3;
        this.Y = j4;
        this.Z = j5;
    }

    @Override // defpackage.vtc
    public final boolean c() {
        return true;
    }

    @Override // defpackage.vtc
    public final ttc e(long j) {
        ztc ztcVar = new ztc(j, fl0.b(this.a.a(j), this.c, this.o, this.X, this.Y, this.Z));
        return new ttc(ztcVar, ztcVar);
    }

    @Override // defpackage.vtc
    public final long f() {
        return this.b;
    }
}
