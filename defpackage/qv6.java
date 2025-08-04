package defpackage;

/* loaded from: classes.dex */
public final class qv6 implements utc {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final boolean d;

    public qv6(long j, long[] jArr, long[] jArr2) {
        swb.e(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.d = z;
        if (!z || jArr2[0] <= 0) {
            this.a = jArr;
            this.b = jArr2;
        } else {
            int i = length + 1;
            long[] jArr3 = new long[i];
            this.a = jArr3;
            long[] jArr4 = new long[i];
            this.b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.c = j;
    }

    @Override // defpackage.utc
    public final boolean c() {
        return this.d;
    }

    @Override // defpackage.utc
    public final stc e(long j) {
        if (!this.d) {
            ytc ytcVar = ytc.c;
            return new stc(ytcVar, ytcVar);
        }
        long[] jArr = this.b;
        int iF = mze.f(jArr, j, true);
        long j2 = jArr[iF];
        long[] jArr2 = this.a;
        ytc ytcVar2 = new ytc(j2, jArr2[iF]);
        if (j2 == j || iF == jArr.length - 1) {
            return new stc(ytcVar2, ytcVar2);
        }
        int i = iF + 1;
        return new stc(ytcVar2, new ytc(jArr[i], jArr2[i]));
    }

    @Override // defpackage.utc
    public final long f() {
        return this.c;
    }
}
