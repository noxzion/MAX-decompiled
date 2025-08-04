package defpackage;

/* loaded from: classes.dex */
public final class qy3 extends vje {
    public final long e;
    public final long f;
    public final long g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;
    public final ey3 l;
    public final l68 m;
    public final z58 n;

    public qy3(long j, long j2, long j3, int i, long j4, long j5, long j6, ey3 ey3Var, l68 l68Var, z58 z58Var) {
        oyb.k(ey3Var.d == (z58Var != null));
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = i;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = ey3Var;
        this.m = l68Var;
        this.n = z58Var;
    }

    @Override // defpackage.vje
    public final int b(Object obj) {
        int iIntValue;
        if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.h) >= 0 && iIntValue < i()) {
            return iIntValue;
        }
        return -1;
    }

    @Override // defpackage.vje
    public final qje g(int i, qje qjeVar, boolean z) {
        oyb.f(i, i());
        ey3 ey3Var = this.l;
        String str = z ? ey3Var.b(i).a : null;
        Integer numValueOf = z ? Integer.valueOf(this.h + i) : null;
        long jD = ey3Var.d(i);
        long jS = oze.S(ey3Var.b(i).b - ey3Var.b(0).b) - this.i;
        qjeVar.getClass();
        qjeVar.j(str, numValueOf, 0, jD, jS, w8.g, false);
        return qjeVar;
    }

    @Override // defpackage.vje
    public final int i() {
        return this.l.m.size();
    }

    @Override // defpackage.vje
    public final Object m(int i) {
        oyb.f(i, i());
        return Integer.valueOf(this.h + i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027 A[PHI: r7
  0x0027: PHI (r7v4 long) = (r7v0 long), (r7v1 long), (r7v1 long), (r7v1 long) binds: [B:11:0x0025, B:32:0x007c, B:35:0x0093, B:37:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d A[PHI: r7
  0x003d: PHI (r7v1 long) = (r7v0 long), (r7v2 long) binds: [B:14:0x002f, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.vje
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.tje n(int r26, defpackage.tje r27, long r28) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy3.n(int, tje, long):tje");
    }

    @Override // defpackage.vje
    public final int p() {
        return 1;
    }
}
