package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class qwd {
    public static final /* synthetic */ k77[] j;
    public static final nwd k;
    public final t97 a;
    public final t97 b;
    public final ContextScope c;
    public final grd d;
    public final t0c e;
    public final grd f;
    public final AtomicReference g;
    public qod h;
    public final e3 i;

    static {
        hc9 hc9Var = new hc9(qwd.class, "searchJob", "getSearchJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        j = new k77[]{hc9Var};
        k = new nwd(3, false, null);
    }

    public qwd(t97 t97Var, t97 t97Var2, pae paeVar) {
        this.a = t97Var;
        this.b = t97Var2;
        ContextScope contextScopeA = n1g.a(((n3a) paeVar).b());
        this.c = contextScopeA;
        grd grdVarA = hrd.a(k);
        this.d = grdVarA;
        this.e = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(null);
        this.f = grdVarA2;
        this.g = new AtomicReference(new mwd((String) null, 3));
        this.i = hwf.t();
        ez3.N(new ck5(ez3.x(new nl5(grdVarA2, 0), 200L), new kbb(2, this, qwd.class, "searchSetsByQuery", "searchSetsByQuery(Ljava/lang/String;)V", 4, 13), 5), contextScopeA);
    }

    public final boolean a() {
        String str = ((mwd) this.g.get()).b;
        return !(str == null || str.length() == 0);
    }
}
