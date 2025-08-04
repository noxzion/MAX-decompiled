package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class td7 {
    public final hcd a = icd.b(0, 0, 0, 7);
    public final ContextScope b;

    public td7(tt0 tt0Var, pae paeVar) {
        this.b = n1g.a(((n3a) paeVar).c());
        tt0Var.d(this);
    }

    @a1e
    public final void onEvent(qd7 qd7Var) {
        xs7.E(this.b, null, null, new rd7(this, qd7Var, null), 3);
    }

    @a1e
    public final void onEvent(jh0 jh0Var) {
        xs7.E(this.b, null, null, new sd7(this, jh0Var, null), 3);
    }
}
