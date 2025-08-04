package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class ebe implements v29 {
    public final g15 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final ContextScope h;
    public final String i;
    public final r7e j;

    public ebe(g15 g15Var, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, pae paeVar, t97 t97Var7) {
        this.a = g15Var;
        this.b = t97Var;
        this.c = t97Var2;
        this.d = t97Var4;
        this.e = t97Var5;
        this.f = t97Var6;
        new r7e(new qo1(t97Var3, t97Var4, 5));
        this.g = t97Var7;
        this.h = n1g.a(((n3a) paeVar).b().limitedParallelism(2, "cloud-pushes").plus(new qj(g15Var)));
        this.i = ebe.class.getName();
        this.j = new r7e(new opd(18));
    }

    public final fbe a() {
        return (fbe) this.b.getValue();
    }
}
