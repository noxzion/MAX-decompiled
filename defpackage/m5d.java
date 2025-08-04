package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class m5d {
    public final t97 a;
    public final hcd b = icd.b(0, 0, 0, 7);
    public final ContextScope c;

    public m5d(t97 t97Var, pae paeVar) {
        this.a = t97Var;
        this.c = n1g.a(((n3a) paeVar).a());
        ((tt0) t97Var.getValue()).d(this);
    }

    @a1e
    public final void onEvent(fd3 fd3Var) {
        throw null;
    }

    @a1e
    public final void onEvent(t3d t3dVar) {
        xs7.E(this.c, null, null, new j5d(this, t3dVar, null), 3);
    }

    @a1e
    public final void onEvent(r3d r3dVar) {
        xs7.E(this.c, null, null, new k5d(this, r3dVar, null), 3);
    }

    @a1e
    public final void onEvent(jh0 jh0Var) {
        xs7.E(this.c, null, null, new l5d(this, jh0Var, null), 3);
    }
}
