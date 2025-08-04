package defpackage;

/* loaded from: classes.dex */
public final class a0f implements duc {
    public final int X;
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long o;

    public a0f(long[] jArr, long[] jArr2, long j, long j2, int i) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.o = j2;
        this.X = i;
    }

    @Override // defpackage.duc
    public final long a() {
        return this.o;
    }

    @Override // defpackage.duc
    public final long b(long j) {
        return this.a[oze.f(this.b, j, true)];
    }

    @Override // defpackage.vtc
    public final boolean c() {
        return true;
    }

    @Override // defpackage.vtc
    public final ttc e(long j) {
        long[] jArr = this.a;
        int iF = oze.f(jArr, j, true);
        long j2 = jArr[iF];
        long[] jArr2 = this.b;
        ztc ztcVar = new ztc(j2, jArr2[iF]);
        if (j2 >= j || iF == jArr.length - 1) {
            return new ttc(ztcVar, ztcVar);
        }
        int i = iF + 1;
        return new ttc(ztcVar, new ztc(jArr[i], jArr2[i]));
    }

    @Override // defpackage.vtc
    public final long f() {
        return this.c;
    }

    @Override // defpackage.duc
    public final int h() {
        return this.X;
    }
}
