package defpackage;

/* loaded from: classes.dex */
public final class bn5 extends dd4 implements ko5 {
    public d1e X;
    public boolean Y;
    public final lk0 c;
    public final Object o;

    public bn5(b1e b1eVar, Object obj, lk0 lk0Var) {
        super(b1eVar);
        this.c = lk0Var;
        this.o = obj;
    }

    @Override // defpackage.b1e
    public final void b() {
        if (this.Y) {
            return;
        }
        this.Y = true;
        f(this.o);
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        if (this.Y) {
            return;
        }
        try {
            this.c.accept(this.o, obj);
        } catch (Throwable th) {
            ek8.a0(th);
            this.X.cancel();
            onError(th);
        }
    }

    @Override // defpackage.d1e
    public final void cancel() {
        set(4);
        this.b = null;
        this.X.cancel();
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.e(this.X, d1eVar)) {
            this.X = d1eVar;
            this.a.e(this);
            d1eVar.i(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        if (this.Y) {
            xs7.F(th);
        } else {
            this.Y = true;
            this.a.onError(th);
        }
    }
}
