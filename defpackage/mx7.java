package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class mx7 extends AtomicReference implements wx7, xi4, zhd {
    public final /* synthetic */ int a;
    public final wx7 b;
    public final j26 c;

    public /* synthetic */ mx7(wx7 wx7Var, j26 j26Var, int i) {
        this.a = i;
        this.b = wx7Var;
        this.c = j26Var;
    }

    @Override // defpackage.wx7
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                try {
                    Object objMo45apply = this.c.mo45apply(obj);
                    Objects.requireNonNull(objMo45apply, "The mapper returned a null SingleSource");
                    dhd dhdVar = (dhd) objMo45apply;
                    if (!h()) {
                        dhdVar.k(new b2b(this, this.b, false, 23));
                        break;
                    }
                } catch (Throwable th) {
                    ek8.a0(th);
                    onError(th);
                    return;
                }
                break;
            default:
                try {
                    Object objMo45apply2 = this.c.mo45apply(obj);
                    Objects.requireNonNull(objMo45apply2, "The mapper returned a null MaybeSource");
                    ay7 ay7Var = (ay7) objMo45apply2;
                    if (!h()) {
                        ay7Var.a(new f2b(this, this.b, false, 7));
                        break;
                    }
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    onError(th2);
                }
                break;
        }
    }

    @Override // defpackage.wx7
    public void b() {
        this.b.b();
    }

    @Override // defpackage.wx7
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

    @Override // defpackage.wx7
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                this.b.onError(th);
                break;
            default:
                this.b.onError(th);
                break;
        }
    }
}
