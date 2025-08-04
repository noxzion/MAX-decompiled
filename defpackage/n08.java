package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class n08 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ lt1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n08(Continuation continuation, lt1 lt1Var) {
        super(2, continuation);
        this.Y = lt1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        n08 n08Var = (n08) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        n08Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        n08 n08Var = new n08(continuation, this.Y);
        n08Var.X = obj;
        return n08Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.setVisibility(((Boolean) this.X).booleanValue() ? 0 : 8);
        return jue.a;
    }
}
