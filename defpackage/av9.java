package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class av9 implements nv9 {
    public final AtomicReference a;
    public final vu9 b;

    public av9(AtomicReference atomicReference, vu9 vu9Var) {
        this.a = atomicReference;
        this.b = vu9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nv9
    public final void a(bw9 bw9Var) {
        zu9 zu9Var;
        loop0: while (true) {
            zu9Var = (zu9) this.a.get();
            if (zu9Var != null) {
                break;
            }
            zu9 zu9Var2 = new zu9(this.b.call(), this.a);
            AtomicReference atomicReference = this.a;
            while (!atomicReference.compareAndSet(null, zu9Var2)) {
                if (atomicReference.get() != null) {
                    break;
                }
            }
            zu9Var = zu9Var2;
            break loop0;
        }
        wu9 wu9Var = new wu9(zu9Var, bw9Var);
        bw9Var.d(wu9Var);
        loop2: while (true) {
            AtomicReference atomicReference2 = zu9Var.c;
            wu9[] wu9VarArr = (wu9[]) atomicReference2.get();
            if (wu9VarArr != zu9.Z) {
                int length = wu9VarArr.length;
                wu9[] wu9VarArr2 = new wu9[length + 1];
                System.arraycopy(wu9VarArr, 0, wu9VarArr2, 0, length);
                wu9VarArr2[length] = wu9Var;
                while (!atomicReference2.compareAndSet(wu9VarArr, wu9VarArr2)) {
                    if (atomicReference2.get() != wu9VarArr) {
                        break;
                    }
                }
                break loop2;
            }
            break;
        }
        if (wu9Var.o) {
            zu9Var.a(wu9Var);
        } else {
            zu9Var.a.c(wu9Var);
        }
    }
}
