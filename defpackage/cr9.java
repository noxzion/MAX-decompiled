package defpackage;

/* loaded from: classes2.dex */
public final class cr9 extends taf {
    public static final /* synthetic */ k77[] G0 = {new hc9(cr9.class, "resetDefaultsJob", "getResetDefaultsJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, cr9.class, "changeAllNotificationsEnabledJob", "getChangeAllNotificationsEnabledJob()Lkotlinx/coroutines/Job;"), new hc9(cr9.class, "changeShowContentJob", "getChangeShowContentJob()Lkotlinx/coroutines/Job;")};
    public final grd A0;
    public final grd B0;
    public final l05 C0;
    public final e3 D0;
    public final e3 E0;
    public final e3 F0;
    public final t97 X;
    public final t97 Y;
    public final grd Z;
    public final pbe b;
    public final t97 c;
    public final t97 o;
    public final t0c w0;
    public final grd x0;
    public final t0c y0;
    public final t0c z0;

    public cr9() {
        mq9 mq9Var = mq9.a;
        pbe pbeVar = (pbe) mq9Var.getAccessor().c(pbe.class);
        r7e r7eVarD = mq9Var.getAccessor().d(ip.class);
        r7e r7eVarD2 = mq9Var.getAccessor().d(pk.class);
        r7e r7eVarD3 = mq9Var.getAccessor().d(pae.class);
        r7e r7eVarD4 = mq9Var.getAccessor().d(p7a.class);
        this.b = pbeVar;
        this.c = r7eVarD;
        this.o = r7eVarD2;
        this.X = r7eVarD3;
        this.Y = r7eVarD4;
        grd grdVarA = hrd.a(hw4.a);
        this.Z = grdVarA;
        this.w0 = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(Boolean.valueOf(!pbeVar.b()));
        this.x0 = grdVarA2;
        this.y0 = new t0c(grdVarA2);
        this.z0 = new t0c(hrd.a(Boolean.valueOf(pbeVar.b())));
        grd grdVarA3 = hrd.a(Boolean.valueOf(pbeVar.b()));
        this.A0 = grdVarA3;
        grd grdVarA4 = hrd.a(0);
        this.B0 = grdVarA4;
        this.C0 = new l05(0);
        this.D0 = hwf.t();
        this.E0 = hwf.t();
        this.F0 = hwf.t();
        ez3.N(ez3.J(new ck5(ez3.r(am7.c(((qpc) q()).j), am7.c(((qpc) q()).k), new t0c(grdVarA3), new t0c(grdVarA4), new zq9(this, null)), new xq9(this, null), 5), ((n3a) ((pae) r7eVarD3.getValue())).b()), this.a);
    }

    public static hge r(int i) {
        return i != 0 ? i != 1 ? i != 2 ? new hge(r7a.t) : new hge(r7a.u) : new hge(r7a.s) : new hge(r7a.t);
    }

    public final ip q() {
        return (ip) this.c.getValue();
    }

    public final void s(long j) {
        long j2 = q7a.m;
        t97 t97Var = this.X;
        k77[] k77VarArr = G0;
        if (j == j2) {
            this.E0.o1(this, k77VarArr[1], xs7.D(this.a, ((n3a) ((pae) t97Var.getValue())).b(), ru3.b, new ar9(this, null)));
            return;
        }
        long j3 = q7a.k;
        l05 l05Var = this.C0;
        if (j == j3) {
            lp9.c.getClass();
            taf.o(l05Var, new a34(":settings/notifications/dialog"));
            return;
        }
        if (j == q7a.d) {
            lp9.c.getClass();
            taf.o(l05Var, new a34(":settings/notifications/chat"));
            return;
        }
        if (j == q7a.s) {
            lp9.c.getClass();
            taf.o(l05Var, new a34(":settings/notifications/other"));
        } else if (j == q7a.w) {
            this.F0.o1(this, k77VarArr[2], taf.n(this, ((n3a) ((pae) t97Var.getValue())).b(), null, new yq9(this, null), 2));
        } else if (j == q7a.o) {
            taf.o(l05Var, oq9.b);
        }
    }
}
