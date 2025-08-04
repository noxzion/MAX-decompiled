package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class dv9 extends tc3 {
    public final nv9 a;
    public final AtomicReference b;
    public final vu9 c;
    public final nv9 o;

    public dv9(av9 av9Var, nv9 nv9Var, AtomicReference atomicReference, vu9 vu9Var) {
        this.o = av9Var;
        this.a = nv9Var;
        this.b = atomicReference;
        this.c = vu9Var;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        this.o.a(bw9Var);
    }

    @Override // defpackage.tc3
    public final void x(su9 su9Var) {
        zu9 zu9Var;
        loop0: while (true) {
            AtomicReference atomicReference = this.b;
            zu9Var = (zu9) atomicReference.get();
            if (zu9Var != null && !zu9Var.h()) {
                break;
            }
            zu9 zu9Var2 = new zu9(this.c.call(), atomicReference);
            while (!atomicReference.compareAndSet(zu9Var, zu9Var2)) {
                if (atomicReference.get() != zu9Var) {
                    break;
                }
            }
            zu9Var = zu9Var2;
            break loop0;
        }
        AtomicBoolean atomicBoolean = zu9Var.o;
        boolean z = !atomicBoolean.get() && atomicBoolean.compareAndSet(false, true);
        try {
            su9Var.accept(zu9Var);
            if (z) {
                this.a.a(zu9Var);
            }
        } catch (Throwable th) {
            ek8.a0(th);
            if (z) {
                atomicBoolean.compareAndSet(true, false);
            }
            ek8.a0(th);
            throw i15.f(th);
        }
    }

    @Override // defpackage.tc3
    public final void y() {
        AtomicReference atomicReference = this.b;
        zu9 zu9Var = (zu9) atomicReference.get();
        if (zu9Var == null || !zu9Var.h()) {
            return;
        }
        while (!atomicReference.compareAndSet(zu9Var, null) && atomicReference.get() == zu9Var) {
        }
    }
}
