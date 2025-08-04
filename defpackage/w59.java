package defpackage;

import android.util.Pair;

/* loaded from: classes.dex */
public final class w59 implements duc {
    public final long[] a;
    public final long[] b;
    public final long c;

    public w59(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? oze.S(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair d(long j, long[] jArr, long[] jArr2) {
        int iF = oze.f(jArr, j, true);
        long j2 = jArr[iF];
        long j3 = jArr2[iF];
        int i = iF + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // defpackage.duc
    public final long a() {
        return -1L;
    }

    @Override // defpackage.duc
    public final long b(long j) {
        return oze.S(((Long) d(j, this.a, this.b).second).longValue());
    }

    @Override // defpackage.vtc
    public final boolean c() {
        return true;
    }

    @Override // defpackage.vtc
    public final ttc e(long j) {
        Pair pairD = d(oze.h0(oze.k(j, 0L, this.c)), this.b, this.a);
        ztc ztcVar = new ztc(oze.S(((Long) pairD.first).longValue()), ((Long) pairD.second).longValue());
        return new ttc(ztcVar, ztcVar);
    }

    @Override // defpackage.vtc
    public final long f() {
        return this.c;
    }

    @Override // defpackage.duc
    public final int h() {
        return -2147483647;
    }
}
