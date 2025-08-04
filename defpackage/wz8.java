package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wz8 extends l5e implements i26 {
    public final /* synthetic */ zz8 X;
    public final /* synthetic */ z63 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz8(zz8 zz8Var, a73 a73Var, Continuation continuation) {
        super(2, continuation);
        this.X = zz8Var;
        this.Y = a73Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        wz8 wz8Var = (wz8) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        wz8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new wz8(this.X, (a73) this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = zz8.I1;
        hba hbaVarB = this.X.B();
        hbaVarB.f(yba.a);
        hbaVarB.h(new hge(c7a.i0));
        hbaVarB.g(new dca(new hge(c7a.j0)));
        hbaVarB.d(new ss8(3, (a73) this.Y));
        hbaVarB.j();
        return jue.a;
    }
}
