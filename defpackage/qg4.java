package defpackage;

import java.util.Iterator;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class qg4 {
    public final long a;
    public final tt0 b;
    public final bv2 c;
    public final hcd d = icd.b(0, 0, 0, 7);
    public final ContextScope e;

    public qg4(long j, tt0 tt0Var, pae paeVar, bv2 bv2Var) {
        this.a = j;
        this.b = tt0Var;
        this.c = bv2Var;
        this.e = n1g.a(((n3a) paeVar).c().getImmediate());
        tt0Var.d(this);
    }

    @a1e
    public final void onEvent(mw2 mw2Var) {
        tf3 tf3VarK;
        Iterator it = mw2Var.b.iterator();
        while (it.hasNext()) {
            i22 i22Var = (i22) ((aw2) this.c).m(((Number) it.next()).longValue()).a.getValue();
            if (i22Var != null && (tf3VarK = i22Var.k()) != null) {
                if (tf3VarK.n() == this.a) {
                    xs7.E(this.e, null, null, new pg4(this, null), 3);
                    return;
                }
                return;
            }
        }
    }
}
