package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class aw9 extends AtomicBoolean implements bw9, xi4 {
    public final bw9 a;
    public final qmc b;
    public xi4 c;

    public aw9(bw9 bw9Var, y15 y15Var) {
        this.a = bw9Var;
        this.b = y15Var;
    }

    @Override // defpackage.bw9
    public final void b() {
        if (get()) {
            return;
        }
        this.a.b();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (get()) {
            return;
        }
        this.a.c(obj);
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.c, xi4Var)) {
            this.c = xi4Var;
            this.a.d(this);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        if (compareAndSet(false, true)) {
            this.b.b(new vp6(17, this));
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get();
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (get()) {
            xs7.F(th);
        } else {
            this.a.onError(th);
        }
    }
}
