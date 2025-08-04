package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class lwd {
    public final t97 a;
    public final t97 b;
    public final ContextScope c;
    public final grd d;
    public final t0c e;
    public final AtomicReference f;
    public qod g;

    public lwd(t97 t97Var, t97 t97Var2, zsd zsdVar, pae paeVar) {
        this.a = t97Var;
        this.b = t97Var2;
        ContextScope contextScopeA = n1g.a(((n3a) paeVar).b());
        this.c = contextScopeA;
        grd grdVarA = hrd.a(hw4.a);
        this.d = grdVarA;
        this.e = new t0c(grdVarA);
        this.f = new AtomicReference(0L);
        ez3.N(new ck5(new w09(am7.c(zsdVar.l), this, 10), new hwd(this, null), 5), contextScopeA);
    }
}
