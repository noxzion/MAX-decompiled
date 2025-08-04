package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class vw extends tc3 {
    public final AtomicReference a = new AtomicReference(o);
    public Throwable b;
    public Object c;
    public static final uw[] o = new uw[0];
    public static final uw[] X = new uw[0];

    @Override // defpackage.bw9
    public final void b() {
        AtomicReference atomicReference = this.a;
        Object obj = atomicReference.get();
        Object obj2 = X;
        if (obj == obj2) {
            return;
        }
        Object obj3 = this.c;
        uw[] uwVarArr = (uw[]) atomicReference.getAndSet(obj2);
        int i = 0;
        if (obj3 != null) {
            int length = uwVarArr.length;
            while (i < length) {
                uwVarArr[i].e(obj3);
                i++;
            }
            return;
        }
        int length2 = uwVarArr.length;
        while (i < length2) {
            uw uwVar = uwVarArr[i];
            if (!uwVar.h()) {
                uwVar.a.b();
            }
            i++;
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        i15.c(obj, "onNext called with a null value.");
        if (this.a.get() == X) {
            return;
        }
        this.c = obj;
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (this.a.get() == X) {
            xi4Var.f();
        }
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        i15.c(th, "onError called with a null Throwable.");
        AtomicReference atomicReference = this.a;
        Object obj = atomicReference.get();
        Object obj2 = X;
        if (obj == obj2) {
            xs7.F(th);
            return;
        }
        this.c = null;
        this.b = th;
        for (uw uwVar : (uw[]) atomicReference.getAndSet(obj2)) {
            if (uwVar.h()) {
                xs7.F(th);
            } else {
                uwVar.a.onError(th);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        uw uwVar = new uw(bw9Var, this);
        bw9Var.d(uwVar);
        while (true) {
            AtomicReference atomicReference = this.a;
            uw[] uwVarArr = (uw[]) atomicReference.get();
            if (uwVarArr != X) {
                int length = uwVarArr.length;
                uw[] uwVarArr2 = new uw[length + 1];
                System.arraycopy(uwVarArr, 0, uwVarArr2, 0, length);
                uwVarArr2[length] = uwVar;
                while (!atomicReference.compareAndSet(uwVarArr, uwVarArr2)) {
                    if (atomicReference.get() != uwVarArr) {
                        break;
                    }
                }
                if (uwVar.h()) {
                    z(uwVar);
                    return;
                }
                return;
            }
            Throwable th = this.b;
            if (th != null) {
                bw9Var.onError(th);
                return;
            }
            Object obj = this.c;
            if (obj != null) {
                uwVar.e(obj);
                return;
            } else {
                if (uwVar.h()) {
                    return;
                }
                uwVar.a.b();
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(uw uwVar) {
        uw[] uwVarArr;
        while (true) {
            AtomicReference atomicReference = this.a;
            uw[] uwVarArr2 = (uw[]) atomicReference.get();
            int length = uwVarArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (uwVarArr2[i] == uwVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                uwVarArr = o;
            } else {
                uw[] uwVarArr3 = new uw[length - 1];
                System.arraycopy(uwVarArr2, 0, uwVarArr3, 0, i);
                System.arraycopy(uwVarArr2, i + 1, uwVarArr3, i, (length - i) - 1);
                uwVarArr = uwVarArr3;
            }
            while (!atomicReference.compareAndSet(uwVarArr2, uwVarArr)) {
                if (atomicReference.get() != uwVarArr2) {
                    break;
                }
            }
            return;
        }
    }
}
