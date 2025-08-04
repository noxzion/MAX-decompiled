package defpackage;

/* loaded from: classes.dex */
public final class eu9 implements g73, zjb, xjb {
    public final bw9 a;
    public xi4 b;

    public eu9(bw9 bw9Var) {
        this.a = bw9Var;
    }

    @Override // defpackage.g73, defpackage.bw9
    public final void b() {
        this.b = bj4.a;
        this.a.b();
    }

    @Override // defpackage.d1e
    public final void cancel() {
    }

    @Override // defpackage.xgd
    public final void clear() {
    }

    @Override // defpackage.g73, defpackage.zhd
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.b, xi4Var)) {
            this.b = xi4Var;
            this.a.d(this);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.b.f();
        this.b = bj4.a;
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.b.h();
    }

    @Override // defpackage.d1e
    public final void i(long j) {
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        return true;
    }

    @Override // defpackage.xgd
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.g73, defpackage.zhd
    public final void onError(Throwable th) {
        this.b = bj4.a;
        this.a.onError(th);
    }

    @Override // defpackage.xgd
    public final Object poll() {
        return null;
    }

    @Override // defpackage.yjb
    public final int q(int i) {
        return 2;
    }
}
