package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class qu9 extends AtomicReference implements bw9, xi4 {
    public static final pu9[] X = new pu9[0];
    public static final pu9[] Y = new pu9[0];
    public final AtomicReference b;
    public Throwable o;
    public final AtomicBoolean a = new AtomicBoolean();
    public final AtomicReference c = new AtomicReference();

    public qu9(AtomicReference atomicReference) {
        this.b = atomicReference;
        lazySet(X);
    }

    public final void a(pu9 pu9Var) {
        pu9[] pu9VarArr;
        pu9[] pu9VarArr2;
        do {
            pu9VarArr = (pu9[]) get();
            int length = pu9VarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (pu9VarArr[i] == pu9Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            pu9VarArr2 = X;
            if (length != 1) {
                pu9VarArr2 = new pu9[length - 1];
                System.arraycopy(pu9VarArr, 0, pu9VarArr2, 0, i);
                System.arraycopy(pu9VarArr, i + 1, pu9VarArr2, i, (length - i) - 1);
            }
        } while (!compareAndSet(pu9VarArr, pu9VarArr2));
    }

    @Override // defpackage.bw9
    public final void b() {
        this.c.lazySet(bj4.a);
        for (pu9 pu9Var : (pu9[]) getAndSet(Y)) {
            pu9Var.a.b();
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        for (pu9 pu9Var : (pu9[]) get()) {
            pu9Var.a.c(obj);
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        bj4.e(this.c, xi4Var);
    }

    @Override // defpackage.xi4
    public final void f() {
        AtomicReference atomicReference;
        getAndSet(Y);
        do {
            atomicReference = this.b;
            if (atomicReference.compareAndSet(this, null)) {
                break;
            }
        } while (atomicReference.get() == this);
        bj4.a(this.c);
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get() == Y;
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        AtomicReference atomicReference = this.c;
        Object obj = atomicReference.get();
        bj4 bj4Var = bj4.a;
        if (obj == bj4Var) {
            xs7.F(th);
            return;
        }
        this.o = th;
        atomicReference.lazySet(bj4Var);
        for (pu9 pu9Var : (pu9[]) getAndSet(Y)) {
            pu9Var.a.onError(th);
        }
    }
}
