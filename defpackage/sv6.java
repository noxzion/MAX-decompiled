package defpackage;

/* loaded from: classes.dex */
public final class sv6 implements cuc {
    public final long a;
    public final lq7 b;
    public final lq7 c;
    public long d;

    public sv6(long j, long j2, long j3) {
        this.d = j;
        this.a = j3;
        lq7 lq7Var = new lq7(0);
        this.b = lq7Var;
        lq7 lq7Var2 = new lq7(0);
        this.c = lq7Var2;
        lq7Var.a(0L);
        lq7Var2.a(j2);
    }

    @Override // defpackage.cuc
    public final long a() {
        return this.a;
    }

    @Override // defpackage.cuc
    public final long b(long j) {
        return this.b.b(mze.d(this.c, j));
    }

    @Override // defpackage.utc
    public final boolean c() {
        return true;
    }

    public final boolean d(long j) {
        lq7 lq7Var = this.b;
        return j - lq7Var.b(lq7Var.b - 1) < 100000;
    }

    @Override // defpackage.utc
    public final stc e(long j) {
        lq7 lq7Var = this.b;
        int iD = mze.d(lq7Var, j);
        long jB = lq7Var.b(iD);
        lq7 lq7Var2 = this.c;
        ytc ytcVar = new ytc(jB, lq7Var2.b(iD));
        if (jB == j || iD == lq7Var.b - 1) {
            return new stc(ytcVar, ytcVar);
        }
        int i = iD + 1;
        return new stc(ytcVar, new ytc(lq7Var.b(i), lq7Var2.b(i)));
    }

    @Override // defpackage.utc
    public final long f() {
        return this.d;
    }
}
