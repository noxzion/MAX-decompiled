package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class op1 {
    public final hcd a;
    public final ContextScope b;

    public op1(t97 t97Var) {
        t97 t97Var2 = mqc.o;
        this.a = icd.b(0, 0, 0, 7);
        this.b = n1g.a(((n3a) ((pae) t97Var.getValue())).c());
        ((tt0) t97Var2.getValue()).d(this);
    }

    @a1e
    public final void onEvent(m21 m21Var) {
        xs7.E(this.b, null, null, new mp1(this, m21Var, null), 3);
    }

    @a1e
    public final void onEvent(jh0 jh0Var) {
        xs7.E(this.b, null, null, new np1(this, jh0Var, null), 3);
    }
}
