package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class gv9 extends AtomicInteger implements bw9, xi4 {
    public final nv9 Z;
    public final bw9 a;
    public final tc3 o;
    public volatile boolean w0;
    public final AtomicInteger b = new AtomicInteger();
    public final ey c = new ey();
    public final fn5 X = new fn5(this);
    public final AtomicReference Y = new AtomicReference();

    public gv9(bw9 bw9Var, czc czcVar, nv9 nv9Var) {
        this.a = bw9Var;
        this.o = czcVar;
        this.Z = nv9Var;
    }

    public final void a() {
        if (this.b.getAndIncrement() == 0) {
            while (!h()) {
                if (!this.w0) {
                    this.w0 = true;
                    this.Z.a(this);
                }
                if (this.b.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    @Override // defpackage.bw9
    public final void b() {
        bj4.a(this.X);
        if (getAndIncrement() == 0) {
            this.c.d(this.a);
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (get() == 0 && compareAndSet(0, 1)) {
            bw9 bw9Var = this.a;
            bw9Var.c(obj);
            if (decrementAndGet() != 0) {
                this.c.d(bw9Var);
            }
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        bj4.c(this.Y, xi4Var);
    }

    @Override // defpackage.xi4
    public final void f() {
        bj4.a(this.Y);
        bj4.a(this.X);
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return bj4.b((xi4) this.Y.get());
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        bj4.c(this.Y, null);
        this.w0 = false;
        this.o.c(th);
    }
}
