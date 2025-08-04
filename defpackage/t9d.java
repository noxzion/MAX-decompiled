package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class t9d extends taf {
    public static final /* synthetic */ k77[] Q0 = {new hc9(t9d.class, "updateHowSeeOnlineJob", "getUpdateHowSeeOnlineJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, t9d.class, "updateWhoCanCallJob", "getUpdateWhoCanCallJob()Lkotlinx/coroutines/Job;"), new hc9(t9d.class, "updateWhoCanAddToChatJob", "getUpdateWhoCanAddToChatJob()Lkotlinx/coroutines/Job;"), new hc9(t9d.class, "searchByPhoneJob", "getSearchByPhoneJob()Lkotlinx/coroutines/Job;")};
    public final t97 A0;
    public final t97 B0;
    public final grd C0;
    public final t0c D0;
    public final e3 E0;
    public final e3 F0;
    public final e3 G0;
    public final e3 H0;
    public Long I0;
    public Long J0;
    public t1d K0;
    public final ArrayList L0;
    public long M0;
    public final hcd N0;
    public final s0c O0;
    public final l05 P0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final m5d b;
    public final v2b c;
    public final pae o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    public t9d(m5d m5dVar, v2b v2bVar, pae paeVar, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, oa3 oa3Var) {
        y8d y8dVar = y8d.a;
        r7e r7eVarD = y8dVar.getAccessor().d(tve.class);
        r7e r7eVarD2 = y8dVar.getAccessor().d(lve.class);
        r7e r7eVarD3 = y8dVar.getAccessor().d(xff.class);
        this.b = m5dVar;
        this.c = v2bVar;
        this.o = paeVar;
        this.X = t97Var;
        this.Y = t97Var5;
        this.Z = t97Var6;
        this.w0 = t97Var2;
        this.x0 = t97Var3;
        this.y0 = t97Var4;
        this.z0 = r7eVarD;
        this.A0 = r7eVarD2;
        this.B0 = r7eVarD3;
        grd grdVarA = hrd.a(hw4.a);
        this.C0 = grdVarA;
        this.D0 = new t0c(grdVarA);
        this.E0 = hwf.t();
        this.F0 = hwf.t();
        this.G0 = hwf.t();
        this.H0 = hwf.t();
        this.L0 = new ArrayList();
        hcd hcdVarB = icd.b(1, Integer.MAX_VALUE, 0, 4);
        this.N0 = hcdVarB;
        this.O0 = new s0c(hcdVarB);
        this.P0 = new l05(0);
        if (this.I0 == null) {
            gy9 gy9Var = (gy9) r();
            this.I0 = Long.valueOf(gy9.v(gy9Var, new i2d(((j2b) gy9Var.z()).a.n(), 1)));
        }
        taf.n(this, null, null, new h9d(this, null), 3);
        ez3.N(new ck5(new s0c(m5dVar.b), new i9d(this, null), 5), this.a);
        ez3.N(ez3.J(new ck5(new s0c(oa3Var.a), new j9d(this, null), 5), ((n3a) paeVar).a()), this.a);
    }

    public static final Object q(t9d t9dVar, Continuation continuation) throws Throwable {
        Object objU = xs7.U(((n3a) t9dVar.o).a(), new p9d(t9dVar, null), continuation);
        return objU == pu3.a ? objU : jue.a;
    }

    public static hge u(String str) {
        int i = k9d.$EnumSwitchMapping$0[hr1.t(sxe.d(str))];
        return i != 1 ? i != 2 ? new hge(cic.b) : new hge(cic.E1) : new hge(cic.O);
    }

    @Override // defpackage.taf
    public final void p() {
        m5d m5dVar = this.b;
        ((tt0) m5dVar.a.getValue()).f(m5dVar);
    }

    public final pk r() {
        return (pk) this.Y.getValue();
    }

    public final qpc s() {
        return (qpc) this.X.getValue();
    }

    public final f03 t() {
        return (f03) this.x0.getValue();
    }

    public final xzc v() {
        return (xzc) this.w0.getValue();
    }

    public final void w(sg9 sg9Var) {
        this.N0.g(sg9Var);
    }
}
