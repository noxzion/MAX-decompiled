package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class kx7 extends AtomicReference implements bw9, wx7, xi4, zhd {
    public final /* synthetic */ int a;
    public final bw9 b;
    public final j26 c;

    public /* synthetic */ kx7(bw9 bw9Var, j26 j26Var, int i) {
        this.a = i;
        this.b = bw9Var;
        this.c = j26Var;
    }

    @Override // defpackage.wx7
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                try {
                    Object objMo45apply = this.c.mo45apply(obj);
                    Objects.requireNonNull(objMo45apply, "The mapper returned a null Publisher");
                    nv9 nv9Var = (nv9) objMo45apply;
                    if (!h()) {
                        nv9Var.a(this);
                        break;
                    }
                } catch (Throwable th) {
                    ek8.a0(th);
                    this.b.onError(th);
                    return;
                }
                break;
            default:
                try {
                    Object objMo45apply2 = this.c.mo45apply(obj);
                    Objects.requireNonNull(objMo45apply2, "The mapper returned a null Publisher");
                    nv9 nv9Var2 = (nv9) objMo45apply2;
                    if (!h()) {
                        nv9Var2.a(this);
                        break;
                    }
                } catch (Throwable th2) {
                    ek8.a0(th2);
                    this.b.onError(th2);
                }
                break;
        }
    }

    @Override // defpackage.bw9
    public final void b() {
        switch (this.a) {
            case 0:
                this.b.b();
                break;
            default:
                this.b.b();
                break;
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        switch (this.a) {
            case 0:
                this.b.c(obj);
                break;
            default:
                this.b.c(obj);
                break;
        }
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                bj4.c(this, xi4Var);
                break;
            default:
                bj4.c(this, xi4Var);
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

    @Override // defpackage.bw9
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
