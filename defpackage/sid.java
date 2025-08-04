package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class sid extends dhd implements zhd {
    public static final rid[] X = new rid[0];
    public static final rid[] Y = new rid[0];
    public Object c;
    public Throwable o;
    public final AtomicBoolean b = new AtomicBoolean();
    public final AtomicReference a = new AtomicReference(X);

    @Override // defpackage.zhd
    public final void a(Object obj) {
        i15.c(obj, "onSuccess called with a null value.");
        if (this.b.compareAndSet(false, true)) {
            this.c = obj;
            for (rid ridVar : (rid[]) this.a.getAndSet(Y)) {
                ridVar.a.a(obj);
            }
        }
    }

    @Override // defpackage.zhd
    public final void d(xi4 xi4Var) {
        if (this.a.get() == Y) {
            xi4Var.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dhd
    public final void l(zhd zhdVar) {
        rid ridVar = new rid(zhdVar, this);
        zhdVar.d(ridVar);
        while (true) {
            AtomicReference atomicReference = this.a;
            rid[] ridVarArr = (rid[]) atomicReference.get();
            if (ridVarArr == Y) {
                Throwable th = this.o;
                if (th != null) {
                    zhdVar.onError(th);
                    return;
                } else {
                    zhdVar.a(this.c);
                    return;
                }
            }
            int length = ridVarArr.length;
            rid[] ridVarArr2 = new rid[length + 1];
            System.arraycopy(ridVarArr, 0, ridVarArr2, 0, length);
            ridVarArr2[length] = ridVar;
            while (!atomicReference.compareAndSet(ridVarArr, ridVarArr2)) {
                if (atomicReference.get() != ridVarArr) {
                    break;
                }
            }
            if (ridVar.h()) {
                o(ridVar);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o(rid ridVar) {
        rid[] ridVarArr;
        while (true) {
            AtomicReference atomicReference = this.a;
            rid[] ridVarArr2 = (rid[]) atomicReference.get();
            int length = ridVarArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (ridVarArr2[i] == ridVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                ridVarArr = X;
            } else {
                rid[] ridVarArr3 = new rid[length - 1];
                System.arraycopy(ridVarArr2, 0, ridVarArr3, 0, i);
                System.arraycopy(ridVarArr2, i + 1, ridVarArr3, i, (length - i) - 1);
                ridVarArr = ridVarArr3;
            }
            while (!atomicReference.compareAndSet(ridVarArr2, ridVarArr)) {
                if (atomicReference.get() != ridVarArr2) {
                    break;
                }
            }
            return;
        }
    }

    @Override // defpackage.zhd
    public final void onError(Throwable th) {
        i15.c(th, "onError called with a null Throwable.");
        if (!this.b.compareAndSet(false, true)) {
            xs7.F(th);
            return;
        }
        this.o = th;
        for (rid ridVar : (rid[]) this.a.getAndSet(Y)) {
            ridVar.a.onError(th);
        }
    }
}
