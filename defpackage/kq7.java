package defpackage;

import java.util.concurrent.LinkedBlockingQueue;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class kq7 extends taf {
    public static final /* synthetic */ k77[] z0;
    public final grd Y;
    public final LinkedBlockingQueue Z;
    public final i6a b;
    public final pae c;
    public final grd w0;
    public final e3 x0;
    public i47 y0;
    public final r7e o = new r7e(new up7(this, 0));
    public final LinkedBlockingQueue X = new LinkedBlockingQueue(1);

    static {
        hc9 hc9Var = new hc9(kq7.class, "searchJob", "getSearchJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        z0 = new k77[]{hc9Var};
    }

    public kq7(i6a i6aVar, pae paeVar) {
        this.b = i6aVar;
        this.c = paeVar;
        hw4 hw4Var = hw4.a;
        this.Y = hrd.a(hw4Var);
        this.Z = new LinkedBlockingQueue(1);
        this.w0 = hrd.a(hw4Var);
        this.x0 = hwf.t();
        h37 h37VarA = lp.a();
        h37VarA.H();
        this.y0 = h37VarA;
        taf.n(this, ((n3a) paeVar).b(), null, new zp7(this, null), 2);
        q();
    }

    public final void q() {
        if (this.y0.isCompleted()) {
            g37 g37Var = (g37) this.x0.T0(this, z0[0]);
            pae paeVar = this.c;
            ContextScope contextScope = this.a;
            this.y0 = (g37Var == null || !g37Var.isActive()) ? xs7.E(contextScope, ((n3a) paeVar).b(), null, new eq7(this, null), 2) : xs7.E(contextScope, ((n3a) paeVar).b(), null, new dq7(this, null), 2);
        }
    }
}
