package defpackage;

import android.app.Application;

/* loaded from: classes2.dex */
public final class eid implements yya {
    public final Application a;
    public final g15 b;
    public final g35 c;
    public final t97 d;
    public final gza e;
    public final String f = eid.class.getName();
    public final dbc g = new dbc(new u5b(22, this));

    public eid(Application application, g15 g15Var, g35 g35Var, t97 t97Var, gza gzaVar) {
        this.a = application;
        this.b = g15Var;
        this.c = g35Var;
        this.d = t97Var;
        this.e = gzaVar;
    }

    @Override // defpackage.yya
    public final void a(k7f k7fVar) {
        udd.q(this.f, "Single player handler. Free player");
        k7fVar.M0();
        k7fVar.L0(null);
    }

    @Override // defpackage.yya
    public final k7f get() {
        String str = this.f;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, us8.k("Single player handler. Player exist: ", this.g.a()), null);
        }
        return (k7f) this.g.getValue();
    }
}
