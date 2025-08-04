package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class k36 extends CountDownLatch implements wx7, zhd, g73, Future, xi4 {
    public Object a;
    public Throwable b;
    public final AtomicReference c;

    public k36() {
        super(1);
        this.c = new AtomicReference();
    }

    @Override // defpackage.wx7
    public final void a(Object obj) {
        AtomicReference atomicReference = this.c;
        xi4 xi4Var = (xi4) atomicReference.get();
        if (xi4Var == bj4.a) {
            return;
        }
        this.a = obj;
        while (!atomicReference.compareAndSet(xi4Var, this) && atomicReference.get() == xi4Var) {
        }
        countDown();
    }

    @Override // defpackage.wx7
    public final void b() {
        AtomicReference atomicReference = this.c;
        xi4 xi4Var = (xi4) atomicReference.get();
        if (xi4Var == bj4.a) {
            return;
        }
        while (!atomicReference.compareAndSet(xi4Var, this) && atomicReference.get() == xi4Var) {
        }
        countDown();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        bj4 bj4Var;
        while (true) {
            AtomicReference atomicReference = this.c;
            xi4 xi4Var = (xi4) atomicReference.get();
            if (xi4Var == this || xi4Var == (bj4Var = bj4.a)) {
                return false;
            }
            while (!atomicReference.compareAndSet(xi4Var, bj4Var)) {
                if (atomicReference.get() != xi4Var) {
                    break;
                }
            }
            if (xi4Var != null) {
                xi4Var.f();
            }
            countDown();
            return true;
        }
    }

    @Override // defpackage.wx7
    public final void d(xi4 xi4Var) {
        bj4.e(this.c, xi4Var);
    }

    @Override // defpackage.xi4
    public final void f() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            await();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th = this.b;
        if (th == null) {
            return this.a;
        }
        throw new ExecutionException(th);
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return isDone();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return bj4.b((xi4) this.c.get());
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return getCount() == 0;
    }

    @Override // defpackage.wx7
    public final void onError(Throwable th) {
        while (true) {
            AtomicReference atomicReference = this.c;
            xi4 xi4Var = (xi4) atomicReference.get();
            if (xi4Var == bj4.a) {
                xs7.F(th);
                return;
            }
            this.b = th;
            while (!atomicReference.compareAndSet(xi4Var, this)) {
                if (atomicReference.get() != xi4Var) {
                    break;
                }
            }
            countDown();
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        if (getCount() != 0 && !await(j, timeUnit)) {
            throw new TimeoutException(i15.e(j, timeUnit));
        }
        if (!isCancelled()) {
            Throwable th = this.b;
            if (th == null) {
                return this.a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }
}
