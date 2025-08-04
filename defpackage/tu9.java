package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class tu9 extends AtomicBoolean implements bw9, xi4 {
    public final bw9 a;
    public final uu9 b;
    public final su9 c;
    public xi4 o;

    public tu9(bw9 bw9Var, uu9 uu9Var, su9 su9Var) {
        this.a = bw9Var;
        this.b = uu9Var;
        this.c = su9Var;
    }

    @Override // defpackage.bw9
    public final void b() {
        if (compareAndSet(false, true)) {
            this.b.x(this.c);
            this.a.b();
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        this.a.c(obj);
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.o, xi4Var)) {
            this.o = xi4Var;
            this.a.d(this);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.o.f();
        if (compareAndSet(false, true)) {
            uu9 uu9Var = this.b;
            su9 su9Var = this.c;
            synchronized (uu9Var) {
                try {
                    su9 su9Var2 = uu9Var.c;
                    if (su9Var2 != null && su9Var2 == su9Var) {
                        long j = su9Var.b - 1;
                        su9Var.b = j;
                        if (j == 0 && su9Var.c) {
                            uu9Var.y(su9Var);
                        }
                    }
                } finally {
                }
            }
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.o.h();
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (!compareAndSet(false, true)) {
            xs7.F(th);
        } else {
            this.b.x(this.c);
            this.a.onError(th);
        }
    }
}
