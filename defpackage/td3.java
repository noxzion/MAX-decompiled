package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class td3 {
    public final grd a;

    public td3(pae paeVar, f3d f3dVar) {
        ContextScope contextScopeA = n1g.a(((n3a) paeVar).a().limitedParallelism(1, "conn-events"));
        h3d h3dVar = (h3d) f3dVar;
        grd grdVarA = hrd.a(Integer.valueOf(h3dVar.h));
        this.a = grdVarA;
        ez3.N(new ck5(am7.c(h3dVar.e), new zv(2, grdVarA, mc9.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 15), 5), contextScopeA);
    }
}
