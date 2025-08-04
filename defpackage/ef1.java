package defpackage;

import android.widget.TextView;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.ratecall.CallRateBottomSheet;

/* loaded from: classes.dex */
public final class ef1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallRateBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef1(Continuation continuation, CallRateBottomSheet callRateBottomSheet) {
        super(2, continuation);
        this.Y = callRateBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ef1 ef1Var = (ef1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ef1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ef1 ef1Var = new ef1(continuation, this.Y);
        ef1Var.X = obj;
        return ef1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        mge mgeVar = (mge) this.X;
        k77[] k77VarArr = CallRateBottomSheet.M0;
        CallRateBottomSheet callRateBottomSheet = this.Y;
        callRateBottomSheet.getClass();
        ((TextView) callRateBottomSheet.H0.T0(callRateBottomSheet, CallRateBottomSheet.M0[3])).setText(mgeVar.a(callRateBottomSheet.getContext()));
        return jue.a;
    }
}
