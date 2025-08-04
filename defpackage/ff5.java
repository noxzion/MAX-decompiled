package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class ff5 {
    public final tt0 a;
    public final hcd b = icd.b(0, 0, 0, 7);
    public final ContextScope c;

    public ff5(tt0 tt0Var, pae paeVar) {
        this.a = tt0Var;
        this.c = n1g.a(((n3a) paeVar).c());
        tt0Var.d(this);
    }

    @a1e
    public final void onEvent(hg5 hg5Var) {
        if (pa2.i.equals(hg5Var.c)) {
            xs7.E(this.c, null, null, new df5(this, null), 3);
        }
    }

    @a1e
    public final void onEvent(oxc oxcVar) {
        if ("file.local.max.size.reached".equals(oxcVar.b)) {
            xs7.E(this.c, null, null, new ef5(this, null), 3);
        }
    }
}
