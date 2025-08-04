package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class tv9 extends AtomicInteger implements bw9, xi4, Runnable {
    public volatile boolean A0;
    public boolean B0;
    public final bw9 a;
    public final TimeUnit c;
    public final omc o;
    public xi4 w0;
    public volatile boolean x0;
    public Throwable y0;
    public volatile boolean z0;
    public final long b = 3;
    public final boolean X = false;
    public final AtomicReference Y = new AtomicReference();
    public final of3 Z = null;

    public tv9(bw9 bw9Var, TimeUnit timeUnit, omc omcVar) {
        this.a = bw9Var;
        this.c = timeUnit;
        this.o = omcVar;
    }

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        AtomicReference atomicReference = this.Y;
        bw9 bw9Var = this.a;
        int iAddAndGet = 1;
        while (!this.z0) {
            boolean z = this.x0;
            Throwable compositeException = this.y0;
            if (z && compositeException != null) {
                if (this.Z != null) {
                    Object andSet = atomicReference.getAndSet(null);
                    if (andSet != null) {
                        try {
                            this.Z.accept(andSet);
                        } catch (Throwable th) {
                            ek8.a0(th);
                            compositeException = new CompositeException(compositeException, th);
                        }
                    }
                } else {
                    atomicReference.lazySet(null);
                }
                bw9Var.onError(compositeException);
                this.o.f();
                return;
            }
            boolean z2 = atomicReference.get() == null;
            if (z) {
                if (!z2) {
                    Object andSet2 = atomicReference.getAndSet(null);
                    if (this.X) {
                        bw9Var.c(andSet2);
                    } else {
                        of3 of3Var = this.Z;
                        if (of3Var != null) {
                            try {
                                of3Var.accept(andSet2);
                            } catch (Throwable th2) {
                                ek8.a0(th2);
                                bw9Var.onError(th2);
                                this.o.f();
                                return;
                            }
                        }
                    }
                }
                bw9Var.b();
                this.o.f();
                return;
            }
            if (z2) {
                if (this.A0) {
                    this.B0 = false;
                    this.A0 = false;
                }
            } else if (!this.B0 || this.A0) {
                bw9Var.c(atomicReference.getAndSet(null));
                this.A0 = false;
                this.B0 = true;
                this.o.c(this, this.b, this.c);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        AtomicReference atomicReference2 = this.Y;
        of3 of3Var2 = this.Z;
        if (of3Var2 == null) {
            atomicReference2.lazySet(null);
            return;
        }
        Object andSet3 = atomicReference2.getAndSet(null);
        if (andSet3 != null) {
            try {
                of3Var2.accept(andSet3);
            } catch (Throwable th3) {
                ek8.a0(th3);
                xs7.F(th3);
            }
        }
    }

    @Override // defpackage.bw9
    public final void b() {
        this.x0 = true;
        a();
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        Object andSet = this.Y.getAndSet(obj);
        of3 of3Var = this.Z;
        if (of3Var != null && andSet != null) {
            try {
                of3Var.accept(andSet);
            } catch (Throwable th) {
                ek8.a0(th);
                this.w0.f();
                this.y0 = th;
                this.x0 = true;
            }
        }
        a();
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.g(this.w0, xi4Var)) {
            this.w0 = xi4Var;
            this.a.d(this);
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        this.z0 = true;
        this.w0.f();
        this.o.f();
        if (getAndIncrement() == 0) {
            AtomicReference atomicReference = this.Y;
            of3 of3Var = this.Z;
            if (of3Var == null) {
                atomicReference.lazySet(null);
                return;
            }
            Object andSet = atomicReference.getAndSet(null);
            if (andSet != null) {
                try {
                    of3Var.accept(andSet);
                } catch (Throwable th) {
                    ek8.a0(th);
                    xs7.F(th);
                }
            }
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.z0;
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        this.y0 = th;
        this.x0 = true;
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A0 = true;
        a();
    }
}
