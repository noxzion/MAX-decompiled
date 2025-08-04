package defpackage;

/* loaded from: classes.dex */
public final class vid extends dd4 implements zhd {
    public xi4 c;

    @Override // defpackage.d1e
    public final void cancel() {
        set(4);
        this.b = null;
        this.c.f();
    }

    @Override // defpackage.zhd
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.c, xi4Var)) {
            this.c = xi4Var;
            this.a.e(this);
        }
    }

    @Override // defpackage.zhd
    public final void onError(Throwable th) {
        this.a.onError(th);
    }
}
