package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ru9 extends tc3 {
    public final nv9 a;
    public final AtomicReference b = new AtomicReference();

    public ru9(ts9 ts9Var) {
        this.a = ts9Var;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        qu9 qu9Var;
        pu9[] pu9VarArr;
        pu9[] pu9VarArr2;
        loop0: while (true) {
            AtomicReference atomicReference = this.b;
            qu9Var = (qu9) atomicReference.get();
            if (qu9Var != null) {
                break;
            }
            qu9 qu9Var2 = new qu9(atomicReference);
            while (!atomicReference.compareAndSet(qu9Var, qu9Var2)) {
                if (atomicReference.get() != qu9Var) {
                    break;
                }
            }
            qu9Var = qu9Var2;
            break loop0;
        }
        pu9 pu9Var = new pu9(bw9Var, qu9Var);
        bw9Var.d(pu9Var);
        do {
            pu9VarArr = (pu9[]) qu9Var.get();
            if (pu9VarArr == qu9.Y) {
                Throwable th = qu9Var.o;
                if (th != null) {
                    bw9Var.onError(th);
                    return;
                } else {
                    bw9Var.b();
                    return;
                }
            }
            int length = pu9VarArr.length;
            pu9VarArr2 = new pu9[length + 1];
            System.arraycopy(pu9VarArr, 0, pu9VarArr2, 0, length);
            pu9VarArr2[length] = pu9Var;
        } while (!qu9Var.compareAndSet(pu9VarArr, pu9VarArr2));
        if (pu9Var.h()) {
            qu9Var.a(pu9Var);
        }
    }

    @Override // defpackage.tc3
    public final void x(su9 su9Var) {
        qu9 qu9Var;
        loop0: while (true) {
            AtomicReference atomicReference = this.b;
            qu9Var = (qu9) atomicReference.get();
            if (qu9Var != null && !qu9Var.h()) {
                break;
            }
            qu9 qu9Var2 = new qu9(atomicReference);
            while (!atomicReference.compareAndSet(qu9Var, qu9Var2)) {
                if (atomicReference.get() != qu9Var) {
                    break;
                }
            }
            qu9Var = qu9Var2;
            break loop0;
        }
        AtomicBoolean atomicBoolean = qu9Var.a;
        boolean z = false;
        if (!atomicBoolean.get() && atomicBoolean.compareAndSet(false, true)) {
            z = true;
        }
        try {
            su9Var.accept(qu9Var);
            if (z) {
                this.a.a(qu9Var);
            }
        } catch (Throwable th) {
            ek8.a0(th);
            throw i15.f(th);
        }
    }

    @Override // defpackage.tc3
    public final void y() {
        AtomicReference atomicReference = this.b;
        qu9 qu9Var = (qu9) atomicReference.get();
        if (qu9Var == null || !qu9Var.h()) {
            return;
        }
        while (!atomicReference.compareAndSet(qu9Var, null) && atomicReference.get() == qu9Var) {
        }
    }
}
