package defpackage;

/* loaded from: classes.dex */
public final class tx implements kw9, lw9, h36 {
    public Object X;
    public final /* synthetic */ int a;
    public long b;
    public long c;
    public Object o;

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b2, code lost:
    
        if (defpackage.pfa.C(r9, r6.t, 0, r6.b, r6.j, r6.s) != false) goto L28;
     */
    @Override // defpackage.h36
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tx.a(java.lang.Object):void");
    }

    @Override // defpackage.kw9
    public utc b() {
        swb.h(this.b != -1);
        return new si5((ti5) this.o, this.b);
    }

    @Override // defpackage.kw9
    public void c(long j) {
        switch (this.a) {
            case 2:
                long[] jArr = (long[]) ((b2b) this.X).b;
                this.c = jArr[mze.f(jArr, j, true)];
                break;
            default:
                long[] jArr2 = (long[]) ((afc) this.X).a;
                this.c = jArr2[oze.f(jArr2, j, true)];
                break;
        }
    }

    @Override // defpackage.kw9
    public long d(q74 q74Var) {
        long j = this.c;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.c = -1L;
        return j2;
    }

    @Override // defpackage.h36
    public void e(Throwable th) {
        kqe kqeVar = (kqe) this.X;
        kqeVar.q.p = 5;
        kqe.a(kqeVar);
    }

    @Override // defpackage.lw9
    public long f(r74 r74Var) {
        long j = this.c;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.c = -1L;
        return j2;
    }

    public tx(dm7 dm7Var) {
        this.a = 1;
        this.X = dm7Var;
    }

    @Override // defpackage.lw9
    /* renamed from: b, reason: collision with other method in class */
    public vtc mo129b() {
        oyb.k(this.b != -1);
        return new wc0((ti5) this.o, this.b, 1);
    }

    public tx(int i, int i2, long j) {
        this.a = i2;
        switch (i2) {
            case 5:
                oyb.k(((xc) this.o) == null);
                this.b = j;
                this.c = j + i;
                break;
            default:
                swb.h(((wc) this.o) == null);
                this.b = j;
                this.c = j + i;
                break;
        }
    }

    public tx(kqe kqeVar, long j, long j2, gs4 gs4Var) {
        this.a = 6;
        this.X = kqeVar;
        this.b = j;
        this.c = j2;
        this.o = gs4Var;
    }

    public tx(String str, byte[] bArr, long j, long j2) {
        this.a = 0;
        this.o = str;
        this.X = bArr;
        this.b = j;
        this.c = j2;
    }
}
