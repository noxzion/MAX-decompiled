package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class mqa {
    public final hcd a = icd.b(0, 0, 0, 7);
    public final ContextScope b;

    public mqa(tt0 tt0Var, pae paeVar) {
        this.b = n1g.a(((n3a) paeVar).a());
        tt0Var.d(this);
    }

    @a1e
    public final void onEvent(vh2 vh2Var) {
        xs7.E(this.b, null, null, new kqa(this, vh2Var, null), 3);
    }

    @a1e
    public final void onEvent(jh0 jh0Var) {
        xs7.E(this.b, null, null, new lqa(this, jh0Var, null), 3);
    }
}
