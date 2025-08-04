package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class kc1 extends l5e implements i26 {
    public final /* synthetic */ nc1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc1(nc1 nc1Var, Continuation continuation) {
        super(2, continuation);
        this.X = nc1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kc1 kc1Var = (kc1) n((eoc) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kc1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new kc1(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        taf.o(this.X.w0, eh1.C);
        return jue.a;
    }
}
