package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class sab {
    public final hcd a = icd.b(0, 0, 0, 7);
    public final ContextScope b;

    public sab(tt0 tt0Var, t97 t97Var) {
        this.b = n1g.a(((n3a) ((pae) t97Var.getValue())).c());
        tt0Var.d(this);
    }

    public static final mge a(sab sabVar, uae uaeVar) {
        sabVar.getClass();
        String str = uaeVar.o;
        if (str != null && str.length() != 0) {
            return new lge(str);
        }
        String str2 = uaeVar.b;
        return (iu7.F(str2) && hhd.f(str2, "io.exception")) ? new hge(cic.F) : (!iu7.F(str2) || hhd.f(str2, "io.exception")) ? new hge(cic.E) : new hge(cic.H);
    }

    @a1e
    public final void onEvent(jh0 jh0Var) {
        xs7.E(this.b, null, null, new qab(this, jh0Var, null), 3);
    }

    @a1e
    public final void onEvent(iab iabVar) {
        xs7.E(this.b, null, null, new rab(this, iabVar, null), 3);
    }
}
