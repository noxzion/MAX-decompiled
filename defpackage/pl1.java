package defpackage;

import kotlin.coroutines.Continuation;
import one.me.calls.ui.ui.call.panels.CallTopPanelWidget;

/* loaded from: classes.dex */
public final class pl1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallTopPanelWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl1(Continuation continuation, CallTopPanelWidget callTopPanelWidget) {
        super(2, continuation);
        this.Y = callTopPanelWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pl1 pl1Var = (pl1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pl1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pl1 pl1Var = new pl1(continuation, this.Y);
        pl1Var.X = obj;
        return pl1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ome omeVar = (ome) this.X;
        k77[] k77VarArr = CallTopPanelWidget.o;
        jl1 jl1VarL0 = this.Y.l0();
        jl1VarL0.setVisibility(omeVar.d ? 0 : 8);
        if (jl1VarL0.getVisibility() == 0) {
            jl1VarL0.setMode(omeVar.c);
            jl1VarL0.c(omeVar.e);
            jl1VarL0.d(omeVar.f, omeVar.i);
            jl1VarL0.setMoreState(omeVar.g);
            jl1VarL0.setAddUserState(omeVar.h);
            jl1VarL0.e(omeVar.b);
        }
        return jue.a;
    }
}
