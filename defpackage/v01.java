package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.ui.call.panels.CallBottomPanelWidget;

/* loaded from: classes.dex */
public final class v01 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallBottomPanelWidget Y;
    public final /* synthetic */ h01 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v01(CallBottomPanelWidget callBottomPanelWidget, h01 h01Var, Continuation continuation) {
        super(2, continuation);
        this.Y = callBottomPanelWidget;
        this.Z = h01Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        v01 v01Var = (v01) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        v01Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        v01 v01Var = new v01(this.Y, this.Z, continuation);
        v01Var.X = obj;
        return v01Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        k77[] k77VarArr = CallBottomPanelWidget.w0;
        ez3.N(new ck5(this.Y.m0().A0, new hp0(2, this.Z, h01.class, "setVolumeMicrophone", "setVolumeMicrophone(F)V", 4, 3), 5), ou3Var);
        return jue.a;
    }
}
