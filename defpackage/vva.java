package defpackage;

import java.util.Iterator;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class vva {
    public final hcd a = icd.b(0, 0, 0, 7);
    public final ContextScope b;

    public vva(tt0 tt0Var, pae paeVar) {
        this.b = n1g.a(((n3a) paeVar).c());
        tt0Var.d(this);
    }

    @a1e
    public final void onEvent(mw2 mw2Var) {
        zb9 zb9Var = new zb9((Object) null);
        Iterator it = mw2Var.b.iterator();
        while (it.hasNext()) {
            zb9Var.a(((Number) it.next()).longValue());
        }
        xs7.E(this.b, null, null, new uva(this, new bqc(), null), 3);
    }
}
