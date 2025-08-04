package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class fn5 extends AtomicReference implements zhd, bw9 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ fn5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.zhd
    public void a(Object obj) {
        switch (this.a) {
            case 0:
                gn5 gn5Var = (gn5) this.b;
                gn5Var.D0 = obj;
                gn5Var.E0 = 2;
                gn5Var.a();
                break;
            case 1:
                zs9 zs9Var = (zs9) this.b;
                zs9Var.z0 = obj;
                zs9Var.A0 = 2;
                zs9Var.a();
                break;
            default:
                ((zhd) this.b).a(obj);
                break;
        }
    }

    @Override // defpackage.bw9
    public void b() {
        gv9 gv9Var = (gv9) this.b;
        bj4.a(gv9Var.Y);
        if (gv9Var.getAndIncrement() == 0) {
            gv9Var.c.d(gv9Var.a);
        }
    }

    @Override // defpackage.bw9
    public void c(Object obj) {
        ((gv9) this.b).a();
    }

    @Override // defpackage.zhd
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                bj4.c(this, xi4Var);
                break;
            case 1:
                bj4.c(this, xi4Var);
                break;
            case 2:
                bj4.e(this, xi4Var);
                break;
            default:
                bj4.e(this, xi4Var);
                break;
        }
    }

    @Override // defpackage.zhd
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                gn5 gn5Var = (gn5) this.b;
                if (gn5Var.a.a(th)) {
                    if (gn5Var.c != 3) {
                        gn5Var.X.cancel();
                    }
                    gn5Var.E0 = 0;
                    gn5Var.a();
                    break;
                }
                break;
            case 1:
                zs9 zs9Var = (zs9) this.b;
                if (zs9Var.a.a(th)) {
                    if (zs9Var.c != 3) {
                        zs9Var.X.f();
                    }
                    zs9Var.A0 = 0;
                    zs9Var.a();
                    break;
                }
                break;
            case 2:
                gv9 gv9Var = (gv9) this.b;
                bj4.a(gv9Var.Y);
                ey eyVar = gv9Var.c;
                if (eyVar.a(th) && gv9Var.getAndIncrement() == 0) {
                    eyVar.d(gv9Var.a);
                    break;
                }
                break;
            default:
                ((zhd) this.b).onError(th);
                break;
        }
    }

    public fn5(gv9 gv9Var) {
        this.a = 2;
        this.b = gv9Var;
    }
}
