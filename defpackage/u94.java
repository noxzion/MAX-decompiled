package defpackage;

/* loaded from: classes.dex */
public final class u94 implements kw9, lw9 {
    public final Object A0;
    public final Object B0;
    public long X;
    public long Y;
    public long Z;
    public final /* synthetic */ int a = 0;
    public final long b;
    public final long c;
    public int o;
    public long w0;
    public long x0;
    public long y0;
    public long z0;

    public u94(lzd lzdVar, long j, long j2, long j3, long j4, boolean z) {
        swb.e(j >= 0 && j2 > j);
        this.B0 = lzdVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.X = j4;
            this.o = 4;
        } else {
            this.o = 0;
        }
        this.A0 = new jw9(0);
    }

    @Override // defpackage.kw9
    public utc b() {
        if (this.X != 0) {
            return new s94(this);
        }
        return null;
    }

    @Override // defpackage.kw9
    public final void c(long j) {
        switch (this.a) {
            case 0:
                this.Z = mze.k(j, 0L, this.X - 1);
                this.o = 2;
                this.w0 = this.b;
                this.x0 = this.c;
                this.y0 = 0L;
                this.z0 = this.X;
                break;
            default:
                this.Z = oze.k(j, 0L, this.X - 1);
                this.o = 2;
                this.w0 = this.b;
                this.x0 = this.c;
                this.y0 = 0L;
                this.z0 = this.X;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c4  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // defpackage.kw9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long d(defpackage.q74 r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u94.d(q74):long");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c4  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // defpackage.lw9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long f(defpackage.r74 r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u94.f(r74):long");
    }

    @Override // defpackage.lw9
    /* renamed from: b */
    public vtc mo129b() {
        if (this.X != 0) {
            return new t94(this);
        }
        return null;
    }

    public u94(lzd lzdVar, long j, long j2, long j3, long j4, boolean z, byte b) {
        oyb.d(j >= 0 && j2 > j);
        this.B0 = lzdVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.o = 0;
        } else {
            this.X = j4;
            this.o = 4;
        }
        this.A0 = new jw9(1);
    }
}
