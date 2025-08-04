package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class os2 extends l5e implements i26 {
    public final /* synthetic */ bt2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os2(bt2 bt2Var, Continuation continuation) {
        super(2, continuation);
        this.X = bt2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        os2 os2Var = (os2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        os2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new os2(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        bt2 bt2Var = this.X;
        vs7 vs7Var = bt2Var.o;
        String str = ((js2) bt2Var.I0.getValue()).b;
        vs7Var.getClass();
        udd.q("vs7", "loadNextMessages");
        if (tic.c(vs7Var.k)) {
            dt dtVar = new dt(str, !r1g.p(vs7Var.r) ? vs7Var.r : null);
            ybe ybeVar = (ybe) vs7Var.d;
            ybeVar.getClass();
            mv9 mv9Var = new mv9(1, new joc(ybeVar, 6, dtVar));
            qmc qmcVar = vs7Var.c;
            yhd yhdVarI = mv9Var.i(qmcVar);
            lce lceVar = vs7Var.f;
            lceVar.getClass();
            yhd yhdVarI2 = yhdVarI.j(new ice(lceVar, 1, 0)).m(qmcVar).i(vs7Var.b);
            pn1 pn1Var = new pn1(new ps7(vs7Var, str, 0), 2, new os7(vs7Var, 1));
            yhdVarI2.k(pn1Var);
            vs7Var.k = pn1Var;
        } else {
            udd.q("vs7", "searchMessagesInternal: is loading, return");
        }
        return jue.a;
    }
}
