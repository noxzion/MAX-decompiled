package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class hue extends zn5 {
    public boolean A0;
    public volatile boolean X;
    public Throwable Y;
    public volatile boolean w0;
    public final knd b = new knd(8);
    public final AtomicReference c = new AtomicReference(null);
    public final boolean o = true;
    public final AtomicReference Z = new AtomicReference();
    public final AtomicBoolean x0 = new AtomicBoolean();
    public final gue y0 = new gue(this);
    public final AtomicLong z0 = new AtomicLong();

    @Override // defpackage.b1e
    public final void b() {
        if (this.X || this.w0) {
            return;
        }
        this.X = true;
        Runnable runnable = (Runnable) this.c.getAndSet(null);
        if (runnable != null) {
            runnable.run();
        }
        i();
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        i15.c(obj, "onNext called with a null value.");
        if (this.X || this.w0) {
            return;
        }
        this.b.offer(obj);
        i();
    }

    @Override // defpackage.b1e
    public final void e(d1e d1eVar) {
        if (this.X || this.w0) {
            d1eVar.cancel();
        } else {
            d1eVar.i(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.an5
    public final void g(b1e b1eVar) {
        if (this.x0.get() || !this.x0.compareAndSet(false, true)) {
            vw4.b(new IllegalStateException("This processor allows only a single Subscriber"), b1eVar);
            return;
        }
        b1eVar.e(this.y0);
        this.Z.set(b1eVar);
        if (this.w0) {
            this.Z.lazySet(null);
        } else {
            i();
        }
    }

    public final boolean h(boolean z, boolean z2, boolean z3, b1e b1eVar, knd kndVar) {
        if (this.w0) {
            kndVar.clear();
            this.Z.lazySet(null);
            return true;
        }
        if (!z2) {
            return false;
        }
        if (z && this.Y != null) {
            kndVar.clear();
            this.Z.lazySet(null);
            b1eVar.onError(this.Y);
            return true;
        }
        if (!z3) {
            return false;
        }
        Throwable th = this.Y;
        this.Z.lazySet(null);
        if (th != null) {
            b1eVar.onError(th);
        } else {
            b1eVar.b();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i() {
        long j;
        if (this.y0.getAndIncrement() != 0) {
            return;
        }
        int iAddAndGet = 1;
        b1e b1eVar = (b1e) this.Z.get();
        int iAddAndGet2 = 1;
        while (b1eVar == null) {
            iAddAndGet2 = this.y0.addAndGet(-iAddAndGet2);
            if (iAddAndGet2 == 0) {
                return;
            }
            b1eVar = (b1e) this.Z.get();
            iAddAndGet = 1;
        }
        if (this.A0) {
            knd kndVar = this.b;
            int i = (this.o ? 1 : 0) ^ iAddAndGet;
            while (!this.w0) {
                boolean z = this.X;
                if (i != 0 && z && this.Y != null) {
                    kndVar.clear();
                    this.Z.lazySet(null);
                    b1eVar.onError(this.Y);
                    return;
                }
                b1eVar.c(null);
                if (z) {
                    this.Z.lazySet(null);
                    Throwable th = this.Y;
                    if (th != null) {
                        b1eVar.onError(th);
                        return;
                    } else {
                        b1eVar.b();
                        return;
                    }
                }
                iAddAndGet = this.y0.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            this.Z.lazySet(null);
            return;
        }
        knd kndVar2 = this.b;
        boolean z2 = !this.o;
        int iAddAndGet3 = iAddAndGet;
        boolean z3 = iAddAndGet;
        while (true) {
            long j2 = this.z0.get();
            long j3 = 0;
            boolean z4 = z3;
            while (true) {
                if (j2 == j3) {
                    j = j3;
                    break;
                }
                boolean z5 = this.X;
                Object objPoll = kndVar2.poll();
                boolean z6 = objPoll == null ? z4 : false;
                j = j3;
                if (h(z2, z5, z6, b1eVar, kndVar2)) {
                    return;
                }
                if (z6) {
                    break;
                }
                b1eVar.c(objPoll);
                j3 = j + 1;
                z4 = true;
            }
            if (j2 == j3 && h(z2, this.X, kndVar2.isEmpty(), b1eVar, kndVar2)) {
                return;
            }
            if (j != 0 && j2 != Long.MAX_VALUE) {
                this.z0.addAndGet(-j);
            }
            iAddAndGet3 = this.y0.addAndGet(-iAddAndGet3);
            if (iAddAndGet3 == 0) {
                return;
            } else {
                z3 = true;
            }
        }
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        i15.c(th, "onError called with a null Throwable.");
        if (this.X || this.w0) {
            xs7.F(th);
            return;
        }
        this.Y = th;
        this.X = true;
        Runnable runnable = (Runnable) this.c.getAndSet(null);
        if (runnable != null) {
            runnable.run();
        }
        i();
    }
}
