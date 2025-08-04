package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class jo5 extends AtomicReference implements ko5, d1e, Runnable {
    public final boolean X;
    public bjb Y;
    public final b1e a;
    public final omc b;
    public final AtomicReference c = new AtomicReference();
    public final AtomicLong o = new AtomicLong();

    public jo5(b1e b1eVar, omc omcVar, bjb bjbVar, boolean z) {
        this.a = b1eVar;
        this.b = omcVar;
        this.Y = bjbVar;
        this.X = !z;
    }

    public final void a(long j, d1e d1eVar) {
        if (this.X || Thread.currentThread() == get()) {
            d1eVar.i(j);
        } else {
            this.b.b(new io5(j, d1eVar));
        }
    }

    @Override // defpackage.b1e
    public final void b() {
        this.a.b();
        this.b.f();
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        this.a.c(obj);
    }

    @Override // defpackage.d1e
    public final void cancel() {
        f1e.a(this.c);
        this.b.f();
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.c(this.c, d1eVar)) {
            long andSet = this.o.getAndSet(0L);
            if (andSet != 0) {
                a(andSet, d1eVar);
            }
        }
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        if (f1e.d(j)) {
            AtomicReference atomicReference = this.c;
            d1e d1eVar = (d1e) atomicReference.get();
            if (d1eVar != null) {
                a(j, d1eVar);
                return;
            }
            AtomicLong atomicLong = this.o;
            z3d.b(atomicLong, j);
            d1e d1eVar2 = (d1e) atomicReference.get();
            if (d1eVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    a(andSet, d1eVar2);
                }
            }
        }
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        this.a.onError(th);
        this.b.f();
    }

    @Override // java.lang.Runnable
    public final void run() {
        lazySet(Thread.currentThread());
        bjb bjbVar = this.Y;
        this.Y = null;
        ((an5) bjbVar).f(this);
    }
}
