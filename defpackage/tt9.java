package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class tt9 extends AtomicReference implements bw9 {
    public final ut9 a;
    public volatile boolean b;
    public volatile xgd c;
    public int o;

    public tt9(ut9 ut9Var) {
        this.a = ut9Var;
    }

    @Override // defpackage.bw9
    public final void b() {
        this.b = true;
        this.a.g();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (this.o != 0) {
            this.a.g();
            return;
        }
        ut9 ut9Var = this.a;
        if (ut9Var.get() == 0 && ut9Var.compareAndSet(0, 1)) {
            ut9Var.a.c(obj);
            if (ut9Var.decrementAndGet() == 0) {
                return;
            }
        } else {
            xgd kndVar = this.c;
            if (kndVar == null) {
                kndVar = new knd(ut9Var.X);
                this.c = kndVar;
            }
            kndVar.offer(obj);
            if (ut9Var.getAndIncrement() != 0) {
                return;
            }
        }
        ut9Var.i();
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.e(this, xi4Var) && (xi4Var instanceof xjb)) {
            xjb xjbVar = (xjb) xi4Var;
            int iQ = xjbVar.q(7);
            if (iQ == 1) {
                this.o = iQ;
                this.c = xjbVar;
                this.b = true;
                this.a.g();
                return;
            }
            if (iQ == 2) {
                this.o = iQ;
                this.c = xjbVar;
            }
        }
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.a.w0.a(th)) {
            ut9 ut9Var = this.a;
            if (!ut9Var.c) {
                ut9Var.e();
            }
            this.b = true;
            this.a.g();
        }
    }
}
