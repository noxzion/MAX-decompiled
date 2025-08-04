package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ll1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ aj1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll1(aj1 aj1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = aj1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ll1 ll1Var = (ll1) n((ome) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ll1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ll1 ll1Var = new ll1(this.Y, continuation);
        ll1Var.X = obj;
        return ll1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        udd.q(this.Y.getClass().getName(), ((ome) this.X).toString());
        return jue.a;
    }
}
