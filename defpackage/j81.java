package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.ui.indicator.CallIndicatorWidget;

/* loaded from: classes.dex */
public final class j81 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallIndicatorWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j81(CallIndicatorWidget callIndicatorWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = callIndicatorWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        j81 j81Var = (j81) n((x71) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        j81Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        j81 j81Var = new j81(this.Y, continuation);
        j81Var.X = obj;
        return j81Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        x71 x71Var = (x71) this.X;
        z71 z71VarL0 = CallIndicatorWidget.l0(this.Y);
        z71VarL0.setTitle(x71Var.a);
        z71VarL0.setIndicatorState(x71Var.b);
        return jue.a;
    }
}
