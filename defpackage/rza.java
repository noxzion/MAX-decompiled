package defpackage;

import android.app.Application;

/* loaded from: classes2.dex */
public final class rza implements yya {
    public final Application a;
    public final g15 b;
    public final g35 c;
    public final t97 d;
    public final gza e;
    public final String f = rza.class.getName();
    public final bs g = new bs(0);

    public rza(Application application, g15 g15Var, g35 g35Var, t97 t97Var, gza gzaVar) {
        this.a = application;
        this.b = g15Var;
        this.c = g35Var;
        this.d = t97Var;
        this.e = gzaVar;
    }

    @Override // defpackage.yya
    public final void a(k7f k7fVar) {
        String str = this.f;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Players pool. Free player, " + k7fVar, null);
        }
        k7fVar.M0();
        k7fVar.L0(null);
        this.g.add(k7fVar);
    }

    @Override // defpackage.yya
    public final k7f get() {
        if (this.g.isEmpty()) {
            udd.q(this.f, "Players pool. Pool is empty create new player");
            return new k7f(this.a, this.b, this.c, this.d, this.e);
        }
        k7f k7fVar = (k7f) this.g.d(r0.c - 1);
        String str = this.f;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Players pool. Pool has player, " + k7fVar, null);
        }
        return k7fVar;
    }
}
