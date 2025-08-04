package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class h0a {
    public final ContextScope a;
    public final f03 b;
    public final xzc c;
    public final q0a d;
    public final so1 e;
    public final t97 f = ez3.O(3, yr3.y0);

    public h0a(w4 w4Var) {
        this.a = n1g.a(((n3a) ((pae) w4Var.c(pae.class))).c());
        this.b = (f03) w4Var.c(f03.class);
        this.c = (xzc) w4Var.c(xzc.class);
        this.d = (q0a) w4Var.c(q0a.class);
        this.e = (so1) w4Var.c(so1.class);
    }

    public final boolean a() {
        if (((int) ((vqc) this.c).o(uqc.b, 0)) != 1) {
            return false;
        }
        String string = ((i03) this.b).g.getString("version.force.update.received", "");
        this.d.getClass();
        return hhd.f(string, "25.7.2");
    }

    public final void b() {
        ((ep1) this.e).v();
        xs7.E(this.a, null, null, new g0a(this, null), 3);
    }
}
