package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ao5 extends AtomicInteger implements ko5, d1e {
    public final bjb a;
    public final AtomicReference b = new AtomicReference();
    public final AtomicLong c = new AtomicLong();
    public bo5 o;

    public ao5(bjb bjbVar) {
        this.a = bjbVar;
    }

    @Override // defpackage.b1e
    public final void b() {
        this.o.cancel();
        this.o.x0.b();
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        if (getAndIncrement() == 0) {
            while (this.b.get() != f1e.a) {
                ((an5) this.a).f(this.o);
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    @Override // defpackage.d1e
    public final void cancel() {
        f1e.a(this.b);
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        AtomicReference atomicReference = this.b;
        AtomicLong atomicLong = this.c;
        if (f1e.c(atomicReference, d1eVar)) {
            long andSet = atomicLong.getAndSet(0L);
            if (andSet != 0) {
                d1eVar.i(andSet);
            }
        }
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        f1e.b(this.b, this.c, j);
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        this.o.cancel();
        this.o.x0.onError(th);
    }
}
