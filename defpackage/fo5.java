package defpackage;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class fo5 extends dd4 implements ko5 {
    public d1e X;
    public boolean Y;
    public final Object c;
    public final boolean o;

    public fo5(b1e b1eVar, Object obj, boolean z) {
        super(b1eVar);
        this.c = obj;
        this.o = z;
    }

    @Override // defpackage.b1e
    public final void b() {
        if (this.Y) {
            return;
        }
        this.Y = true;
        Object obj = this.b;
        this.b = null;
        if (obj == null) {
            obj = this.c;
        }
        if (obj != null) {
            f(obj);
            return;
        }
        boolean z = this.o;
        b1e b1eVar = this.a;
        if (z) {
            b1eVar.onError(new NoSuchElementException());
        } else {
            b1eVar.b();
        }
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        if (this.Y) {
            return;
        }
        if (this.b == null) {
            this.b = obj;
            return;
        }
        this.Y = true;
        this.X.cancel();
        this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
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
