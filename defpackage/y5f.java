package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class y5f extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ a6f Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5f(a6f a6fVar, Continuation continuation) {
        super(2, continuation);
        this.Y = a6fVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        y5f y5fVar = (y5f) n((ez) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        y5fVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        y5f y5fVar = new y5f(this.Y, continuation);
        y5fVar.X = obj;
        return y5fVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ez ezVar = (ez) this.X;
        k77[] k77VarArr = a6f.O0;
        this.Y.u(ezVar);
        return jue.a;
    }
}
