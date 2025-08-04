package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class y63 extends v63 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ y63(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.v63
    public final void j(g73 g73Var) {
        switch (this.a) {
            case 0:
                x63 x63Var = new x63(0, g73Var);
                g73Var.d(x63Var);
                try {
                    ((h73) this.b).b(x63Var);
                    break;
                } catch (Throwable th) {
                    ek8.a0(th);
                    if (x63Var.a(th)) {
                        return;
                    }
                    xs7.F(th);
                    return;
                }
            case 1:
                xi4 a7Var = new a7(1, z3d.h);
                g73Var.d(a7Var);
                if (!a7Var.h()) {
                    try {
                        ((j6) this.b).run();
                        if (!a7Var.h()) {
                            g73Var.b();
                            break;
                        }
                    } catch (Throwable th2) {
                        ek8.a0(th2);
                        if (a7Var.h()) {
                            xs7.F(th2);
                            return;
                        } else {
                            g73Var.onError(th2);
                            return;
                        }
                    }
                }
                break;
            case 2:
                xi4 a7Var2 = new a7(1, z3d.h);
                g73Var.d(a7Var2);
                try {
                    ((Callable) this.b).call();
                    if (!a7Var2.h()) {
                        g73Var.b();
                        break;
                    }
                } catch (Throwable th3) {
                    ek8.a0(th3);
                    if (a7Var2.h()) {
                        xs7.F(th3);
                        return;
                    } else {
                        g73Var.onError(th3);
                        return;
                    }
                }
                break;
            default:
                ((dhd) this.b).k(new mb1(4, g73Var));
                break;
        }
    }
}
