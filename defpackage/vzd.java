package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class vzd extends AtomicInteger implements ko5, d1e {
    public volatile boolean Y;
    public final b1e a;
    public final ey b = new ey();
    public final AtomicLong c = new AtomicLong();
    public final AtomicReference o = new AtomicReference();
    public final AtomicBoolean X = new AtomicBoolean();

    public vzd(b1e b1eVar) {
        this.a = b1eVar;
    }

    @Override // defpackage.b1e
    public final void b() {
        this.Y = true;
        b1e b1eVar = this.a;
        ey eyVar = this.b;
        if (getAndIncrement() == 0) {
            eyVar.e(b1eVar);
        }
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        if (get() == 0 && compareAndSet(0, 1)) {
            b1e b1eVar = this.a;
            b1eVar.c(obj);
            if (decrementAndGet() == 0) {
                return;
            }
            this.b.e(b1eVar);
        }
    }

    @Override // defpackage.d1e
    public final void cancel() {
        if (this.Y) {
            return;
        }
        f1e.a(this.o);
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (!this.X.compareAndSet(false, true)) {
            d1eVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
            return;
        }
        this.a.e(this);
        AtomicReference atomicReference = this.o;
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
        if (j > 0) {
            f1e.b(this.o, this.c, j);
        } else {
            cancel();
            onError(new IllegalArgumentException(us8.i(j, "§3.9 violated: positive request amount required but it was ")));
        }
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        this.Y = true;
        b1e b1eVar = this.a;
        ey eyVar = this.b;
        if (eyVar.a(th) && getAndIncrement() == 0) {
            eyVar.e(b1eVar);
        }
    }
}
