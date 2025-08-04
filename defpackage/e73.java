package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class e73 extends AtomicReference implements g73, xi4, Runnable, zhd {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public Object o;

    public e73(g73 g73Var, qmc qmcVar) {
        this.a = 0;
        this.b = g73Var;
        this.c = qmcVar;
    }

    @Override // defpackage.zhd
    public void a(Object obj) {
        ((zhd) this.b).a(obj);
    }

    @Override // defpackage.g73, defpackage.bw9
    public void b() {
        switch (this.a) {
            case 0:
                bj4.c(this, ((qmc) this.c).b(this));
                break;
            default:
                ((g73) this.b).b();
                break;
        }
    }

    @Override // defpackage.g73, defpackage.zhd
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                if (bj4.e(this, xi4Var)) {
                    ((g73) this.b).d(this);
                    break;
                }
                break;
            case 1:
                bj4.e(this, xi4Var);
                break;
            default:
                bj4.e(this, xi4Var);
                break;
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        switch (this.a) {
            case 0:
                bj4.a(this);
                break;
            case 1:
                bj4.a(this);
                bw1 bw1Var = (bw1) this.c;
                bw1Var.getClass();
                bj4.a(bw1Var);
                break;
            default:
                bj4.a(this);
                bw1 bw1Var2 = (bw1) this.c;
                bw1Var2.getClass();
                bj4.a(bw1Var2);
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
                this.o = th;
                bj4.c(this, ((qmc) this.c).b(this));
                break;
            case 1:
                ((g73) this.b).onError(th);
                break;
            default:
                ((zhd) this.b).onError(th);
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Throwable th = (Throwable) this.o;
                g73 g73Var = (g73) this.b;
                if (th == null) {
                    g73Var.b();
                    break;
                } else {
                    this.o = null;
                    g73Var.onError(th);
                    break;
                }
            case 1:
                ((v63) this.o).i(this);
                break;
            default:
                ((dhd) this.o).k(this);
                break;
        }
    }

    public e73(zhd zhdVar, dhd dhdVar) {
        this.a = 2;
        this.b = zhdVar;
        this.o = dhdVar;
        this.c = new bw1(2);
    }

    public e73(g73 g73Var, v63 v63Var) {
        this.a = 1;
        this.b = g73Var;
        this.o = v63Var;
        this.c = new bw1(2);
    }
}
