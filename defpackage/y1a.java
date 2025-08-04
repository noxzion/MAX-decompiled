package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes.dex */
public final class y1a implements t72 {
    public final t97 a;
    public final hcd b;

    public y1a(pae paeVar, t97 t97Var, ku3 ku3Var) {
        this.a = t97Var;
        ContextScope contextScopeA = n1g.a(((n3a) paeVar).a().limitedParallelism(1, "AnimojiVerifier").plus(ku3Var));
        hcd hcdVarB = icd.b(0, 10, 0, 5);
        this.b = hcdVarB;
        int i = zp4.o;
        ez3.N(new ck5(ez3.z(vx3.M(hcdVarB, mt0.P(1, eq4.SECONDS))), new tg9(2, this, y1a.class, "internalVerify", "internalVerify(Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 1), 5), contextScopeA);
    }
}
