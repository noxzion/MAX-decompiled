package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class jrc {
    public final hcd a;
    public final ContextScope b;

    public jrc() {
        t97 t97Var = mqc.o;
        t97 t97Var2 = mqc.l;
        this.a = icd.b(0, 0, 0, 7);
        this.b = n1g.a(((n3a) ((pae) t97Var2.getValue())).c());
        ((tt0) t97Var.getValue()).d(this);
    }

    @a1e
    public final void onEvent(li2 li2Var) {
        xs7.E(this.b, null, null, new hrc(this, li2Var, null), 3);
    }

    @a1e
    public final void onEvent(jh0 jh0Var) {
        xs7.E(this.b, null, null, new irc(this, jh0Var, null), 3);
    }
}
