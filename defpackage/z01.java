package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.ui.call.panels.CallBottomPanelWidget;

/* loaded from: classes.dex */
public final class z01 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallBottomPanelWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z01(Continuation continuation, CallBottomPanelWidget callBottomPanelWidget) {
        super(2, continuation);
        this.Y = callBottomPanelWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        z01 z01Var = (z01) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        z01Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        z01 z01Var = new z01(continuation, this.Y);
        z01Var.X = obj;
        return z01Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (((Boolean) this.X).booleanValue()) {
            k77[] k77VarArr = CallBottomPanelWidget.w0;
            CallBottomPanelWidget callBottomPanelWidget = this.Y;
            callBottomPanelWidget.l0().a();
            nq3 nq3Var = callBottomPanelWidget.Y;
            if (nq3Var != null) {
                nq3Var.dismiss();
            }
            callBottomPanelWidget.Y = null;
        }
        return jue.a;
    }
}
