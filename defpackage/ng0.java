package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class ng0 {
    public final hcd a;
    public final s0c b;
    public final ContextScope c;

    public ng0(tt0 tt0Var, pae paeVar) {
        hcd hcdVarB = icd.b(0, 0, 0, 7);
        this.a = hcdVarB;
        this.b = new s0c(hcdVarB);
        this.c = n1g.a(((n3a) paeVar).c());
        tt0Var.d(this);
    }

    @a1e
    public final void onBaseError(jh0 jh0Var) {
        xs7.E(this.c, null, null, new mg0(this, jh0Var, null), 3);
    }
}
