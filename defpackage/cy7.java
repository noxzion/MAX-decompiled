package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class cy7 extends AtomicReference implements wx7, xi4, g73 {
    public final /* synthetic */ int a;
    public final zhd b;
    public final dhd c;

    public /* synthetic */ cy7(zhd zhdVar, dhd dhdVar, int i) {
        this.a = i;
        this.b = zhdVar;
        this.c = dhdVar;
    }

    @Override // defpackage.wx7
    public void a(Object obj) {
        this.b.a(obj);
    }

    @Override // defpackage.wx7
    public final void b() {
        switch (this.a) {
            case 0:
                xi4 xi4Var = (xi4) get();
                if (xi4Var != bj4.a && compareAndSet(xi4Var, null)) {
                    this.c.k(new by7(this.b, this));
                    break;
                }
                break;
            default:
                this.c.k(new d4b(this, 3, this.b));
                break;
        }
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
