package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class yv3 {
    public final hcd a = icd.b(0, 0, 0, 7);
    public final ContextScope b;

    public yv3(tt0 tt0Var, pae paeVar) {
        this.b = n1g.a(((n3a) paeVar).a());
        tt0Var.d(this);
    }

    @a1e
    public final void onEvent(l02 l02Var) {
        xs7.E(this.b, null, null, new wv3(this, l02Var, null), 3);
    }

    @a1e
    public final void onEvent(jh0 jh0Var) {
        xs7.E(this.b, null, null, new xv3(this, jh0Var, null), 3);
    }
}
