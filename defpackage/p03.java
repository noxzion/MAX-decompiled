package defpackage;

import androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException;

/* loaded from: classes.dex */
public final class p03 implements s88, q88 {
    public long X;
    public long Y;
    public ClippingMediaSource$IllegalClippingException Z;
    public final s88 a;
    public q88 b;
    public n03[] c = new n03[0];
    public long o;

    public p03(s88 s88Var, boolean z, long j, long j2) {
        this.a = s88Var;
        this.o = z ? j : -9223372036854775807L;
        this.X = j;
        this.Y = j2;
    }

    public final boolean a() {
        return this.o != -9223372036854775807L;
    }

    @Override // defpackage.kyc
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.q88
    public final void c(s88 s88Var) {
        if (this.Z != null) {
            return;
        }
        q88 q88Var = this.b;
        q88Var.getClass();
        q88Var.c(this);
    }

    @Override // defpackage.kyc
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

    /* JADX WARN: Failed to find 'out' block for switch in B:69:0x00e4. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0124  */
    @Override // defpackage.s88
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long g(defpackage.g55[] r16, boolean[] r17, defpackage.yjc[] r18, boolean[] r19, long r20) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p03.g(g55[], boolean[], yjc[], boolean[], long):long");
    }

    @Override // defpackage.s88
    public final long h(long j, xtc xtcVar) {
        long j2 = this.X;
        if (j == j2) {
            return j2;
        }
        long jK = oze.k(xtcVar.a, 0L, j - j2);
        long j3 = this.Y;
        long jK2 = oze.k(xtcVar.b, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        if (jK != xtcVar.a || jK2 != xtcVar.b) {
            xtcVar = new xtc(jK, jK2);
        }
        return this.a.h(j, xtcVar);
    }

    @Override // defpackage.s88
    public final void i() throws ClippingMediaSource$IllegalClippingException {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.Z;
        if (clippingMediaSource$IllegalClippingException != null) {
            throw clippingMediaSource$IllegalClippingException;
        }
        this.a.i();
    }

    @Override // defpackage.iyc
    public final void j(kyc kycVar) {
        q88 q88Var = this.b;
        q88Var.getClass();
        q88Var.j(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // defpackage.s88
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long k(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.o = r0
            n03[] r0 = r5.c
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
            s88 r0 = r5.a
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
            defpackage.oyb.k(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p03.k(long):long");
    }

    @Override // defpackage.s88
    public final void l(q88 q88Var, long j) {
        this.b = q88Var;
        this.a.l(this, j);
    }

    @Override // defpackage.kyc
    public final boolean m(qj7 qj7Var) {
        return this.a.m(qj7Var);
    }

    @Override // defpackage.s88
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
        oyb.k(jO2 >= this.X);
        long j2 = this.Y;
        oyb.k(j2 == Long.MIN_VALUE || jO2 <= j2);
        return jO2;
    }

    @Override // defpackage.s88
    public final woe p() {
        return this.a.p();
    }

    @Override // defpackage.kyc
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

    @Override // defpackage.s88
    public final void s(long j, boolean z) {
        this.a.s(j, z);
    }

    @Override // defpackage.kyc
    public final void u(long j) {
        this.a.u(j);
    }
}
