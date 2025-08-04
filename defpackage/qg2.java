package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class qg2 extends l5e implements i26 {
    public final /* synthetic */ ah2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg2(ah2 ah2Var, Continuation continuation) {
        super(2, continuation);
        this.X = ah2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((qg2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new qg2(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k77[] k77VarArr = ah2.h1;
        ah2 ah2Var = this.X;
        k68 k68VarX = ah2Var.x();
        t0c t0cVar = ah2Var.a1;
        k68 k68Var = ((cg2) t0cVar.a.getValue()).a;
        boolean z = k68VarX instanceof i68;
        jue jueVar = jue.a;
        hcd hcdVar = ah2Var.b1;
        if (!z || !hhd.f(k68Var, k68VarX)) {
            hcdVar.g(Boolean.FALSE);
            return jueVar;
        }
        cg2 cg2Var = (cg2) t0cVar.a.getValue();
        cg2 cg2Var2 = new cg2((i68) null, 3);
        grd grdVar = ah2Var.Z0;
        grdVar.m(null, cg2Var2);
        grdVar.setValue(cg2Var);
        hcdVar.g(Boolean.TRUE);
        return jueVar;
    }
}
