package defpackage;

/* loaded from: classes.dex */
public final class gu9 implements ko5, xi4 {
    public final bw9 a;
    public d1e b;

    public gu9(bw9 bw9Var) {
        this.a = bw9Var;
    }

    @Override // defpackage.b1e
    public final void b() {
        this.a.b();
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        this.a.c(obj);
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.e(this.b, d1eVar)) {
            this.b = d1eVar;
            this.a.d(this);
            d1eVar.i(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.b.cancel();
        this.b = f1e.a;
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.b == f1e.a;
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        this.a.onError(th);
    }
}
