package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class zu9 extends AtomicReference implements bw9, xi4 {
    public static final wu9[] Y = new wu9[0];
    public static final wu9[] Z = new wu9[0];
    public final AtomicReference X;
    public final yu9 a;
    public boolean b;
    public final AtomicReference c = new AtomicReference(Y);
    public final AtomicBoolean o = new AtomicBoolean();

    public zu9(yu9 yu9Var, AtomicReference atomicReference) {
        this.a = yu9Var;
        this.X = atomicReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(wu9 wu9Var) {
        wu9[] wu9VarArr;
        while (true) {
            AtomicReference atomicReference = this.c;
            wu9[] wu9VarArr2 = (wu9[]) atomicReference.get();
            int length = wu9VarArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (wu9VarArr2[i].equals(wu9Var)) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                wu9VarArr = Y;
            } else {
                wu9[] wu9VarArr3 = new wu9[length - 1];
                System.arraycopy(wu9VarArr2, 0, wu9VarArr3, 0, i);
                System.arraycopy(wu9VarArr2, i + 1, wu9VarArr3, i, (length - i) - 1);
                wu9VarArr = wu9VarArr3;
            }
            while (!atomicReference.compareAndSet(wu9VarArr2, wu9VarArr)) {
                if (atomicReference.get() != wu9VarArr2) {
                    break;
                }
            }
            return;
        }
    }

    @Override // defpackage.bw9
    public final void b() {
        if (this.b) {
            return;
        }
        this.b = true;
        yu9 yu9Var = this.a;
        yu9Var.a();
        for (wu9 wu9Var : (wu9[]) this.c.getAndSet(Z)) {
            yu9Var.c(wu9Var);
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        if (this.b) {
            return;
        }
        yu9 yu9Var = this.a;
        yu9Var.b(obj);
        for (wu9 wu9Var : (wu9[]) this.c.get()) {
            yu9Var.c(wu9Var);
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (bj4.e(this, xi4Var)) {
            for (wu9 wu9Var : (wu9[]) this.c.get()) {
                this.a.c(wu9Var);
            }
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        AtomicReference atomicReference;
        this.c.set(Z);
        do {
            atomicReference = this.X;
            if (atomicReference.compareAndSet(this, null)) {
                break;
            }
        } while (atomicReference.get() == this);
        bj4.a(this);
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return this.c.get() == Z;
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        if (this.b) {
            xs7.F(th);
            return;
        }
        this.b = true;
        yu9 yu9Var = this.a;
        yu9Var.d(th);
        for (wu9 wu9Var : (wu9[]) this.c.getAndSet(Z)) {
            yu9Var.c(wu9Var);
        }
    }
}
