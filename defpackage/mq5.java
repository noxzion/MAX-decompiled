package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class mq5 extends l5e implements i26 {
    public final /* synthetic */ rq5 X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq5(rq5 rq5Var, long j, Continuation continuation) {
        super(2, continuation);
        this.X = rq5Var;
        this.Y = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        mq5 mq5Var = (mq5) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        mq5Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new mq5(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = rq5.H0;
        this.X.s(this.Y);
        return jue.a;
    }
}
