package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class px2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ km4 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px2(km4 km4Var, Continuation continuation) {
        super(2, continuation);
        this.Y = km4Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        px2 px2Var = (px2) n((pda) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        px2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        px2 px2Var = new px2(this.Y, continuation);
        px2Var.X = obj;
        return px2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        pda pdaVar = (pda) this.X;
        ((grd) this.Y.Z).setValue(pdaVar);
        String str = (String) this.Y.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "big_flow: onEach " + pdaVar + ", isEmitted=true", null);
        }
        return jue.a;
    }
}
