package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class te2 extends l5e implements i26 {
    public final /* synthetic */ gf2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te2(gf2 gf2Var, Continuation continuation) {
        super(2, continuation);
        this.X = gf2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((te2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new te2(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = gf2.V0;
        hba hbaVar = (hba) this.X.B0.getValue();
        hbaVar.h(new hge(l8a.S1));
        hbaVar.f(new vba(phc.n));
        return hbaVar.j();
    }
}
