package defpackage;

import android.util.Pair;

/* loaded from: classes.dex */
public final class v59 implements cuc {
    public final long[] a;
    public final long[] b;
    public final long c;

    public v59(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? mze.D(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair d(long j, long[] jArr, long[] jArr2) {
        int iF = mze.f(jArr, j, true);
        long j2 = jArr[iF];
        long j3 = jArr2[iF];
        int i = iF + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // defpackage.cuc
    public final long a() {
        return -1L;
    }

    @Override // defpackage.cuc
    public final long b(long j) {
        return mze.D(((Long) d(j, this.a, this.b).second).longValue());
    }

    @Override // defpackage.utc
    public final boolean c() {
        return true;
    }

    @Override // defpackage.utc
    public final stc e(long j) {
        Pair pairD = d(mze.M(mze.k(j, 0L, this.c)), this.b, this.a);
        ytc ytcVar = new ytc(mze.D(((Long) pairD.first).longValue()), ((Long) pairD.second).longValue());
        return new stc(ytcVar, ytcVar);
    }

    @Override // defpackage.utc
    public final long f() {
        return this.c;
    }
}
