package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class pab {
    public final tt0 a;
    public final hcd b = icd.b(0, 0, 0, 7);
    public final ContextScope c;

    public pab(tt0 tt0Var, pae paeVar) {
        this.a = tt0Var;
        this.c = n1g.a(((n3a) paeVar).c());
        tt0Var.d(this);
    }

    @a1e
    public final void onEvent(jh0 jh0Var) {
        mge hgeVar;
        Long lValueOf = Long.valueOf(jh0Var.a);
        uae uaeVar = jh0Var.b;
        String str = uaeVar.o;
        if (str == null || str.length() == 0) {
            String str2 = uaeVar.b;
            hgeVar = (iu7.F(str2) && hhd.f(str2, "io.exception")) ? new hge(cic.F) : (!iu7.F(str2) || hhd.f(str2, "io.exception")) ? new hge(cic.E) : new hge(cic.H);
        } else {
            hgeVar = new lge(str);
        }
        xs7.E(this.c, null, null, new oab(this, new kab(lValueOf, hgeVar), null), 3);
    }

    @a1e
    public final void onEvent(op2 op2Var) {
        xs7.E(this.c, null, null, new oab(this, new lab(Long.valueOf(op2Var.a)), null), 3);
    }
}
