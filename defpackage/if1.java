package defpackage;

import android.transition.TransitionManager;
import android.view.ViewGroup;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.ratecall.CallRateBottomSheet;

/* loaded from: classes.dex */
public final class if1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallRateBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if1(Continuation continuation, CallRateBottomSheet callRateBottomSheet) {
        super(2, continuation);
        this.Y = callRateBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        if1 if1Var = (if1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        if1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        if1 if1Var = new if1(continuation, this.Y);
        if1Var.X = obj;
        return if1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        mf1 mf1Var = (mf1) this.X;
        boolean zF = hhd.f(mf1Var, lf1.a);
        CallRateBottomSheet callRateBottomSheet = this.Y;
        if (zF) {
            k77[] k77VarArr = CallRateBottomSheet.M0;
            TransitionManager.beginDelayedTransition((ViewGroup) callRateBottomSheet.getView(), callRateBottomSheet.F0);
            k77[] k77VarArr2 = CallRateBottomSheet.M0;
            ((jx3) callRateBottomSheet.L0.T0(callRateBottomSheet, k77VarArr2[7])).setVisibility(0);
            ((sxb) callRateBottomSheet.I0.T0(callRateBottomSheet, k77VarArr2[4])).setVisibility(8);
            callRateBottomSheet.z0().setVisibility(8);
        } else if (hhd.f(mf1Var, jf1.a)) {
            k77[] k77VarArr3 = CallRateBottomSheet.M0;
            callRateBottomSheet.z0().z0.g();
        } else {
            if (!hhd.f(mf1Var, kf1.a)) {
                throw new NoWhenBranchMatchedException();
            }
            hba hbaVar = new hba(callRateBottomSheet);
            hbaVar.h(new hge(r1a.F0));
            hbaVar.a(new hge(r1a.E0));
            hbaVar.f(new vba(l9a.o));
            hbaVar.j();
            callRateBottomSheet.r0(true);
        }
        return jue.a;
    }
}
