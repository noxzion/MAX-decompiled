package defpackage;

/* loaded from: classes.dex */
public final class rje extends vje {
    public final ws6 e;
    public final ws6 f;
    public final int[] g;
    public final int[] h;

    public rje(e8c e8cVar, e8c e8cVar2, int[] iArr) {
        oyb.d(e8cVar.o == iArr.length);
        this.e = e8cVar;
        this.f = e8cVar2;
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            this.h[iArr[i]] = i;
        }
    }

    @Override // defpackage.vje
    public final int a(boolean z) {
        if (q()) {
            return -1;
        }
        if (z) {
            return this.g[0];
        }
        return 0;
    }

    @Override // defpackage.vje
    public final int b(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.vje
    public final int c(boolean z) {
        if (q()) {
            return -1;
        }
        ws6 ws6Var = this.e;
        if (!z) {
            return ws6Var.size() - 1;
        }
        return this.g[ws6Var.size() - 1];
    }

    @Override // defpackage.vje
    public final int e(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == c(z)) {
            if (i2 == 2) {
                return a(z);
            }
            return -1;
        }
        if (!z) {
            return i + 1;
        }
        return this.g[this.h[i] + 1];
    }

    @Override // defpackage.vje
    public final qje g(int i, qje qjeVar, boolean z) {
        qje qjeVar2 = (qje) this.f.get(i);
        qjeVar.j(qjeVar2.a, qjeVar2.b, qjeVar2.c, qjeVar2.d, qjeVar2.e, qjeVar2.g, qjeVar2.f);
        return qjeVar;
    }

    @Override // defpackage.vje
    public final int i() {
        return this.f.size();
    }

    @Override // defpackage.vje
    public final int l(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == a(z)) {
            if (i2 == 2) {
                return c(z);
            }
            return -1;
        }
        if (!z) {
            return i - 1;
        }
        return this.g[this.h[i] - 1];
    }

    @Override // defpackage.vje
    public final Object m(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.vje
    public final tje n(int i, tje tjeVar, long j) {
        tje tjeVar2 = (tje) this.e.get(i);
        tjeVar.b(tjeVar2.a, tjeVar2.c, tjeVar2.d, tjeVar2.e, tjeVar2.f, tjeVar2.g, tjeVar2.h, tjeVar2.i, tjeVar2.j, tjeVar2.l, tjeVar2.m, tjeVar2.n, tjeVar2.o, tjeVar2.p);
        tjeVar.k = tjeVar2.k;
        return tjeVar;
    }

    @Override // defpackage.vje
    public final int p() {
        return this.e.size();
    }
}
