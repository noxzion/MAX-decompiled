package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ux7 extends AtomicReference implements wx7, xi4, Runnable, zhd {
    public final Object X;
    public final /* synthetic */ int a;
    public final qmc b;
    public Object c;
    public Throwable o;

    public /* synthetic */ ux7(Object obj, qmc qmcVar, int i) {
        this.a = i;
        this.X = obj;
        this.b = qmcVar;
    }

    @Override // defpackage.wx7
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                this.c = obj;
                bj4.c(this, this.b.b(this));
                break;
            default:
                this.c = obj;
                bj4.c(this, this.b.b(this));
                break;
        }
    }

    @Override // defpackage.wx7
    public void b() {
        bj4.c(this, this.b.b(this));
    }

    @Override // defpackage.wx7
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                if (bj4.e(this, xi4Var)) {
                    ((wx7) this.X).d(this);
                    break;
                }
                break;
            default:
                if (bj4.e(this, xi4Var)) {
                    ((zhd) this.X).d(this);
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
                this.o = th;
                bj4.c(this, this.b.b(this));
                break;
            default:
                this.o = th;
                bj4.c(this, this.b.b(this));
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Throwable th = this.o;
                wx7 wx7Var = (wx7) this.X;
                if (th == null) {
                    Object obj = this.c;
                    if (obj == null) {
                        wx7Var.b();
                        break;
                    } else {
                        this.c = null;
                        wx7Var.a(obj);
                        break;
                    }
                } else {
                    this.o = null;
                    wx7Var.onError(th);
                    break;
                }
            default:
                Throwable th2 = this.o;
                zhd zhdVar = (zhd) this.X;
                if (th2 == null) {
                    zhdVar.a(this.c);
                    break;
                } else {
                    zhdVar.onError(th2);
                    break;
                }
        }
    }
}
