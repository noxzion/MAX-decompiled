package defpackage;

/* loaded from: classes.dex */
public final class rv6 implements vtc {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final boolean o;

    public rv6(long j, long[] jArr, long[] jArr2) {
        oyb.d(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.o = z;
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

    @Override // defpackage.vtc
    public final boolean c() {
        return this.o;
    }

    @Override // defpackage.vtc
    public final ttc e(long j) {
        if (!this.o) {
            ztc ztcVar = ztc.c;
            return new ttc(ztcVar, ztcVar);
        }
        long[] jArr = this.b;
        int iF = oze.f(jArr, j, true);
        long j2 = jArr[iF];
        long[] jArr2 = this.a;
        ztc ztcVar2 = new ztc(j2, jArr2[iF]);
        if (j2 == j || iF == jArr.length - 1) {
            return new ttc(ztcVar2, ztcVar2);
        }
        int i = iF + 1;
        return new ttc(ztcVar2, new ztc(jArr[i], jArr2[i]));
    }

    @Override // defpackage.vtc
    public final long f() {
        return this.c;
    }
}
