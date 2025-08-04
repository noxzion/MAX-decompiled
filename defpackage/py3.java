package defpackage;

/* loaded from: classes.dex */
public final class py3 extends uje {
    public final int X;
    public final long Y;
    public final long Z;
    public final long b;
    public final long c;
    public final long o;
    public final long w0;
    public final dy3 x0;
    public final j68 y0;
    public final y58 z0;

    public py3(long j, long j2, long j3, int i, long j4, long j5, long j6, dy3 dy3Var, j68 j68Var, y58 y58Var) {
        swb.h(dy3Var.d == (y58Var != null));
        this.b = j;
        this.c = j2;
        this.o = j3;
        this.X = i;
        this.Y = j4;
        this.Z = j5;
        this.w0 = j6;
        this.x0 = dy3Var;
        this.y0 = j68Var;
        this.z0 = y58Var;
    }

    @Override // defpackage.uje
    public final int b(Object obj) {
        int iIntValue;
        if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.X) >= 0 && iIntValue < i()) {
            return iIntValue;
        }
        return -1;
    }

    @Override // defpackage.uje
    public final pje g(int i, pje pjeVar, boolean z) {
        swb.g(i, i());
        dy3 dy3Var = this.x0;
        String str = z ? dy3Var.b(i).a : null;
        Integer numValueOf = z ? Integer.valueOf(this.X + i) : null;
        long jD = dy3Var.d(i);
        long jD2 = mze.D(dy3Var.b(i).b - dy3Var.b(0).b) - this.Y;
        pjeVar.getClass();
        pjeVar.h(str, numValueOf, 0, jD, jD2, v8.Y, false);
        return pjeVar;
    }

    @Override // defpackage.uje
    public final int i() {
        return this.x0.m.size();
    }

    @Override // defpackage.uje
    public final Object m(int i) {
        swb.g(i, i());
        return Integer.valueOf(this.X + i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027 A[PHI: r7
  0x0027: PHI (r7v4 long) = (r7v0 long), (r7v1 long), (r7v1 long), (r7v1 long) binds: [B:11:0x0025, B:32:0x007c, B:35:0x0093, B:37:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d A[PHI: r7
  0x003d: PHI (r7v1 long) = (r7v0 long), (r7v2 long) binds: [B:14:0x002f, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.uje
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.sje n(int r26, defpackage.sje r27, long r28) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py3.n(int, sje, long):sje");
    }

    @Override // defpackage.uje
    public final int p() {
        return 1;
    }
}
