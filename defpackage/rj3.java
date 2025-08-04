package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class rj3 {
    public final hcd a = icd.b(0, 0, 0, 7);
    public final ContextScope b;

    public rj3(tt0 tt0Var, pae paeVar) {
        this.b = n1g.a(((n3a) paeVar).a());
        tt0Var.d(this);
    }

    public final pj5 a() {
        return new s0c(this.a);
    }

    @a1e
    public final void onEvent(to7 to7Var) {
        xs7.E(this.b, null, null, new nj3(this, null), 3);
    }

    @a1e
    public final void onEvent(epa epaVar) {
        xs7.E(this.b, null, null, new oj3(this, null), 3);
    }

    @a1e
    public final void onEvent(lp3 lp3Var) {
        xs7.E(this.b, null, null, new pj3(this, lp3Var, null), 3);
    }

    @a1e
    public final void onEvent(fve fveVar) {
        xs7.E(this.b, null, null, new qj3(this, null), 3);
    }
}
