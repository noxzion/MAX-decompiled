package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class d97 extends AtomicReference implements ko5, d1e, xi4 {
    public final of3 a;
    public final of3 b;
    public final j6 c;
    public final of3 o;

    public d97(qs7 qs7Var, ps7 ps7Var) {
        z26 z26Var = z3d.i;
        vn5 vn5Var = vn5.a;
        this.a = qs7Var;
        this.b = ps7Var;
        this.c = z26Var;
        this.o = vn5Var;
    }

    @Override // defpackage.b1e
    public final void b() {
        Object obj = get();
        f1e f1eVar = f1e.a;
        if (obj != f1eVar) {
            lazySet(f1eVar);
            try {
                this.c.run();
            } catch (Throwable th) {
                ek8.a0(th);
                xs7.F(th);
            }
        }
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        if (h()) {
            return;
        }
        try {
            this.a.accept(obj);
        } catch (Throwable th) {
            ek8.a0(th);
            ((d1e) get()).cancel();
            onError(th);
        }
    }

    @Override // defpackage.d1e
    public final void cancel() {
        f1e.a(this);
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.c(this, d1eVar)) {
            try {
                this.o.accept(this);
            } catch (Throwable th) {
                ek8.a0(th);
                d1eVar.cancel();
                onError(th);
            }
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        f1e.a(this);
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get() == f1e.a;
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        ((d1e) get()).i(j);
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        Object obj = get();
        f1e f1eVar = f1e.a;
        if (obj == f1eVar) {
            xs7.F(th);
            return;
        }
        lazySet(f1eVar);
        try {
            this.b.accept(th);
        } catch (Throwable th2) {
            ek8.a0(th2);
            xs7.F(new CompositeException(th, th2));
        }
    }
}
