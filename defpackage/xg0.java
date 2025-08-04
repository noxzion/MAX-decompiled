package defpackage;

import kotlinx.coroutines.internal.ContextScope;
import org.apache.http.HttpStatus;

/* loaded from: classes2.dex */
public abstract class xg0 {
    public final hcd a = icd.b(0, 0, 0, 7);
    public final ContextScope b;

    public xg0(pae paeVar) {
        this.b = n1g.a(((n3a) paeVar).a());
    }

    public final void a(dq2 dq2Var) {
        xs7.E(this.b, null, null, new wg0(this, dq2Var, null), 3);
    }

    public final ck5 b() {
        hcd hcdVar = this.a;
        int i = zp4.o;
        return vx3.h(hcdVar, mt0.P(HttpStatus.SC_MULTIPLE_CHOICES, eq4.MILLISECONDS), new vg0(0));
    }
}
