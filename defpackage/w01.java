package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.ui.call.panels.CallBottomPanelWidget;

/* loaded from: classes.dex */
public final class w01 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallBottomPanelWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w01(Continuation continuation, CallBottomPanelWidget callBottomPanelWidget) {
        super(2, continuation);
        this.Y = callBottomPanelWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        w01 w01Var = (w01) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        w01Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        w01 w01Var = new w01(continuation, this.Y);
        w01Var.X = obj;
        return w01Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        boolean zBooleanValue = ((Boolean) this.X).booleanValue();
        CallBottomPanelWidget callBottomPanelWidget = this.Y;
        if (zBooleanValue) {
            k77[] k77VarArr = CallBottomPanelWidget.w0;
            callBottomPanelWidget.l0().f();
        } else {
            k77[] k77VarArr2 = CallBottomPanelWidget.w0;
            callBottomPanelWidget.l0().b();
        }
        return jue.a;
    }
}
