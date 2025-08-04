package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class yi8 {
    public final hcd a;
    public final ContextScope b;
    public final ck5 c;

    public yi8(tt0 tt0Var, pae paeVar) {
        hcd hcdVarB = icd.b(0, 0, 0, 7);
        this.a = hcdVarB;
        this.b = n1g.a(((n3a) paeVar).c());
        int i = zp4.o;
        this.c = vx3.h(hcdVarB, mt0.P(1000, eq4.MILLISECONDS), new vg0(16));
        tt0Var.d(this);
    }

    public final void a() {
        xs7.E(this.b, null, null, new ti8(this, null), 3);
    }

    @a1e
    public final void onEvent(to7 to7Var) {
        a();
    }

    @a1e
    public final void onEvent(epa epaVar) {
        a();
    }

    @a1e
    public final void onEvent(lp3 lp3Var) {
        a();
    }

    @a1e
    public final void onEvent(fve fveVar) {
        a();
    }

    @a1e
    public final void onEvent(mw2 mw2Var) {
        a();
    }
}
