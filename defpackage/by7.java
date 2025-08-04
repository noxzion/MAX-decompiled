package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class by7 implements zhd {
    public final /* synthetic */ int a = 1;
    public final AtomicReference b;
    public final zhd c;

    public by7(AtomicReference atomicReference, zhd zhdVar) {
        this.b = atomicReference;
        this.c = zhdVar;
    }

    @Override // defpackage.zhd
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                this.c.a(obj);
                break;
            default:
                this.c.a(obj);
                break;
        }
    }

    @Override // defpackage.zhd
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                bj4.e(this.b, xi4Var);
                break;
            default:
                bj4.c(this.b, xi4Var);
                break;
        }
    }

    @Override // defpackage.zhd
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                this.c.onError(th);
                break;
            default:
                this.c.onError(th);
                break;
        }
    }

    public by7(zhd zhdVar, AtomicReference atomicReference) {
        this.c = zhdVar;
        this.b = atomicReference;
    }
}
