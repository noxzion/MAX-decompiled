package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class dp1 extends l5e implements i26 {
    public final /* synthetic */ ep1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp1(ep1 ep1Var, Continuation continuation) {
        super(2, continuation);
        this.X = ep1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        dp1 dp1Var = (dp1) n((qja) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        dp1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dp1(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = ep1.K;
        ep1 ep1Var = this.X;
        iq1 iq1VarM = ep1Var.m();
        String str = ep1Var.j().c;
        boolean z = ep1Var.j().h;
        iq1VarM.getClass();
        iq1.c(iq1VarM, "BAD_CONNECTION_ALERT", str, "BAD_NETWORK", null, null, null, z, 56);
        return jue.a;
    }
}
