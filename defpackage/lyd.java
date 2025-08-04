package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class lyd extends taf {
    public static final /* synthetic */ k77[] F0 = {new hc9(lyd.class, "selectedFindJob", "getSelectedFindJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, lyd.class, "addSetInFavoriteJob", "getAddSetInFavoriteJob()Lkotlinx/coroutines/Job;"), new hc9(lyd.class, "clearRecentJob", "getClearRecentJob()Lkotlinx/coroutines/Job;")};
    public final grd A0;
    public final t0c B0;
    public final e3 C0;
    public final e3 D0;
    public final e3 E0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final pae b;
    public final t97 c;
    public final t97 o;
    public final t97 w0;
    public final grd x0;
    public final t0c y0;
    public final AtomicLong z0;

    public lyd(pae paeVar, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, r7e r7eVar, t97 t97Var5) {
        this.b = paeVar;
        this.c = t97Var;
        this.o = t97Var2;
        this.X = t97Var3;
        this.Y = t97Var4;
        this.Z = r7eVar;
        this.w0 = t97Var5;
        hw4 hw4Var = hw4.a;
        grd grdVarA = hrd.a(new vxd(hw4Var, hw4Var));
        this.x0 = grdVarA;
        this.y0 = new t0c(grdVarA);
        this.z0 = new AtomicLong();
        grd grdVarA2 = hrd.a(new uxd(0L, 0, 0, 7));
        this.A0 = grdVarA2;
        this.B0 = new t0c(grdVarA2);
        this.C0 = hwf.t();
        this.D0 = hwf.t();
        this.E0 = hwf.t();
    }

    public static void q(lg7 lg7Var, hud hudVar, ArrayList arrayList) {
        ix1 ix1Var = new ix1(hudVar.a, hudVar);
        arrayList.add(ix1Var);
        lg7Var.add(ix1Var);
        lg7Var.addAll(hudVar.X);
    }

    public final hud r(xtd xtdVar, int i) {
        long j = xtdVar.a;
        String str = xtdVar.b;
        if (str == null) {
            str = "";
        }
        return new hud(j, new lge(str), xtdVar.c, null, s(j, xtdVar.h), i, false, false, 200);
    }

    public final List s(long j, List list) {
        return myc.U(new vqe(myc.L(new es(2, list), new u1c(11)), new jfb(j, this, j == -9223372036854775807L || j == -9223372036854775806L || j == -9223372036854775805L)));
    }

    public final void t(long j, u16 u16Var) {
        qod qodVarD = xs7.D(this.a, ((n3a) this.b).b(), ru3.b, new jyd(u16Var, j, this, null));
        this.C0.o1(this, F0[0], qodVarD);
    }
}
