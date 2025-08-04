package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.ratecall.CallRateBottomSheet;

/* loaded from: classes.dex */
public final class ff1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallRateBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff1(Continuation continuation, CallRateBottomSheet callRateBottomSheet) {
        super(2, continuation);
        this.Y = callRateBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ff1 ff1Var = (ff1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ff1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ff1 ff1Var = new ff1(continuation, this.Y);
        ff1Var.X = obj;
        return ff1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List<rxb> list = (List) this.X;
        k77[] k77VarArr = CallRateBottomSheet.M0;
        CallRateBottomSheet callRateBottomSheet = this.Y;
        callRateBottomSheet.getClass();
        ((sxb) callRateBottomSheet.I0.T0(callRateBottomSheet, CallRateBottomSheet.M0[4])).setButtonToolDataList(list);
        return jue.a;
    }
}
