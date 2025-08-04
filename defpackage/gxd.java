package defpackage;

import android.content.Context;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gxd extends taf {
    public static final /* synthetic */ k77[] F0 = {new hc9(gxd.class, "moveFinishJob", "getMoveFinishJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, gxd.class, "menuItemJob", "getMenuItemJob()Lkotlinx/coroutines/Job;"), new hc9(gxd.class, "deleteSetJob", "getDeleteSetJob()Lkotlinx/coroutines/Job;")};
    public final e3 A0;
    public Long B0;
    public Long C0;
    public final e3 D0;
    public final e3 E0;
    public final grd X;
    public final t0c Y;
    public final l05 Z;
    public final Context b;
    public final pae c;
    public final t97 o;
    public final l05 w0;
    public volatile Long x0;
    public volatile int y0;
    public volatile Long z0;

    public gxd(Context context, pae paeVar, t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.b = context;
        this.c = paeVar;
        this.o = t97Var3;
        grd grdVarA = hrd.a(hw4.a);
        this.X = grdVarA;
        this.Y = new t0c(grdVarA);
        this.Z = new l05(0);
        this.w0 = new l05(0);
        this.y0 = -1;
        this.A0 = hwf.t();
        this.D0 = hwf.t();
        this.E0 = hwf.t();
        udd.q(gxd.class.getName(), "loadSections");
        rn1 rn1VarC = am7.c(((zsd) t97Var.getValue()).a());
        rn1 rn1VarC2 = am7.c(((fa5) t97Var2.getValue()).a());
        jk0 jk0Var = ((l95) t97Var3.getValue()).w0;
        jk0Var.getClass();
        ez3.N(ez3.J(new ck5(ez3.s(rn1VarC, rn1VarC2, am7.c(new au9(new it9(jk0Var, 0), new g95(24), 3)), new vm3(4, (Continuation) null)), new kbb(2, this, gxd.class, "processResult", "processResult(Lone/me/stickerssettings/StickersSettingsViewModel$CombinedResult;)V", 4, 14), 5), ((n3a) paeVar).b()), this.a);
    }

    public final String q(List list) {
        int size = list != null ? list.size() : 0;
        return this.b.getResources().getQuantityString(haa.a, size, Integer.valueOf(size));
    }
}
