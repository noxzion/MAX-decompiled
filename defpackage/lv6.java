package defpackage;

/* loaded from: classes.dex */
public final class lv6 implements zz3 {
    public final int a;
    public final /* synthetic */ mv6 b;

    public lv6(mv6 mv6Var, int i) {
        this.b = mv6Var;
        this.a = i;
    }

    @Override // defpackage.zz3
    public final void a(g0 g0Var) {
        Throwable th;
        int i;
        if (!g0Var.f()) {
            if (g0Var.h()) {
                mv6.o(this.b, this.a, g0Var);
                return;
            }
            return;
        }
        mv6 mv6Var = this.b;
        int i2 = this.a;
        mv6Var.getClass();
        boolean zH = g0Var.h();
        synchronized (mv6Var) {
            try {
                int i3 = mv6Var.i;
                if (g0Var == mv6Var.r(i2) && i2 != mv6Var.i) {
                    if (mv6Var.s() == null || (zH && i2 < mv6Var.i)) {
                        mv6Var.i = i2;
                        i = i2;
                    } else {
                        i = i3;
                    }
                    while (i3 > i) {
                        g0 g0VarQ = mv6Var.q(i3);
                        if (g0VarQ != null) {
                            g0VarQ.a();
                        }
                        i3--;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (g0Var == mv6Var.s()) {
            mv6Var.l(null, i2 == 0 && g0Var.h(), g0Var.a);
        }
        if (mv6Var.k.incrementAndGet() != mv6Var.j || (th = mv6Var.l) == null) {
            return;
        }
        mv6Var.j(th, mv6Var.m);
    }

    @Override // defpackage.zz3
    public final void b(g0 g0Var) {
        if (this.a == 0) {
            this.b.k(g0Var.d());
        }
    }

    @Override // defpackage.zz3
    public final void c(g0 g0Var) {
        mv6.o(this.b, this.a, g0Var);
    }

    @Override // defpackage.zz3
    public final void d() {
    }
}
