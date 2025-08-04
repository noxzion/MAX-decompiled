package defpackage;

import android.transition.TransitionManager;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.ratecall.CallRateBottomSheet;

/* loaded from: classes.dex */
public final class gf1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ View Y;
    public final /* synthetic */ CallRateBottomSheet Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf1(Continuation continuation, View view, CallRateBottomSheet callRateBottomSheet) {
        super(2, continuation);
        this.Y = view;
        this.Z = callRateBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gf1 gf1Var = (gf1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gf1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gf1 gf1Var = new gf1(continuation, this.Y, this.Z);
        gf1Var.X = obj;
        return gf1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List<nf1> list = (List) this.X;
        ViewGroup viewGroup = (ViewGroup) this.Y;
        CallRateBottomSheet callRateBottomSheet = this.Z;
        TransitionManager.beginDelayedTransition(viewGroup, callRateBottomSheet.F0);
        xxb xxbVarZ0 = callRateBottomSheet.z0();
        xxbVarZ0.E0.clear();
        xxbVarZ0.removeAllViews();
        callRateBottomSheet.z0().setVisibility(list.isEmpty() ^ true ? 0 : 8);
        for (nf1 nf1Var : list) {
            callRateBottomSheet.z0().a(nf1Var.a, String.valueOf(nf1Var.b.a(callRateBottomSheet.getContext())));
        }
        return jue.a;
    }
}
