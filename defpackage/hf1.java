package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.ratecall.CallRateBottomSheet;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class hf1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallRateBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf1(Continuation continuation, CallRateBottomSheet callRateBottomSheet) {
        super(2, continuation);
        this.Y = callRateBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hf1 hf1Var = (hf1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hf1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hf1 hf1Var = new hf1(continuation, this.Y);
        hf1Var.X = obj;
        return hf1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean zBooleanValue = ((Boolean) this.X).booleanValue();
        k77[] k77VarArr = CallRateBottomSheet.M0;
        CallRateBottomSheet callRateBottomSheet = this.Y;
        callRateBottomSheet.getClass();
        ((OneMeButton) callRateBottomSheet.K0.T0(callRateBottomSheet, CallRateBottomSheet.M0[6])).setVisibility(zBooleanValue ? 0 : 8);
        return jue.a;
    }
}
