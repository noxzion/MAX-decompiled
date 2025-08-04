package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class k19 {
    public final hcd a = icd.b(0, 0, 0, 7);
    public final ContextScope b;

    public k19(tt0 tt0Var, pae paeVar) {
        this.b = n1g.a(((n3a) paeVar).c());
        tt0Var.d(this);
    }

    @a1e
    public final void onEvent(bk4 bk4Var) {
        xs7.E(this.b, null, null, new j19(this, new g19(bk4Var.X, bk4Var.o), null), 3);
    }

    @a1e
    public final void onEvent(dk4 dk4Var) {
        xs7.E(this.b, null, null, new j19(this, new h19(dk4Var.o, dk4Var.c), null), 3);
    }
}
