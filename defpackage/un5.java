package defpackage;

/* loaded from: classes.dex */
public final class un5 implements bw9, d1e {
    public final b1e a;
    public xi4 b;

    public un5(b1e b1eVar) {
        this.a = b1eVar;
    }

    @Override // defpackage.bw9
    public final void b() {
        this.a.b();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        this.a.c(obj);
    }

    @Override // defpackage.d1e
    public final void cancel() {
        this.b.f();
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        this.b = xi4Var;
        this.a.e(this);
    }

    @Override // defpackage.d1e
    public final void i(long j) {
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        this.a.onError(th);
    }
}
