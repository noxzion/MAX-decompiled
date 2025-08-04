package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ghd extends dhd implements zhd {
    public static final fhd[] Y = new fhd[0];
    public static final fhd[] Z = new fhd[0];
    public Throwable X;
    public final dhd a;
    public final AtomicInteger b = new AtomicInteger();
    public final AtomicReference c = new AtomicReference(Y);
    public Object o;

    public ghd(yhd yhdVar) {
        this.a = yhdVar;
    }

    @Override // defpackage.zhd
    public final void a(Object obj) {
        this.o = obj;
        for (fhd fhdVar : (fhd[]) this.c.getAndSet(Z)) {
            if (!fhdVar.get()) {
                fhdVar.a.a(obj);
            }
        }
    }

    @Override // defpackage.zhd
    public final void d(xi4 xi4Var) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dhd
    public final void l(zhd zhdVar) {
        fhd fhdVar = new fhd(zhdVar, this);
        zhdVar.d(fhdVar);
        while (true) {
            AtomicReference atomicReference = this.c;
            fhd[] fhdVarArr = (fhd[]) atomicReference.get();
            if (fhdVarArr == Z) {
                Throwable th = this.X;
                if (th != null) {
                    zhdVar.onError(th);
                    return;
                } else {
                    zhdVar.a(this.o);
                    return;
                }
            }
            int length = fhdVarArr.length;
            fhd[] fhdVarArr2 = new fhd[length + 1];
            System.arraycopy(fhdVarArr, 0, fhdVarArr2, 0, length);
            fhdVarArr2[length] = fhdVar;
            while (!atomicReference.compareAndSet(fhdVarArr, fhdVarArr2)) {
                if (atomicReference.get() != fhdVarArr) {
                    break;
                }
            }
            if (fhdVar.get()) {
                o(fhdVar);
            }
            if (this.b.getAndIncrement() == 0) {
                this.a.k(this);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o(fhd fhdVar) {
        fhd[] fhdVarArr;
        while (true) {
            AtomicReference atomicReference = this.c;
            fhd[] fhdVarArr2 = (fhd[]) atomicReference.get();
            int length = fhdVarArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (fhdVarArr2[i] == fhdVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                fhdVarArr = Y;
            } else {
                fhd[] fhdVarArr3 = new fhd[length - 1];
                System.arraycopy(fhdVarArr2, 0, fhdVarArr3, 0, i);
                System.arraycopy(fhdVarArr2, i + 1, fhdVarArr3, i, (length - i) - 1);
                fhdVarArr = fhdVarArr3;
            }
            while (!atomicReference.compareAndSet(fhdVarArr2, fhdVarArr)) {
                if (atomicReference.get() != fhdVarArr2) {
                    break;
                }
            }
            return;
        }
    }

    @Override // defpackage.zhd
    public final void onError(Throwable th) {
        this.X = th;
        for (fhd fhdVar : (fhd[]) this.c.getAndSet(Z)) {
            if (!fhdVar.get()) {
                fhdVar.a.onError(th);
            }
        }
    }
}
