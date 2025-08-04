package defpackage;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final class ho0 extends CountDownLatch implements bw9, xi4 {
    public Object a;
    public Throwable b;
    public xi4 c;
    public volatile boolean o;

    @Override // defpackage.bw9
    public final void b() {
        countDown();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (this.a == null) {
            this.a = obj;
            this.c.f();
            countDown();
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        this.c = xi4Var;
        if (this.o) {
            xi4Var.f();
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.o = true;
        xi4 xi4Var = this.c;
        if (xi4Var != null) {
            xi4Var.f();
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.o;
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.a == null) {
            this.b = th;
        }
        countDown();
    }
}
