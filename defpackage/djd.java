package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class djd extends AtomicReference implements zhd {
    public final cjd a;
    public final int b;

    public djd(cjd cjdVar, int i) {
        this.a = cjdVar;
        this.b = i;
    }

    @Override // defpackage.zhd
    public final void a(Object obj) {
        cjd cjdVar = this.a;
        zhd zhdVar = cjdVar.a;
        Object[] objArr = cjdVar.o;
        if (objArr != null) {
            objArr[this.b] = obj;
        }
        if (cjdVar.decrementAndGet() == 0) {
            try {
                Object objMo45apply = cjdVar.b.mo45apply(objArr);
                Objects.requireNonNull(objMo45apply, "The zipper returned a null value");
                cjdVar.o = null;
                zhdVar.a(objMo45apply);
            } catch (Throwable th) {
                ek8.a0(th);
                cjdVar.o = null;
                zhdVar.onError(th);
            }
        }
    }

    @Override // defpackage.zhd
    public final void d(xi4 xi4Var) {
        bj4.e(this, xi4Var);
    }

    @Override // defpackage.zhd
    public final void onError(Throwable th) {
        this.a.a(th, this.b);
    }
}
