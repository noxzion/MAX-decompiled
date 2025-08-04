package defpackage;

import java.io.File;

/* loaded from: classes2.dex */
public final class uq6 extends gh0 {
    public final /* synthetic */ wq6 a;
    public final /* synthetic */ tr6 b;
    public final /* synthetic */ xq6 c;

    public uq6(xq6 xq6Var, wq6 wq6Var, tr6 tr6Var) {
        this.c = xq6Var;
        this.a = wq6Var;
        this.b = tr6Var;
    }

    @Override // defpackage.gh0
    public final void e(g0 g0Var) {
        this.c.b(this.a);
    }

    @Override // defpackage.gh0
    public final void f(g0 g0Var) {
        if (g0Var.h()) {
            e13 e13Var = (e13) g0Var.e();
            wq6 wq6Var = this.a;
            xq6 xq6Var = this.c;
            if (e13Var == null) {
                xq6Var.b(wq6Var);
                return;
            }
            k0b k0bVar = new k0b((jl8) e13Var.e0());
            try {
                try {
                    t97 t97Var = mq6.d;
                    String str = xy6.r(k0bVar).b;
                    if ("webp".equalsIgnoreCase(str)) {
                        bf5 bf5Var = (bf5) xq6Var.a.getValue();
                        a06.u().a(this.b, null).m(new vq6(xq6Var, wq6Var, bf5Var), xn1.a);
                    } else {
                        File fileA = ((bf5) xq6Var.a.getValue()).a(str);
                        ete.E(k0bVar, fileA);
                        String absolutePath = fileA.getAbsolutePath();
                        if (wq6Var != null) {
                            xq6Var.c(new zo5(wq6Var, 6, absolutePath));
                        }
                    }
                } catch (Exception e) {
                    udd.s("xq6", "onNewResultImpl: failed to save image", e);
                    xq6Var.b(wq6Var);
                }
                g13.b(k0bVar);
                e13.S(e13Var);
            } catch (Throwable th) {
                g13.b(k0bVar);
                e13.S(e13Var);
                throw th;
            }
        }
    }
}
