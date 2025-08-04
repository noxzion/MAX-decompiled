package defpackage;

import com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException;

/* loaded from: classes.dex */
public final class o03 implements r88, p88 {
    public long X;
    public long Y;
    public ClippingMediaSource$IllegalClippingException Z;
    public final r88 a;
    public p88 b;
    public m03[] c = new m03[0];
    public long o;

    public o03(r88 r88Var, boolean z, long j, long j2) {
        this.a = r88Var;
        this.o = z ? j : -9223372036854775807L;
        this.X = j;
        this.Y = j2;
    }

    @Override // defpackage.r88
    public final long D(long j, wtc wtcVar) {
        long j2 = this.X;
        if (j == j2) {
            return j2;
        }
        long jK = mze.k(wtcVar.a, 0L, j - j2);
        long j3 = this.Y;
        long jK2 = mze.k(wtcVar.b, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        if (jK != wtcVar.a || jK2 != wtcVar.b) {
            wtcVar = new wtc(jK, jK2);
        }
        return this.a.D(j, wtcVar);
    }

    @Override // defpackage.jyc
    public final boolean F(long j) {
        return this.a.F(j);
    }

    @Override // defpackage.r88
    public final void L(p88 p88Var, long j) {
        this.b = p88Var;
        this.a.L(this, j);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:69:0x00e4. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0124  */
    @Override // defpackage.r88
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long M(defpackage.f55[] r16, boolean[] r17, defpackage.xjc[] r18, boolean[] r19, long r20) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o03.M(f55[], boolean[], xjc[], boolean[], long):long");
    }

    public final boolean a() {
        return this.o != -9223372036854775807L;
    }

    @Override // defpackage.jyc
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.hyc
    public final void c(jyc jycVar) {
        p88 p88Var = this.b;
        p88Var.getClass();
        p88Var.c(this);
    }

    @Override // defpackage.p88
    public final void d(r88 r88Var) {
        if (this.Z != null) {
            return;
        }
        p88 p88Var = this.b;
        p88Var.getClass();
        p88Var.d(this);
    }

    @Override // defpackage.jyc
    public final long f() {
        long jF = this.a.f();
        if (jF != Long.MIN_VALUE) {
            long j = this.Y;
            if (j == Long.MIN_VALUE || jF < j) {
                return jF;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.r88
    public final void i() throws ClippingMediaSource$IllegalClippingException {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.Z;
        if (clippingMediaSource$IllegalClippingException != null) {
            throw clippingMediaSource$IllegalClippingException;
        }
        this.a.i();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // defpackage.r88
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long k(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.o = r0
            m03[] r0 = r5.c
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L17
            r4 = r0[r3]
            if (r4 == 0) goto L14
            r4.b = r2
        L14:
            int r3 = r3 + 1
            goto Lc
        L17:
            r88 r0 = r5.a
            long r0 = r0.k(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L33
            long r6 = r5.X
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L34
            long r5 = r5.Y
            r3 = -9223372036854775808
            int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r7 == 0) goto L33
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 > 0) goto L34
        L33:
            r2 = 1
        L34:
            defpackage.swb.h(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o03.k(long):long");
    }

    @Override // defpackage.r88
    public final long o() {
        if (a()) {
            long j = this.o;
            this.o = -9223372036854775807L;
            long jO = o();
            return jO != -9223372036854775807L ? jO : j;
        }
        long jO2 = this.a.o();
        if (jO2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        swb.h(jO2 >= this.X);
        long j2 = this.Y;
        swb.h(j2 == Long.MIN_VALUE || jO2 <= j2);
        return jO2;
    }

    @Override // defpackage.r88
    public final voe p() {
        return this.a.p();
    }

    @Override // defpackage.jyc
    public final long r() {
        long jR = this.a.r();
        if (jR != Long.MIN_VALUE) {
            long j = this.Y;
            if (j == Long.MIN_VALUE || jR < j) {
                return jR;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.r88
    public final void s(long j, boolean z) {
        this.a.s(j, z);
    }

    @Override // defpackage.jyc
    public final void u(long j) {
        this.a.u(j);
    }
}
