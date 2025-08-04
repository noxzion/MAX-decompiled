package defpackage;

import one.me.login.neuroavatars.NeuroAvatarsScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class vi9 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ NeuroAvatarsScreen b;

    public /* synthetic */ vi9(NeuroAvatarsScreen neuroAvatarsScreen, int i) {
        this.a = i;
        this.b = neuroAvatarsScreen;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        jue jueVar = jue.a;
        NeuroAvatarsScreen neuroAvatarsScreen = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = NeuroAvatarsScreen.Q0;
                rj9 rj9VarQ0 = neuroAvatarsScreen.q0();
                rj9VarQ0.c.a(null);
                rj9VarQ0.b.i.setValue(null);
                return jueVar;
            case 1:
                k77[] k77VarArr2 = NeuroAvatarsScreen.Q0;
                mz9 mz9VarO0 = neuroAvatarsScreen.o0();
                t0c t0cVar = neuroAvatarsScreen.q0().y0;
                jwc jwcVar = ((kwc) t0cVar.a.getValue()).a;
                fxa fxaVar = ((kwc) t0cVar.a.getValue()).b;
                hwc hwcVar = jwcVar instanceof hwc ? (hwc) jwcVar : null;
                Long lValueOf = hwcVar != null ? Long.valueOf(hwcVar.c) : null;
                dxa dxaVar = fxaVar instanceof dxa ? (dxa) fxaVar : null;
                boolean zF = hhd.f(lValueOf, dxaVar != null ? Long.valueOf(dxaVar.b) : null);
                boolean z = true;
                boolean z2 = !zF;
                iwc iwcVar = jwcVar instanceof iwc ? (iwc) jwcVar : null;
                String str = iwcVar != null ? iwcVar.a : null;
                exa exaVar = fxaVar instanceof exa ? (exa) fxaVar : null;
                boolean z3 = !hhd.f(str, exaVar != null ? exaVar.a : null);
                if (jwcVar == null || (!z3 && !z2)) {
                    z = false;
                }
                mz9VarO0.setCloseBadgeVisibility(z);
                return jueVar;
            case 2:
                k77[] k77VarArr3 = NeuroAvatarsScreen.Q0;
                return neuroAvatarsScreen.n0() != null ? mnc.AUTH_AVATARS : mnc.SETTINGS_PROFILE_AVATARS;
            case 3:
                k77 k77Var = NeuroAvatarsScreen.Q0[11];
                Long l = (Long) neuroAvatarsScreen.J0.a(neuroAvatarsScreen);
                z7c z7cVarN0 = neuroAvatarsScreen.n0();
                r7e r7eVar = new r7e(new vi9(neuroAvatarsScreen, 5));
                ko7 ko7Var = ko7.a;
                ko7Var.getClass();
                return new rj9(l, z7cVarN0, r7eVar, new r7e(new ib7(7)), new r7e(new ib7(4)), ko7Var.getAccessor().d(pae.class), ko7Var.getAccessor().d(ed3.class));
            case 4:
                k77[] k77VarArr4 = NeuroAvatarsScreen.Q0;
                return gq3.b(neuroAvatarsScreen.getContext(), phc.h0);
            default:
                k77 k77Var2 = NeuroAvatarsScreen.Q0[10];
                return new qi9((y2b) neuroAvatarsScreen.I0.a(neuroAvatarsScreen));
        }
    }
}
