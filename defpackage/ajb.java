package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ajb extends tc3 {
    public static final zib[] c = new zib[0];
    public static final zib[] o = new zib[0];
    public final AtomicReference a = new AtomicReference(o);
    public Throwable b;

    @Override // defpackage.bw9
    public final void b() {
        AtomicReference atomicReference = this.a;
        Object obj = atomicReference.get();
        Object obj2 = c;
        if (obj == obj2) {
            return;
        }
        zib[] zibVarArr = (zib[]) atomicReference.getAndSet(obj2);
        for (zib zibVar : zibVarArr) {
            if (!zibVar.get()) {
                zibVar.a.b();
            }
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        i15.c(obj, "onNext called with a null value.");
        for (zib zibVar : (zib[]) this.a.get()) {
            if (!zibVar.get()) {
                zibVar.a.c(obj);
            }
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        if (this.a.get() == c) {
            xi4Var.f();
        }
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        i15.c(th, "onError called with a null Throwable.");
        AtomicReference atomicReference = this.a;
        Object obj = atomicReference.get();
        Object obj2 = c;
        if (obj == obj2) {
            xs7.F(th);
            return;
        }
        this.b = th;
        for (zib zibVar : (zib[]) atomicReference.getAndSet(obj2)) {
            if (zibVar.get()) {
                xs7.F(th);
            } else {
                zibVar.a.onError(th);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        zib zibVar = new zib(bw9Var, this);
        bw9Var.d(zibVar);
        while (true) {
            AtomicReference atomicReference = this.a;
            zib[] zibVarArr = (zib[]) atomicReference.get();
            if (zibVarArr == c) {
                Throwable th = this.b;
                if (th != null) {
                    bw9Var.onError(th);
                    return;
                } else {
                    bw9Var.b();
                    return;
                }
            }
            int length = zibVarArr.length;
            zib[] zibVarArr2 = new zib[length + 1];
            System.arraycopy(zibVarArr, 0, zibVarArr2, 0, length);
            zibVarArr2[length] = zibVar;
            while (!atomicReference.compareAndSet(zibVarArr, zibVarArr2)) {
                if (atomicReference.get() != zibVarArr) {
                    break;
                }
            }
            if (zibVar.get()) {
                z(zibVar);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(zib zibVar) {
        zib[] zibVarArr;
        while (true) {
            AtomicReference atomicReference = this.a;
            zib[] zibVarArr2 = (zib[]) atomicReference.get();
            if (zibVarArr2 == c || zibVarArr2 == (zibVarArr = o)) {
                return;
            }
            int length = zibVarArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (zibVarArr2[i] == zibVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length != 1) {
                zibVarArr = new zib[length - 1];
                System.arraycopy(zibVarArr2, 0, zibVarArr, 0, i);
                System.arraycopy(zibVarArr2, i + 1, zibVarArr, i, (length - i) - 1);
            }
            while (!atomicReference.compareAndSet(zibVarArr2, zibVarArr)) {
                if (atomicReference.get() != zibVarArr2) {
                    break;
                }
            }
            return;
        }
    }
}
