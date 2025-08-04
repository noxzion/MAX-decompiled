package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pv2 extends l5e implements i26 {
    public final /* synthetic */ t97 X;
    public final /* synthetic */ aw2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv2(t97 t97Var, aw2 aw2Var, Continuation continuation) {
        super(2, continuation);
        this.X = t97Var;
        this.Y = aw2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pv2 pv2Var = (pv2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pv2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new pv2(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ((t52) this.X.getValue()).G = this.Y.b;
        return jue.a;
    }
}
