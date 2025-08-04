package defpackage;

import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class bw1 extends AtomicReference implements xi4, g73 {
    public final /* synthetic */ int a;

    public /* synthetic */ bw1(int i) {
        this.a = i;
    }

    @Override // defpackage.g73, defpackage.bw9
    public void b() {
        lazySet(bj4.a);
    }

    @Override // defpackage.g73, defpackage.zhd
    public void d(xi4 xi4Var) {
        bj4.e(this, xi4Var);
    }

    @Override // defpackage.xi4
    public final void f() {
        lic licVar;
        switch (this.a) {
            case 0:
                if (get() != null && (licVar = (lic) getAndSet(null)) != null) {
                    try {
                        licVar.a.cancel(null);
                        break;
                    } catch (Throwable th) {
                        ek8.a0(th);
                        xs7.F(th);
                        return;
                    }
                }
                break;
            case 1:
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
            case 0:
                return get() == null;
            case 1:
                return get() == bj4.a;
            default:
                return bj4.b((xi4) get());
        }
    }

    @Override // defpackage.g73, defpackage.zhd
    public void onError(Throwable th) {
        lazySet(bj4.a);
        xs7.F(new OnErrorNotImplementedException(th));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bw1(Object obj) {
        super(obj);
        this.a = 0;
    }

    public bw1(bw1 bw1Var) {
        this.a = 2;
        lazySet(bw1Var);
    }
}
