package defpackage;

import io.reactivex.rxjava3.exceptions.QueueOverflowException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ln5 extends AtomicReference implements ko5, xi4 {
    public volatile boolean X;
    public volatile xgd Y;
    public long Z;
    public final long a;
    public final mn5 b;
    public final int c;
    public final int o;
    public int w0;

    public ln5(mn5 mn5Var, int i, long j) {
        this.a = j;
        this.b = mn5Var;
        this.o = i;
        this.c = i >> 2;
    }

    public final void a(long j) {
        if (this.w0 != 1) {
            long j2 = this.Z + j;
            if (j2 < this.c) {
                this.Z = j2;
            } else {
                this.Z = 0L;
                ((d1e) get()).i(j2);
            }
        }
    }

    @Override // defpackage.b1e
    public final void b() {
        this.X = true;
        this.b.d();
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        if (this.w0 == 2) {
            this.b.d();
            return;
        }
        mn5 mn5Var = this.b;
        if (mn5Var.get() == 0 && mn5Var.compareAndSet(0, 1)) {
            long j = mn5Var.z0.get();
            xgd jndVar = this.Y;
            if (j == 0 || !(jndVar == null || jndVar.isEmpty())) {
                if (jndVar == null) {
                    jndVar = new jnd(mn5Var.X);
                    this.Y = jndVar;
                }
                if (!jndVar.offer(obj)) {
                    mn5Var.onError(new QueueOverflowException());
                }
            } else {
                mn5Var.a.c(obj);
                if (j != Long.MAX_VALUE) {
                    mn5Var.z0.decrementAndGet();
                }
                a(1L);
            }
            if (mn5Var.decrementAndGet() == 0) {
                return;
            }
        } else {
            xgd jndVar2 = this.Y;
            if (jndVar2 == null) {
                jndVar2 = new jnd(mn5Var.X);
                this.Y = jndVar2;
            }
            if (!jndVar2.offer(obj)) {
                mn5Var.onError(new QueueOverflowException());
                return;
            } else if (mn5Var.getAndIncrement() != 0) {
                return;
            }
        }
        mn5Var.f();
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.c(this, d1eVar)) {
            if (d1eVar instanceof zjb) {
                zjb zjbVar = (zjb) d1eVar;
                int iQ = zjbVar.q(7);
                if (iQ == 1) {
                    this.w0 = iQ;
                    this.Y = zjbVar;
                    this.X = true;
                    this.b.d();
                    return;
                }
                if (iQ == 2) {
                    this.w0 = iQ;
                    this.Y = zjbVar;
                }
            }
            d1eVar.i(this.o);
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

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        lazySet(f1e.a);
        mn5 mn5Var = this.b;
        if (mn5Var.w0.a(th)) {
            this.X = true;
            if (!mn5Var.c) {
                mn5Var.A0.cancel();
                for (ln5 ln5Var : (ln5[]) mn5Var.y0.getAndSet(mn5.H0)) {
                    ln5Var.getClass();
                    f1e.a(ln5Var);
                }
            }
            mn5Var.d();
        }
    }
}
