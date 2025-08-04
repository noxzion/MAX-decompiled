package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z91 extends l5e implements i26 {
    public final /* synthetic */ ga1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z91(ga1 ga1Var, Continuation continuation) {
        super(2, continuation);
        this.X = ga1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        z91 z91Var = (z91) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        z91Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new z91(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ga1 ga1Var = this.X;
        ga1Var.D0 = new Long(((gy9) ((pk) ga1Var.Y.getValue())).B(at7.W(this.X.b), true));
        return jue.a;
    }
}
