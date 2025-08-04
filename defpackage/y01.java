package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.ui.call.panels.CallBottomPanelWidget;

/* loaded from: classes.dex */
public final class y01 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallBottomPanelWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y01(Continuation continuation, CallBottomPanelWidget callBottomPanelWidget) {
        super(2, continuation);
        this.Y = callBottomPanelWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        y01 y01Var = (y01) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        y01Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        y01 y01Var = new y01(continuation, this.Y);
        y01Var.X = obj;
        return y01Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        wp0 wp0Var = (wp0) this.X;
        k77[] k77VarArr = CallBottomPanelWidget.w0;
        CallBottomPanelWidget callBottomPanelWidget = this.Y;
        h01 h01VarL0 = callBottomPanelWidget.l0();
        h01 h01VarL02 = callBottomPanelWidget.l0();
        if (!(h01VarL02 instanceof View)) {
            h01VarL02 = null;
        }
        if (h01VarL02 != null && h01VarL02.getVisibility() == 0) {
            h01VarL0.setVideoEnabled(wp0Var.b);
            hy7 hy7Var = wp0Var.a;
            h01VarL0.setMicrophoneEnabled(hy7Var);
            h01VarL0.setRaiseHand(wp0Var.c);
            callBottomPanelWidget.l0().setAudioInfo(wp0Var.d);
            h01 h01VarL03 = callBottomPanelWidget.l0();
            boolean z = hy7Var == hy7.b;
            if (((aj1) callBottomPanelWidget.c.getValue()).u()) {
                callBottomPanelWidget.X.o1(callBottomPanelWidget, CallBottomPanelWidget.w0[1], z ? xs7.E(callBottomPanelWidget.getViewLifecycleScope(), null, null, new v01(callBottomPanelWidget, h01VarL03, null), 3) : null);
            }
        }
        return jue.a;
    }
}
