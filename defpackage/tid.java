package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class tid extends AtomicReference implements zhd, Runnable, xi4 {
    public final long X;
    public final TimeUnit Y;
    public final zhd a;
    public final AtomicReference b = new AtomicReference();
    public final fn5 c;
    public dhd o;

    public tid(zhd zhdVar, dhd dhdVar, long j, TimeUnit timeUnit) {
        this.a = zhdVar;
        this.o = dhdVar;
        this.X = j;
        this.Y = timeUnit;
        if (dhdVar != null) {
            this.c = new fn5(3, zhdVar);
        } else {
            this.c = null;
        }
    }

    @Override // defpackage.zhd
    public final void a(Object obj) {
        xi4 xi4Var = (xi4) get();
        bj4 bj4Var = bj4.a;
        if (xi4Var == bj4Var || !compareAndSet(xi4Var, bj4Var)) {
            return;
        }
        bj4.a(this.b);
        this.a.a(obj);
    }

    @Override // defpackage.zhd
    public final void d(xi4 xi4Var) {
        bj4.e(this, xi4Var);
    }

    @Override // defpackage.xi4
    public final void f() {
        bj4.a(this);
        bj4.a(this.b);
        fn5 fn5Var = this.c;
        if (fn5Var != null) {
            bj4.a(fn5Var);
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return bj4.b((xi4) get());
    }

    @Override // defpackage.zhd
    public final void onError(Throwable th) {
        xi4 xi4Var = (xi4) get();
        bj4 bj4Var = bj4.a;
        if (xi4Var == bj4Var || !compareAndSet(xi4Var, bj4Var)) {
            xs7.F(th);
        } else {
            bj4.a(this.b);
            this.a.onError(th);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (bj4.a(this)) {
            dhd dhdVar = this.o;
            if (dhdVar == null) {
                this.a.onError(new TimeoutException(i15.e(this.X, this.Y)));
            } else {
                this.o = null;
                dhdVar.k(this.c);
            }
        }
    }
}
