package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class e40 implements bh7 {
    public static final /* synthetic */ k77[] h;
    public final t97 a;
    public final ContextScope b;
    public final e3 c = hwf.t();
    public final wwc d = new wwc(2, this);
    public volatile Long e;
    public final grd f;
    public final ck5 g;

    static {
        hc9 hc9Var = new hc9(e40.class, "updatePlayer", "getUpdatePlayer()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        h = new k77[]{hc9Var};
    }

    public e40(t97 t97Var, t97 t97Var2) {
        this.a = t97Var2;
        this.b = n1g.a(((n3a) ((pae) t97Var.getValue())).c().getImmediate().plus(lp.a()));
        grd grdVarA = hrd.a(new ah7(null, false));
        this.f = grdVarA;
        this.g = new ck5(grdVarA, new c40(t97Var2, this, null));
    }

    public static final void a(e40 e40Var) {
        qod qodVarE = xs7.E(e40Var.b, null, ru3.b, new d40(e40Var, null), 1);
        e40Var.c.o1(e40Var, h[0], qodVarE);
    }

    public final va9 b() {
        return (va9) this.a.getValue();
    }
}
