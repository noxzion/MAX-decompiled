package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.ui.call.panels.CallBottomPanelWidget;

/* loaded from: classes.dex */
public final class x01 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallBottomPanelWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x01(Continuation continuation, CallBottomPanelWidget callBottomPanelWidget) {
        super(2, continuation);
        this.Y = callBottomPanelWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        x01 x01Var = (x01) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        x01Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        x01 x01Var = new x01(continuation, this.Y);
        x01Var.X = obj;
        return x01Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean zBooleanValue = ((Boolean) this.X).booleanValue();
        CallBottomPanelWidget callBottomPanelWidget = this.Y;
        if (zBooleanValue) {
            k77[] k77VarArr = CallBottomPanelWidget.w0;
            callBottomPanelWidget.l0().h();
        } else {
            k77[] k77VarArr2 = CallBottomPanelWidget.w0;
            callBottomPanelWidget.l0().c();
        }
        return jue.a;
    }
}
