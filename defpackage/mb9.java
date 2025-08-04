package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class mb9 extends l5e implements i26 {
    public final /* synthetic */ nb9 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb9(nb9 nb9Var, Continuation continuation) {
        super(2, continuation);
        this.X = nb9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        mb9 mb9Var = (mb9) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        mb9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new mb9(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wxa wxaVarD;
        wx3.H(obj);
        nb9 nb9Var = this.X;
        grd grdVar = nb9Var.s;
        r38 r38Var = nb9Var.m;
        grdVar.m(null, new Long(r38Var != null ? r38Var.k() : -1L));
        r38 r38Var2 = nb9Var.m;
        nb9Var.u.m(null, new Long(r38Var2 != null ? r38Var2.e0() : -1L));
        r38 r38Var3 = nb9Var.m;
        int playbackState = r38Var3 != null ? r38Var3.getPlaybackState() : 1;
        nb9Var.v = playbackState;
        nb9Var.y = playbackState == 2;
        nb9Var.A = playbackState == 4;
        r38 r38Var4 = nb9Var.m;
        boolean z = r38Var4 != null && r38Var4.a();
        nb9Var.x = z;
        nb9Var.w = !z && nb9Var.v == 3;
        r38 r38Var5 = nb9Var.m;
        if (r38Var5 != null) {
            r38Var5.n();
        }
        r38 r38Var6 = nb9Var.m;
        nb9Var.B = r38Var6 != null ? r38Var6.R0() : null;
        r38 r38Var7 = nb9Var.m;
        nb9Var.C = nb9.d(nb9Var, r38Var7 != null ? r38Var7.h() : -1);
        r38 r38Var8 = nb9Var.m;
        nb9.d(nb9Var, r38Var8 != null ? r38Var8.i() : -1);
        r38 r38Var9 = nb9Var.m;
        if (r38Var9 != null) {
            r38Var9.E0();
        }
        r38 r38Var10 = nb9Var.m;
        if (r38Var10 != null) {
            r38Var10.getRepeatMode();
        }
        r38 r38Var11 = nb9Var.m;
        nb9Var.D = r38Var11 != null ? r38Var11.N0() : null;
        r38 r38Var12 = nb9Var.m;
        nb9Var.E = r38Var12 != null ? r38Var12.c() : -1L;
        r38 r38Var13 = nb9Var.m;
        nb9Var.F = (r38Var13 == null || (wxaVarD = r38Var13.d()) == null) ? 1.0f : wxaVarD.a;
        r38 r38Var14 = nb9Var.m;
        if (r38Var14 != null) {
            r38Var14.n1();
        }
        nb9Var.G.m(null, new Float(gwf.i((float) (((Number) nb9Var.s.getValue()).doubleValue() / nb9Var.E), 0.0f, 1.0f)));
        return jue.a;
    }
}
