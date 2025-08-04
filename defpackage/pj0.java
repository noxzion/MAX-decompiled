package defpackage;

/* loaded from: classes.dex */
public abstract class pj0 implements bw9, xjb {
    public int X;
    public final bw9 a;
    public xi4 b;
    public xjb c;
    public boolean o;

    public pj0(bw9 bw9Var) {
        this.a = bw9Var;
    }

    public final int a(int i) {
        xjb xjbVar = this.c;
        if (xjbVar == null || (i & 4) != 0) {
            return 0;
        }
        int iQ = xjbVar.q(i);
        if (iQ != 0) {
            this.X = iQ;
        }
        return iQ;
    }

    @Override // defpackage.bw9
    public void b() {
        if (this.o) {
            return;
        }
        this.o = true;
        this.a.b();
    }

    public void clear() {
        this.c.clear();
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.b, xi4Var)) {
            this.b = xi4Var;
            if (xi4Var instanceof xjb) {
                this.c = (xjb) xi4Var;
            }
            this.a.d(this);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.b.f();
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.b.h();
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // defpackage.xgd
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.bw9
    public void onError(Throwable th) {
        if (this.o) {
            xs7.F(th);
        } else {
            this.o = true;
            this.a.onError(th);
        }
    }

    @Override // defpackage.yjb
    public int q(int i) {
        return a(i);
    }
}
