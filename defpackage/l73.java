package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class l73 extends v63 implements g73 {
    public Throwable c;
    public static final k73[] o = new k73[0];
    public static final k73[] X = new k73[0];
    public final AtomicBoolean b = new AtomicBoolean();
    public final AtomicReference a = new AtomicReference(o);

    @Override // defpackage.g73, defpackage.bw9
    public final void b() {
        if (this.b.compareAndSet(false, true)) {
            for (k73 k73Var : (k73[]) this.a.getAndSet(X)) {
                k73Var.a.b();
            }
        }
    }

    @Override // defpackage.g73, defpackage.zhd
    public final void d(xi4 xi4Var) {
        if (this.a.get() == X) {
            xi4Var.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.v63
    public final void j(g73 g73Var) {
        k73 k73Var = new k73(g73Var, this);
        g73Var.d(k73Var);
        while (true) {
            AtomicReference atomicReference = this.a;
            k73[] k73VarArr = (k73[]) atomicReference.get();
            if (k73VarArr == X) {
                Throwable th = this.c;
                if (th != null) {
                    g73Var.onError(th);
                    return;
                } else {
                    g73Var.b();
                    return;
                }
            }
            int length = k73VarArr.length;
            k73[] k73VarArr2 = new k73[length + 1];
            System.arraycopy(k73VarArr, 0, k73VarArr2, 0, length);
            k73VarArr2[length] = k73Var;
            while (!atomicReference.compareAndSet(k73VarArr, k73VarArr2)) {
                if (atomicReference.get() != k73VarArr) {
                    break;
                }
            }
            if (k73Var.h()) {
                m(k73Var);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(k73 k73Var) {
        k73[] k73VarArr;
        while (true) {
            AtomicReference atomicReference = this.a;
            k73[] k73VarArr2 = (k73[]) atomicReference.get();
            int length = k73VarArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (k73VarArr2[i] == k73Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                k73VarArr = o;
            } else {
                k73[] k73VarArr3 = new k73[length - 1];
                System.arraycopy(k73VarArr2, 0, k73VarArr3, 0, i);
                System.arraycopy(k73VarArr2, i + 1, k73VarArr3, i, (length - i) - 1);
                k73VarArr = k73VarArr3;
            }
            while (!atomicReference.compareAndSet(k73VarArr2, k73VarArr)) {
                if (atomicReference.get() != k73VarArr2) {
                    break;
                }
            }
            return;
        }
    }

    @Override // defpackage.g73, defpackage.zhd
    public final void onError(Throwable th) {
        i15.c(th, "onError called with a null Throwable.");
        if (!this.b.compareAndSet(false, true)) {
            xs7.F(th);
            return;
        }
        this.c = th;
        for (k73 k73Var : (k73[]) this.a.getAndSet(X)) {
            k73Var.a.onError(th);
        }
    }
}
