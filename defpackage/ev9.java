package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class ev9 extends AtomicInteger implements bw9 {
    public long X;
    public final bw9 a;
    public final bw1 b;
    public final nv9 c;
    public final v1b o;

    public ev9(bw9 bw9Var, long j, v1b v1bVar, bw1 bw1Var, nv9 nv9Var) {
        this.a = bw9Var;
        this.b = bw1Var;
        this.c = nv9Var;
        this.o = v1bVar;
        this.X = j;
    }

    public final void a() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.b.h()) {
                this.c.a(this);
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    @Override // defpackage.bw9
    public final void b() {
        this.a.b();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        this.a.c(obj);
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        bw1 bw1Var = this.b;
        bw1Var.getClass();
        bj4.c(bw1Var, xi4Var);
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        long j = this.X;
        if (j != Long.MAX_VALUE) {
            this.X = j - 1;
        }
        bw9 bw9Var = this.a;
        if (j == 0) {
            bw9Var.onError(th);
            return;
        }
        try {
            if (this.o.test(th)) {
                a();
            } else {
                bw9Var.onError(th);
            }
        } catch (Throwable th2) {
            ek8.a0(th2);
            bw9Var.onError(new CompositeException(th, th2));
        }
    }
}
