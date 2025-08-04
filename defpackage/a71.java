package defpackage;

import java.util.Collections;
import kotlin.coroutines.Continuation;
import one.me.calllist.ui.CallHistoryScreen;

/* loaded from: classes.dex */
public final class a71 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallHistoryScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a71(Continuation continuation, CallHistoryScreen callHistoryScreen) {
        super(2, continuation);
        this.Y = callHistoryScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        a71 a71Var = (a71) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        a71Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        a71 a71Var = new a71(continuation, this.Y);
        a71Var.X = obj;
        return a71Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        grd grdVar;
        Object value;
        wx3.H(obj);
        k77[] k77VarArr = CallHistoryScreen.G0;
        CallHistoryScreen callHistoryScreen = this.Y;
        boolean z = ((c71) callHistoryScreen.m0().Z.getValue()).a;
        n0c n0cVar = callHistoryScreen.Y;
        if (z) {
            ((nea) n0cVar.T0(callHistoryScreen, CallHistoryScreen.G0[1])).c(String.valueOf(((c71) callHistoryScreen.m0().Z.getValue()).b.size()), Collections.singletonList(new kea(0, ctb.call_history_item_call_toolbar_action_remove, bnb.ic_delete_22)), new y61(callHistoryScreen, 0), new l(15, callHistoryScreen));
        } else {
            e71 e71VarM0 = callHistoryScreen.m0();
            do {
                grdVar = e71VarM0.Z;
                value = grdVar.getValue();
            } while (!grdVar.b(value, new c71()));
            ((nea) n0cVar.T0(callHistoryScreen, CallHistoryScreen.G0[1])).a();
        }
        nea neaVar = (nea) n0cVar.T0(callHistoryScreen, CallHistoryScreen.G0[1]);
        ((pea) neaVar.D0.getValue()).setSelectionTitle(String.valueOf(((c71) callHistoryScreen.m0().Z.getValue()).b.size()));
        return jue.a;
    }
}
