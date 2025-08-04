package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vl2 extends l5e implements i26 {
    public final /* synthetic */ nn2 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl2(nn2 nn2Var, Continuation continuation) {
        super(2, continuation);
        this.X = nn2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vl2 vl2Var = (vl2) n((cf5) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vl2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vl2(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        taf.o(this.X.c1, new dm2(k2a.m, new Integer(k2a.l), null, 4));
        return jue.a;
    }
}
