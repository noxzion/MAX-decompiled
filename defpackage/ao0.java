package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class ao0 {
    public final t97 a;
    public final hcd b = icd.b(0, 0, 0, 7);
    public final ContextScope c;

    public ao0(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.c = n1g.a(((n3a) ((pae) t97Var2.getValue())).a());
        ((tt0) t97Var.getValue()).d(this);
    }

    @a1e
    public final void onEvent(lp3 lp3Var) {
        xs7.E(this.c, null, null, new xn0(this, lp3Var, null), 3);
    }

    @a1e
    public final void onEvent(ik3 ik3Var) {
        xs7.E(this.c, null, null, new yn0(this, ik3Var, null), 3);
    }

    @a1e
    public final void onEvent(jh0 jh0Var) {
        xs7.E(this.c, null, null, new zn0(this, jh0Var, null), 3);
    }
}
