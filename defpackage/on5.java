package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class on5 extends AtomicInteger implements ko5, d1e {
    public final b1e a;
    public final boolean b;
    public final int c;
    public final j26 w0;
    public d1e y0;
    public volatile boolean z0;
    public final AtomicLong o = new AtomicLong();
    public final n83 X = new n83();
    public final ey Z = new ey();
    public final AtomicInteger Y = new AtomicInteger(1);
    public final AtomicReference x0 = new AtomicReference();

    public on5(b1e b1eVar, j26 j26Var, boolean z, int i) {
        this.a = b1eVar;
        this.w0 = j26Var;
        this.b = z;
        this.c = i;
    }

    public final void a() {
        knd kndVar = (knd) this.x0.get();
        if (kndVar != null) {
            kndVar.clear();
        }
    }

    @Override // defpackage.b1e
    public final void b() {
        this.Y.decrementAndGet();
        d();
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        try {
            Object objMo45apply = this.w0.mo45apply(obj);
            Objects.requireNonNull(objMo45apply, "The mapper returned a null SingleSource");
            dhd dhdVar = (dhd) objMo45apply;
            this.Y.getAndIncrement();
            at9 at9Var = new at9(this, 1);
            if (this.z0 || !this.X.a(at9Var)) {
                return;
            }
            dhdVar.k(at9Var);
        } catch (Throwable th) {
            ek8.a0(th);
            this.y0.cancel();
            onError(th);
        }
    }

    @Override // defpackage.d1e
    public final void cancel() {
        this.z0 = true;
        this.y0.cancel();
        this.X.f();
        this.Z.b();
    }

    public final void d() {
        if (getAndIncrement() == 0) {
            f();
        }
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (f1e.e(this.y0, d1eVar)) {
            this.y0 = d1eVar;
            this.a.e(this);
            int i = this.c;
            if (i == Integer.MAX_VALUE) {
                d1eVar.i(Long.MAX_VALUE);
            } else {
                d1eVar.i(i);
            }
        }
    }

    public final void f() {
        b1e b1eVar = this.a;
        AtomicInteger atomicInteger = this.Y;
        AtomicReference atomicReference = this.x0;
        int iAddAndGet = 1;
        do {
            long j = this.o.get();
            long j2 = 0;
            while (true) {
                if (j2 == j) {
                    break;
                }
                if (this.z0) {
                    a();
                    return;
                }
                if (!this.b && ((Throwable) this.Z.get()) != null) {
                    a();
                    this.Z.e(this.a);
                    return;
                }
                boolean z = atomicInteger.get() == 0;
                knd kndVar = (knd) atomicReference.get();
                Object objPoll = kndVar != null ? kndVar.poll() : null;
                boolean z2 = objPoll == null;
                if (z && z2) {
                    this.Z.e(b1eVar);
                    return;
                } else {
                    if (z2) {
                        break;
                    }
                    b1eVar.c(objPoll);
                    j2++;
                }
            }
            if (j2 == j) {
                if (this.z0) {
                    a();
                    return;
                }
                if (!this.b && ((Throwable) this.Z.get()) != null) {
                    a();
                    this.Z.e(b1eVar);
                    return;
                }
                boolean z3 = atomicInteger.get() == 0;
                knd kndVar2 = (knd) atomicReference.get();
                boolean z4 = kndVar2 == null || kndVar2.isEmpty();
                if (z3 && z4) {
                    this.Z.e(b1eVar);
                    return;
                }
            }
            if (j2 != 0) {
                z3d.J(this.o, j2);
                if (this.c != Integer.MAX_VALUE) {
                    this.y0.i(j2);
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public final knd g() {
        AtomicReference atomicReference = this.x0;
        knd kndVar = (knd) atomicReference.get();
        if (kndVar != null) {
            return kndVar;
        }
        knd kndVar2 = new knd(an5.a);
        while (!atomicReference.compareAndSet(null, kndVar2)) {
            if (atomicReference.get() != null) {
                return (knd) atomicReference.get();
            }
        }
        return kndVar2;
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        if (f1e.d(j)) {
            z3d.b(this.o, j);
            d();
        }
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        this.Y.decrementAndGet();
        if (this.Z.a(th)) {
            if (!this.b) {
                this.X.f();
            }
            d();
        }
    }
}
