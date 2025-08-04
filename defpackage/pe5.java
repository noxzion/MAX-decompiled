package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pe5 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ qe5 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe5(qe5 qe5Var, Continuation continuation) {
        super(2, continuation);
        this.Y = qe5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pe5 pe5Var = (pe5) n((ez) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pe5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pe5 pe5Var = new pe5(this.Y, continuation);
        pe5Var.X = obj;
        return pe5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.B((ez) this.X);
        return jue.a;
    }
}
