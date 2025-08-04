package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ihd extends AtomicReference implements nhd, xi4, g73 {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public ihd(zhd zhdVar) {
        this.b = zhdVar;
    }

    public void a(Object obj) {
        xi4 xi4Var;
        Object obj2 = get();
        bj4 bj4Var = bj4.a;
        if (obj2 == bj4Var || (xi4Var = (xi4) getAndSet(bj4Var)) == bj4Var) {
            return;
        }
        zhd zhdVar = (zhd) this.b;
        try {
            if (obj == null) {
                zhdVar.onError(i15.b("onSuccess called with a null value."));
            } else {
                zhdVar.a(obj);
            }
            if (xi4Var != null) {
                xi4Var.f();
            }
        } catch (Throwable th) {
            if (xi4Var != null) {
                xi4Var.f();
            }
            throw th;
        }
    }

    @Override // defpackage.g73, defpackage.bw9
    public void b() {
        vt9 vt9Var = (vt9) this.b;
        vt9Var.X.c(this);
        vt9Var.b();
    }

    public boolean c(Throwable th) {
        xi4 xi4Var;
        if (th == null) {
            th = i15.b("onError called with a null Throwable.");
        }
        Object obj = get();
        bj4 bj4Var = bj4.a;
        if (obj == bj4Var || (xi4Var = (xi4) getAndSet(bj4Var)) == bj4Var) {
            return false;
        }
        try {
            ((zhd) this.b).onError(th);
        } finally {
            if (xi4Var != null) {
                xi4Var.f();
            }
        }
    }

    @Override // defpackage.g73, defpackage.zhd
    public void d(xi4 xi4Var) {
        bj4.e(this, xi4Var);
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

    @Override // defpackage.g73, defpackage.zhd
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                if (!c(th)) {
                    xs7.F(th);
                    break;
                }
                break;
            default:
                vt9 vt9Var = (vt9) this.b;
                vt9Var.X.c(this);
                vt9Var.onError(th);
                break;
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        switch (this.a) {
            case 0:
                return ihd.class.getSimpleName() + "{" + super.toString() + "}";
            default:
                return super.toString();
        }
    }

    public ihd(vt9 vt9Var) {
        this.b = vt9Var;
    }
}
