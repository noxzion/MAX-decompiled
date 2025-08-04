package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class s3c extends l5e implements i26 {
    public int X;
    public final /* synthetic */ y3c Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3c(y3c y3cVar, Continuation continuation) {
        super(2, continuation);
        this.Y = y3cVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((s3c) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new s3c(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            if (ek8.q(200L, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        k77[] k77VarArr = y3c.N0;
        y3c y3cVar = this.Y;
        qod qodVarD = xs7.D(y3cVar.a, ((n3a) ((pae) y3cVar.Z.getValue())).b(), ru3.b, new u3c(y3cVar, null));
        y3cVar.M0.o1(y3cVar, y3c.N0[1], qodVarD);
        return jue.a;
    }
}
