package defpackage;

import android.graphics.drawable.Drawable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.login.neuroavatars.NeuroAvatarsScreen;

/* loaded from: classes2.dex */
public final class ej9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ NeuroAvatarsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej9(Continuation continuation, NeuroAvatarsScreen neuroAvatarsScreen) {
        super(2, continuation);
        this.Y = neuroAvatarsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ej9 ej9Var = (ej9) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ej9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ej9 ej9Var = new ej9(continuation, this.Y);
        ej9Var.X = obj;
        return ej9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        kwc kwcVar = (kwc) this.X;
        jwc jwcVar = kwcVar.a;
        NeuroAvatarsScreen neuroAvatarsScreen = this.Y;
        if (jwcVar != null) {
            k77[] k77VarArr = NeuroAvatarsScreen.Q0;
            neuroAvatarsScreen.o0().setAvatarUrl(kwcVar.a.a());
        } else {
            k77[] k77VarArr2 = NeuroAvatarsScreen.Q0;
            neuroAvatarsScreen.o0().setCloseBadgeVisibility(false);
            cxa cxaVar = cxa.a;
            fxa fxaVar = kwcVar.b;
            if (hhd.f(fxaVar, cxaVar)) {
                neuroAvatarsScreen.o0().setAvatarUrl(null);
                mz9.h(neuroAvatarsScreen.o0(), (Drawable) neuroAvatarsScreen.P0.getValue(), null, 30);
            } else if (fxaVar instanceof bxa) {
                neuroAvatarsScreen.o0().setAvatarUrl(null);
                bxa bxaVar = (bxa) fxaVar;
                neuroAvatarsScreen.o0().g(new ub0(bxaVar.a, bxaVar.b), true);
            } else if (fxaVar instanceof exa) {
                neuroAvatarsScreen.o0().setAvatarUrl(((exa) fxaVar).a);
            } else {
                if (!(fxaVar instanceof dxa)) {
                    throw new NoWhenBranchMatchedException();
                }
                neuroAvatarsScreen.o0().setAvatarUrl(((dxa) fxaVar).a);
            }
        }
        return jue.a;
    }
}
