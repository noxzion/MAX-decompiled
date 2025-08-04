package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class zt9 extends AtomicInteger implements bw9, xi4 {
    public final AtomicInteger X;
    public final ey Y;
    public final j26 Z;
    public final /* synthetic */ int a;
    public final bw9 b;
    public final boolean c;
    public final n83 o;
    public final AtomicReference w0;
    public xi4 x0;
    public volatile boolean y0;

    public zt9(bw9 bw9Var, j26 j26Var, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = bw9Var;
                this.Z = j26Var;
                this.c = false;
                this.o = new n83();
                this.Y = new ey();
                this.X = new AtomicInteger(1);
                this.w0 = new AtomicReference();
                break;
            default:
                this.b = bw9Var;
                this.Z = j26Var;
                this.c = false;
                this.o = new n83();
                this.Y = new ey();
                this.X = new AtomicInteger(1);
                this.w0 = new AtomicReference();
                break;
        }
    }

    public final void a() {
        switch (this.a) {
            case 0:
                bw9 bw9Var = this.b;
                AtomicInteger atomicInteger = this.X;
                AtomicReference atomicReference = this.w0;
                int iAddAndGet = 1;
                while (!this.y0) {
                    if (!this.c && ((Throwable) this.Y.get()) != null) {
                        knd kndVar = (knd) this.w0.get();
                        if (kndVar != null) {
                            kndVar.clear();
                        }
                        this.Y.d(bw9Var);
                        break;
                    } else {
                        boolean z = atomicInteger.get() == 0;
                        knd kndVar2 = (knd) atomicReference.get();
                        Object objPoll = kndVar2 != null ? kndVar2.poll() : null;
                        boolean z2 = objPoll == null;
                        if (z && z2) {
                            this.Y.d(bw9Var);
                            break;
                        } else if (z2) {
                            iAddAndGet = addAndGet(-iAddAndGet);
                            if (iAddAndGet == 0) {
                                break;
                            }
                        } else {
                            bw9Var.c(objPoll);
                        }
                    }
                }
                knd kndVar3 = (knd) this.w0.get();
                if (kndVar3 != null) {
                    kndVar3.clear();
                    break;
                }
                break;
            default:
                bw9 bw9Var2 = this.b;
                AtomicInteger atomicInteger2 = this.X;
                AtomicReference atomicReference2 = this.w0;
                int iAddAndGet2 = 1;
                while (!this.y0) {
                    if (!this.c && ((Throwable) this.Y.get()) != null) {
                        knd kndVar4 = (knd) this.w0.get();
                        if (kndVar4 != null) {
                            kndVar4.clear();
                        }
                        this.Y.d(bw9Var2);
                        break;
                    } else {
                        boolean z3 = atomicInteger2.get() == 0;
                        knd kndVar5 = (knd) atomicReference2.get();
                        Object objPoll2 = kndVar5 != null ? kndVar5.poll() : null;
                        boolean z4 = objPoll2 == null;
                        if (z3 && z4) {
                            this.Y.d(this.b);
                            break;
                        } else if (z4) {
                            iAddAndGet2 = addAndGet(-iAddAndGet2);
                            if (iAddAndGet2 == 0) {
                                break;
                            }
                        } else {
                            bw9Var2.c(objPoll2);
                        }
                    }
                }
                knd kndVar6 = (knd) this.w0.get();
                if (kndVar6 != null) {
                    kndVar6.clear();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.bw9
    public final void b() {
        switch (this.a) {
            case 0:
                this.X.decrementAndGet();
                if (getAndIncrement() == 0) {
                    a();
                    break;
                }
                break;
            default:
                this.X.decrementAndGet();
                if (getAndIncrement() == 0) {
                    a();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        switch (this.a) {
            case 0:
                try {
                    Object objMo45apply = this.Z.mo45apply(obj);
                    Objects.requireNonNull(objMo45apply, "The mapper returned a null MaybeSource");
                    ay7 ay7Var = (ay7) objMo45apply;
                    this.X.getAndIncrement();
                    ex7 ex7Var = new ex7(this);
                    if (!this.y0 && this.o.a(ex7Var)) {
                        ay7Var.a(ex7Var);
                        break;
                    }
                } catch (Throwable th) {
                    ek8.a0(th);
                    this.x0.f();
                    onError(th);
                }
                break;
            default:
                try {
                    Object objMo45apply2 = this.Z.mo45apply(obj);
                    Objects.requireNonNull(objMo45apply2, "The mapper returned a null SingleSource");
                    dhd dhdVar = (dhd) objMo45apply2;
                    this.X.getAndIncrement();
                    at9 at9Var = new at9(this, 2);
                    if (!this.y0 && this.o.a(at9Var)) {
                        dhdVar.k(at9Var);
                        break;
                    }
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    this.x0.f();
                    onError(th2);
                    return;
                }
                break;
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                if (bj4.g(this.x0, xi4Var)) {
                    this.x0 = xi4Var;
                    this.b.d(this);
                    break;
                }
                break;
            default:
                if (bj4.g(this.x0, xi4Var)) {
                    this.x0 = xi4Var;
                    this.b.d(this);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        switch (this.a) {
            case 0:
                this.y0 = true;
                this.x0.f();
                this.o.f();
                this.Y.b();
                break;
            default:
                this.y0 = true;
                this.x0.f();
                this.o.f();
                this.Y.b();
                break;
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        switch (this.a) {
        }
        return this.y0;
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                this.X.decrementAndGet();
                if (this.Y.a(th)) {
                    if (!this.c) {
                        this.o.f();
                    }
                    if (getAndIncrement() == 0) {
                        a();
                        break;
                    }
                }
                break;
            default:
                this.X.decrementAndGet();
                if (this.Y.a(th)) {
                    if (!this.c) {
                        this.o.f();
                    }
                    if (getAndIncrement() == 0) {
                        a();
                        break;
                    }
                }
                break;
        }
    }
}
