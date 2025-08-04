package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class wg2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ah2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg2(ah2 ah2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ah2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        wg2 wg2Var = (wg2) n((s78) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        wg2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wg2 wg2Var = new wg2(this.Y, continuation);
        wg2Var.X = obj;
        return wg2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        this.Y.M0.updateAndGet(new zx0(6, (s78) this.X));
        return jue.a;
    }
}
