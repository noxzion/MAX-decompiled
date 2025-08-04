package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class khd extends AtomicReference implements bw9, xi4 {
    public final zhd a;
    public final dhd b;
    public boolean c;

    public khd(zhd zhdVar, dhd dhdVar) {
        this.a = zhdVar;
        this.b = dhdVar;
    }

    @Override // defpackage.bw9
    public final void b() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.k(new d4b(this, 3, this.a));
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        ((xi4) get()).f();
        b();
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.e(this, xi4Var)) {
            this.a.d(this);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        bj4.a(this);
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return bj4.b((xi4) get());
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.c) {
            xs7.F(th);
        } else {
            this.c = true;
            this.a.onError(th);
        }
    }
}
