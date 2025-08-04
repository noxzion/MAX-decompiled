package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class tr7 extends l5e implements i26 {
    public final /* synthetic */ xr7 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr7(xr7 xr7Var, Continuation continuation) {
        super(2, continuation);
        this.X = xr7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        tr7 tr7Var = (tr7) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        tr7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new tr7(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ((uma) this.X.c.getValue()).d(2, 1);
        return jue.a;
    }
}
