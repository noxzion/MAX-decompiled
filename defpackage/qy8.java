package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qy8 extends l5e implements i26 {
    public final /* synthetic */ zz8 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy8(zz8 zz8Var, Continuation continuation) {
        super(2, continuation);
        this.X = zz8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        qy8 qy8Var = (qy8) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        qy8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new qy8(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = zz8.I1;
        hba hbaVarB = this.X.B();
        hbaVarB.f(new vba(phc.J));
        hbaVarB.h(new hge(c7a.d0));
        hbaVarB.j();
        return jue.a;
    }
}
