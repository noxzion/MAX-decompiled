package defpackage;

import android.view.View;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.ui.incoming.CallIncomingScreen;

/* loaded from: classes.dex */
public final class k71 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallIncomingScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k71(CallIncomingScreen callIncomingScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = callIncomingScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        k71 k71Var = (k71) n((n71) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        k71Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        k71 k71Var = new k71(this.Y, continuation);
        k71Var.X = obj;
        return k71Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String str;
        wx3.H(obj);
        n71 n71Var = (n71) this.X;
        boolean z = n71Var instanceof l71;
        CallIncomingScreen callIncomingScreen = this.Y;
        if (z) {
            mk9 mk9Var = CallIncomingScreen.Z;
            callIncomingScreen.getClass();
            gm1 gm1Var = (gm1) callIncomingScreen.c.T0(callIncomingScreen, CallIncomingScreen.w0[0]);
            l71 l71Var = (l71) n71Var;
            mc0 mc0Var = l71Var.a.c;
            if (mc0Var != null) {
                k77[] k77VarArr = gm1.w1;
                gm1Var.getClass();
                str = mc0Var.b;
            } else {
                str = null;
            }
            mz9 mz9Var = gm1Var.K0;
            mz9Var.setAvatarUrl(str);
            mz9Var.setCustomOverlay(null);
            mz9Var.g(mc0Var != null ? mc0Var.a : null, true);
            gm1Var.setName(l71Var.a.b);
            gm1Var.setStatus(l71Var.c);
            gm1Var.Q(cnb.ic_cancel_call_25, ftb.call_incoming_decline_accessibility, new vz0(0, callIncomingScreen.l0(), p71.class, "declineCall", "declineCall()V", 0, 1));
            gm1Var.R(true, cnb.ic_call_22, ftb.call_incoming_accept_accessibility, new vz0(0, callIncomingScreen, CallIncomingScreen.class, "acceptCallIfPossible", "acceptCallIfPossible()V", 0, 2));
        } else {
            if (!(n71Var instanceof m71)) {
                throw new NoWhenBranchMatchedException();
            }
            mk9 mk9Var2 = CallIncomingScreen.Z;
            kjd.B(callIncomingScreen.requireActivity(), ((m71) n71Var).a);
            p71 p71VarL0 = callIncomingScreen.l0();
            p71VarL0.Y.c(p71VarL0);
            View viewRequireView = callIncomingScreen.requireView();
            if (viewRequireView.getMeasuredWidth() == 0 || viewRequireView.getMeasuredHeight() == 0) {
                callIncomingScreen.requireView().post(new b(20, callIncomingScreen));
            } else {
                callIncomingScreen.getRouter().B(callIncomingScreen);
            }
        }
        return jue.a;
    }
}
