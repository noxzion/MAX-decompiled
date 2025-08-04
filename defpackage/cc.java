package defpackage;

/* loaded from: classes2.dex */
public final class cc extends taf {
    public static final /* synthetic */ k77[] x0;
    public final e3 X = hwf.t();
    public final hcd Y;
    public final grd Z;
    public final long b;
    public final qb c;
    public final t97 o;
    public final bc w0;

    static {
        hc9 hc9Var = new hc9(cc.class, "searchJob", "getSearchJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        x0 = new k77[]{hc9Var};
    }

    public cc(long j, qb qbVar, t97 t97Var, t97 t97Var2) {
        this.b = j;
        this.c = qbVar;
        this.o = t97Var;
        hcd hcdVarB = icd.b(0, 0, 0, 7);
        this.Y = hcdVarB;
        grd grdVarA = hrd.a(null);
        this.Z = grdVarA;
        this.w0 = new bc(new v11(qbVar.j, hcdVarB, new c3(this, null, 1), 4), 0, this);
        if (qbVar.g.compareAndSet(false, true)) {
            xs7.E(qbVar.f, null, null, new pb(qbVar, null), 3);
        }
        ez3.N(new ck5(qbVar.l, new wb(this, null), 5), this.a);
        ez3.N(new ck5(ez3.z(ez3.x(grdVarA, 200L)), new yb(this, t97Var2, null), 5), this.a);
    }

    public final boolean q() {
        CharSequence charSequence = (CharSequence) this.Z.getValue();
        return !(charSequence == null || charSequence.length() == 0);
    }
}
