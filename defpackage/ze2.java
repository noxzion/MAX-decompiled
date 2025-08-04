package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ze2 extends l5e implements i26 {
    public final /* synthetic */ o10 X;
    public final /* synthetic */ gf2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze2(o10 o10Var, gf2 gf2Var, Continuation continuation) {
        super(2, continuation);
        this.X = o10Var;
        this.Y = gf2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ze2 ze2Var = (ze2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ze2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ze2(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        int i = this.X.d() ? l8a.P1 : l8a.Q1;
        k77[] k77VarArr = gf2.V0;
        hba hbaVar = (hba) this.Y.B0.getValue();
        hbaVar.h(new hge(i));
        hbaVar.f(new vba(phc.n));
        hbaVar.j();
        return jue.a;
    }
}
