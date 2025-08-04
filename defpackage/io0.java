package defpackage;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final class io0 extends CountDownLatch implements zhd, g73, wx7 {
    public Object a;
    public Throwable b;
    public xi4 c;
    public volatile boolean o;

    @Override // defpackage.zhd
    public final void a(Object obj) {
        this.a = obj;
        countDown();
    }

    @Override // defpackage.g73, defpackage.bw9
    public final void b() {
        countDown();
    }

    public final Object c() {
        if (getCount() != 0) {
            try {
                await();
            } catch (InterruptedException e) {
                this.o = true;
                xi4 xi4Var = this.c;
                if (xi4Var != null) {
                    xi4Var.f();
                }
                throw i15.f(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return this.a;
        }
        throw i15.f(th);
    }

    @Override // defpackage.zhd
    public final void d(xi4 xi4Var) {
        this.c = xi4Var;
        if (this.o) {
            xi4Var.f();
        }
    }

    @Override // defpackage.zhd
    public final void onError(Throwable th) {
        this.b = th;
        countDown();
    }
}
