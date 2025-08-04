package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vm5 extends l5e implements i26 {
    public final /* synthetic */ yh7 X;
    public final /* synthetic */ cw9 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm5(yh7 yh7Var, mr1 mr1Var, Continuation continuation) {
        super(2, continuation);
        this.X = yh7Var;
        this.Y = mr1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vm5 vm5Var = (vm5) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vm5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vm5(this.X, (mr1) this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.X.f(this.Y);
        return jue.a;
    }
}
