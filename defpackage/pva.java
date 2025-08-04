package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class pva {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public volatile xi4 f;

    public pva(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, r7e r7eVar) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = r7eVar;
    }

    public final void a() {
        xi4 xi4Var;
        udd.q("pva", "schedulePing");
        xi4 xi4Var2 = this.f;
        if (xi4Var2 != null && !xi4Var2.h() && (xi4Var = this.f) != null) {
            xi4Var.f();
        }
        this.f = ((qmc) this.e.getValue()).a().c(new eq6(24, this), 29000L, TimeUnit.MILLISECONDS);
    }

    public final void b() {
        udd.q("pva", "startInteractivePings");
        if (((zy9) this.c.getValue()).d()) {
            ((gy9) ((pk) this.a.getValue())).H(true);
        }
        a();
    }
}
