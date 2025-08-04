package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class c97 extends AtomicReference implements bw9, xi4 {
    public final of3 a;
    public final of3 b;
    public final j6 c;
    public final of3 o;

    public c97(of3 of3Var, of3 of3Var2, j6 j6Var) {
        gf6 gf6Var = z3d.j;
        this.a = of3Var;
        this.b = of3Var2;
        this.c = j6Var;
        this.o = gf6Var;
    }

    @Override // defpackage.bw9
    public final void b() {
        if (h()) {
            return;
        }
        lazySet(bj4.a);
        try {
            this.c.run();
        } catch (Throwable th) {
            ek8.a0(th);
            xs7.F(th);
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (h()) {
            return;
        }
        try {
            this.a.accept(obj);
        } catch (Throwable th) {
            ek8.a0(th);
            ((xi4) get()).f();
            onError(th);
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.e(this, xi4Var)) {
            try {
                this.o.accept(this);
            } catch (Throwable th) {
                ek8.a0(th);
                xi4Var.f();
                onError(th);
            }
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        bj4.a(this);
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get() == bj4.a;
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (h()) {
            xs7.F(th);
            return;
        }
        lazySet(bj4.a);
        try {
            this.b.accept(th);
        } catch (Throwable th2) {
            ek8.a0(th2);
            xs7.F(new CompositeException(th, th2));
        }
    }
}
