package defpackage;

import io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ohd extends AtomicReference implements zhd, xi4 {
    public final /* synthetic */ int a;
    public final zhd b;
    public final j26 c;

    public /* synthetic */ ohd(int i, j26 j26Var, zhd zhdVar) {
        this.a = i;
        this.b = zhdVar;
        this.c = j26Var;
    }

    @Override // defpackage.zhd
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                zhd zhdVar = this.b;
                try {
                    Object objMo45apply = this.c.mo45apply(obj);
                    Objects.requireNonNull(objMo45apply, "The single returned by the mapper is null");
                    dhd dhdVar = (dhd) objMo45apply;
                    if (!h()) {
                        dhdVar.k(new by7(this, zhdVar));
                        break;
                    }
                } catch (Throwable th) {
                    ek8.a0(th);
                    zhdVar.onError(th);
                    return;
                }
                break;
            default:
                this.b.a(obj);
                break;
        }
    }

    @Override // defpackage.zhd
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                if (bj4.e(this, xi4Var)) {
                    this.b.d(this);
                    break;
                }
                break;
            default:
                if (bj4.e(this, xi4Var)) {
                    this.b.d(this);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        switch (this.a) {
            case 0:
                bj4.a(this);
                break;
            default:
                bj4.a(this);
                break;
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        switch (this.a) {
        }
        return bj4.b((xi4) get());
    }

    @Override // defpackage.zhd
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                this.b.onError(th);
                break;
            default:
                zhd zhdVar = this.b;
                try {
                    Object objMo45apply = this.c.mo45apply(th);
                    Objects.requireNonNull(objMo45apply, "The nextFunction returned a null SingleSource.");
                    ((dhd) objMo45apply).k(new d4b(this, 3, zhdVar));
                    break;
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    zhdVar.onError(new CompositeException(th, th2));
                }
        }
    }
}
