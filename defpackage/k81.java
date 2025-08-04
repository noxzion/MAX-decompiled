package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.ui.indicator.CallIndicatorWidget;

/* loaded from: classes.dex */
public final class k81 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallIndicatorWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k81(CallIndicatorWidget callIndicatorWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = callIndicatorWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        k81 k81Var = (k81) n((String) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        k81Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        k81 k81Var = new k81(this.Y, continuation);
        k81Var.X = obj;
        return k81Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        CallIndicatorWidget.l0(this.Y).setTime((String) this.X);
        return jue.a;
    }
}
