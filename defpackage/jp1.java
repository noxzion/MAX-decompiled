package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class jp1 {
    public final hcd a = icd.b(0, 0, 0, 7);
    public final ContextScope b;

    public jp1(t97 t97Var, t97 t97Var2) {
        this.b = n1g.a(((n3a) ((pae) t97Var2.getValue())).c());
        ((tt0) t97Var.getValue()).d(this);
    }

    @a1e
    public final void onEvent(mp7 mp7Var) {
        xs7.E(this.b, null, null, new fp1(this, null), 3);
    }

    @a1e
    public final void onEvent(lp3 lp3Var) {
        xs7.E(this.b, null, null, new gp1(this, lp3Var, null), 3);
    }

    @a1e
    public final void onEvent(qd7 qd7Var) {
        xs7.E(this.b, null, null, new hp1(this, qd7Var, null), 3);
    }

    @a1e
    public final void onEvent(jh0 jh0Var) {
        xs7.E(this.b, null, null, new ip1(this, jh0Var, null), 3);
    }
}
