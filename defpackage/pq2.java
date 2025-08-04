package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class pq2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ rq2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq2(rq2 rq2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = rq2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        pq2 pq2Var = (pq2) n((ep5) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        pq2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        pq2 pq2Var = new pq2(this.Y, continuation);
        pq2Var.X = obj;
        return pq2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.c.setValue((ep5) this.X);
        return jue.a;
    }
}
