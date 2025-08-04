package defpackage;

/* loaded from: classes2.dex */
public final class ly6 extends taf implements bd3 {
    public static final /* synthetic */ k77[] F0 = {new hc9(ly6.class, "authJob", "getAuthJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, ly6.class, "jobPhoneValidation", "getJobPhoneValidation()Lkotlinx/coroutines/Job;")};
    public final grd A0;
    public final t0c B0;
    public final grd C0;
    public final pj5 D0;
    public final p7c E0;
    public final t97 X;
    public final l05 Y;
    public final hcd Z;
    public final /* synthetic */ waf b;
    public final t97 c;
    public final t97 o;
    public final l05 w0;
    public final q02 x0;
    public final e3 y0;
    public final e3 z0;

    public ly6(r7e r7eVar, t97 t97Var, t97 t97Var2) {
        ko7 ko7Var = ko7.a;
        r7e r7eVarD = ko7Var.getAccessor().d(pv3.class);
        r7e r7eVarD2 = ko7Var.getAccessor().d(loa.class);
        waf wafVar = new waf(t97Var2, new t13(29));
        this.b = wafVar;
        this.c = r7eVar;
        this.o = t97Var;
        this.X = r7eVarD2;
        this.Y = new l05(0);
        hcd hcdVarB = icd.b(0, 0, 0, 7);
        this.Z = hcdVarB;
        this.w0 = new l05(0);
        q02 q02VarQ = ez3.Q(hcdVarB, new ik5(wafVar.o, 2));
        this.x0 = q02VarQ;
        this.y0 = hwf.t();
        this.z0 = hwf.t();
        grd grdVarA = hrd.a(u3a.b);
        this.A0 = grdVarA;
        this.B0 = ez3.d0(new da1(grdVarA, this, t97Var, r7eVarD2, 2), this.a, ucd.a, new iv3((v3a) grdVarA.getValue(), Integer.MAX_VALUE, new hge(utb.oneme_login_input_default_phone_hint)));
        grd grdVarA2 = hrd.a("");
        this.C0 = grdVarA2;
        this.D0 = ez3.J(new v11(new bc(grdVarA2, 25, this), new s01(grdVarA, r7eVarD2, 2), new ey6(3, null, 0), 4), ((n3a) ((pae) t97Var.getValue())).a());
        this.E0 = new p7c("[^0-9+]");
        ez3.N(ez3.J(new ck5(q02VarQ, new cy6(this, r7eVarD, null), 5), ((n3a) ((pae) t97Var.getValue())).a()), this.a);
    }

    @Override // defpackage.bd3
    public final s0c f() {
        return this.b.o;
    }

    @Override // defpackage.taf
    public final void p() {
        k77[] k77VarArr = F0;
        k77 k77Var = k77VarArr[0];
        e3 e3Var = this.y0;
        g37 g37Var = (g37) e3Var.T0(this, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(this, k77VarArr[0], null);
        k77 k77Var2 = k77VarArr[1];
        e3 e3Var2 = this.z0;
        g37 g37Var2 = (g37) e3Var2.T0(this, k77Var2);
        if (g37Var2 != null) {
            g37Var2.cancel(null);
        }
        e3Var2.o1(this, k77VarArr[1], null);
    }
}
