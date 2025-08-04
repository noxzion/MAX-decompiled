package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class hi1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ aj1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi1(aj1 aj1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = aj1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        hi1 hi1Var = (hi1) n((sg9) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        hi1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hi1 hi1Var = new hi1(this.Y, continuation);
        hi1Var.X = obj;
        return hi1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        taf.o(this.Y.Q0, (sg9) this.X);
        return jue.a;
    }
}
