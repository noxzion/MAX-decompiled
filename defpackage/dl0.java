package defpackage;

/* loaded from: classes.dex */
public final class dl0 implements utc {
    public final gl0 a;
    public final long b;
    public final long c = 0;
    public final long d;
    public final long e;
    public final long f;
    public final long g;

    public dl0(gl0 gl0Var, long j, long j2, long j3, long j4, long j5) {
        this.a = gl0Var;
        this.b = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = j5;
    }

    @Override // defpackage.utc
    public final boolean c() {
        return true;
    }

    @Override // defpackage.utc
    public final stc e(long j) {
        ytc ytcVar = new ytc(j, fl0.a(this.a.a(j), this.c, this.d, this.e, this.f, this.g));
        return new stc(ytcVar, ytcVar);
    }

    @Override // defpackage.utc
    public final long f() {
        return this.b;
    }
}
