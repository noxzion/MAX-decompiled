package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xf0 extends taf {
    public static final /* synthetic */ k77[] y0;
    public static final long z0;
    public final t97 X;
    public final grd Y;
    public final grd Z;
    public final pae b;
    public final fg0 c;
    public final s16 o;
    public final t0c w0;
    public final e3 x0;

    static {
        hc9 hc9Var = new hc9(xf0.class, "bannerJob", "getBannerJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        y0 = new k77[]{hc9Var};
        z0 = new xhd().hashCode();
    }

    public xf0(t97 t97Var, boolean z, ll3 ll3Var, int i) {
        int i2 = 5;
        int i3 = 4;
        int i4 = 0;
        zf0 zf0Var = zf0.a;
        qf0 qf0Var = (qf0) zf0Var.getAccessor().c(qf0.class);
        pae paeVar = (pae) zf0Var.getAccessor().c(pae.class);
        fg0 fg0Var = (fg0) zf0Var.getAccessor().c(fg0.class);
        z = (i & 16) != 0 ? false : z;
        s16 mVar = (i & 32) != 0 ? new m(18) : ll3Var;
        this.b = paeVar;
        this.c = fg0Var;
        this.o = mVar;
        this.X = t97Var;
        grd grdVarA = hrd.a(Boolean.valueOf(z));
        this.Y = grdVarA;
        t0c t0cVar = new t0c(grdVarA);
        boolean z2 = (fg0Var.e || fg0Var.g || fg0Var.f) ? false : true;
        hw4 hw4Var = hw4.a;
        grd grdVarA2 = hrd.a(z2 ? hw4Var : q(z));
        this.Z = grdVarA2;
        this.w0 = ez3.d0(new uv(grdVarA2, 6), this.a, ucd.a, hw4Var);
        this.x0 = hwf.t();
        ez3.N(new ck5(new v11(new gl5(new ck5(ez3.I(new tj5(2, new pj5[]{new s0c(qf0Var.b), new uv(qf0Var.d, i3), new uv(qf0Var.e, i2)})), new of0(qf0Var, null)), new pf0(qf0Var, (Continuation) null, i4)), t0cVar, new tf0(3, null), 4), new vf0(this, t97Var, null), 5), this.a);
    }

    public final List q(boolean z) {
        lg7 lg7VarC = hwf.c();
        fg0 fg0Var = this.c;
        lg7VarC.add(fg0Var.e ? new un3(((Boolean) this.o.invoke()).booleanValue() ? 1 : z ? 2 : 3) : null);
        lg7VarC.add(fg0Var.g ? new un3(z ? 5 : 4) : null);
        lg7VarC.add(fg0Var.f ? new un3(z ? 7 : 6) : null);
        List listT = o23.T(hwf.a(lg7VarC));
        boolean z2 = !((ArrayList) listT).isEmpty();
        t97 t97Var = this.X;
        if (z2) {
            u16 u16VarB = ((sf0) t97Var.getValue()).b();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listT) {
                if (((Boolean) u16VarB.invoke(obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            listT = arrayList;
        }
        return listT.isEmpty() ^ true ? o23.m0(listT, ((sf0) t97Var.getValue()).a()) : listT;
    }
}
