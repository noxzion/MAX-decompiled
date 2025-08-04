package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class ckf {
    public final t97 a;
    public final hcd b = icd.b(0, 0, 0, 7);
    public final ContextScope c;

    public ckf(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.c = n1g.a(((n3a) ((pae) t97Var2.getValue())).a());
        ((tt0) t97Var.getValue()).d(this);
    }

    public final void a(akf akfVar) {
        xs7.E(this.c, null, null, new bkf(this, akfVar, null), 3);
    }

    @a1e
    public final void onEvent(sd5 sd5Var) {
        throw null;
    }

    @a1e
    public final void onEvent(jh0 jh0Var) {
        a(new zjf(jh0Var.a));
    }

    @a1e
    public final void onEvent(qd5 qd5Var) {
        a(new zjf(qd5Var.b));
    }

    @a1e
    public final void onEvent(od5 od5Var) {
        a(new xjf(od5Var.b));
    }

    @a1e
    public final void onEvent(rd5 rd5Var) {
        a(new yjf(rd5Var.a));
    }
}
