package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qz8 extends l5e implements i26 {
    public final /* synthetic */ zz8 X;
    public final /* synthetic */ vo8 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz8(zz8 zz8Var, vo8 vo8Var, Continuation continuation) {
        super(2, continuation);
        this.X = zz8Var;
        this.Y = vo8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        qz8 qz8Var = (qz8) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        qz8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new qz8(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        long j = this.Y.b;
        k77[] k77VarArr = zz8.I1;
        this.X.J(j, false, false, false);
        return jue.a;
    }
}
