package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public final class rb3 extends taf implements bd3 {
    public static final /* synthetic */ k77[] J0;
    public static final String K0;
    public final q02 A0;
    public final l05 B0;
    public final grd C0;
    public final t0c D0;
    public final dcd E0;
    public final grd F0;
    public volatile String G0;
    public qod H0;
    public final e3 I0;
    public final String X;
    public final t97 Y;
    public final t97 Z;
    public final /* synthetic */ waf b;
    public final int c;
    public String o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final hcd z0;

    static {
        hc9 hc9Var = new hc9(rb3.class, "loginJob", "getLoginJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        J0 = new k77[]{hc9Var};
        K0 = rb3.class.getName();
    }

    public rb3(int i, String str, String str2, r7e r7eVar, r7e r7eVar2, r7e r7eVar3, t97 t97Var, t97 t97Var2) {
        ko7 ko7Var = ko7.a;
        r7e r7eVarD = ko7Var.getAccessor().d(pv3.class);
        r7e r7eVarD2 = ko7Var.getAccessor().d(wkd.class);
        waf wafVar = new waf(t97Var2, new t13(3));
        this.b = wafVar;
        this.c = i;
        this.o = str;
        this.X = str2;
        this.Y = r7eVar;
        this.Z = r7eVar2;
        this.w0 = r7eVar3;
        this.x0 = t97Var;
        this.y0 = r7eVarD2;
        hcd hcdVarB = icd.b(0, 1, 2, 1);
        this.z0 = hcdVarB;
        q02 q02VarQ = ez3.Q(hcdVarB, new zi1(new ik5(wafVar.o, 2), 23));
        this.A0 = q02VarQ;
        this.B0 = new l05(0);
        grd grdVarA = hrd.a(60L);
        this.C0 = grdVarA;
        this.D0 = ez3.d0(new zi1(grdVarA, 24), this.a, ucd.a, null);
        this.E0 = ((eb6) ((wkd) r7eVarD2.getValue())).c;
        this.F0 = hrd.a(Boolean.FALSE);
        this.I0 = hwf.t();
        ez3.N(ez3.J(new ck5(q02VarQ, new kb3(this, r7eVarD, null), 5), ((n3a) ((pae) t97Var.getValue())).a()), this.a);
    }

    @Override // defpackage.bd3
    public final s0c f() {
        return this.b.o;
    }

    @Override // defpackage.taf
    public final void p() {
        qod qodVar = this.H0;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        this.H0 = null;
        k77[] k77VarArr = J0;
        k77 k77Var = k77VarArr[0];
        e3 e3Var = this.I0;
        g37 g37Var = (g37) e3Var.T0(this, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(this, k77VarArr[0], null);
    }
}
