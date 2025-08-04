package defpackage;

/* loaded from: classes.dex */
public final class zze implements cuc {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;

    public zze(long[] jArr, long[] jArr2, long j, long j2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
    }

    @Override // defpackage.cuc
    public final long a() {
        return this.d;
    }

    @Override // defpackage.cuc
    public final long b(long j) {
        return this.a[mze.f(this.b, j, true)];
    }

    @Override // defpackage.utc
    public final boolean c() {
        return true;
    }

    @Override // defpackage.utc
    public final stc e(long j) {
        long[] jArr = this.a;
        int iF = mze.f(jArr, j, true);
        long j2 = jArr[iF];
        long[] jArr2 = this.b;
        ytc ytcVar = new ytc(j2, jArr2[iF]);
        if (j2 >= j || iF == jArr.length - 1) {
            return new stc(ytcVar, ytcVar);
        }
        int i = iF + 1;
        return new stc(ytcVar, new ytc(jArr[i], jArr2[i]));
    }

    @Override // defpackage.utc
    public final long f() {
        return this.c;
    }
}
