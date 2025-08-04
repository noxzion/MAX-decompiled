package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vr7 extends l5e implements i26 {
    public final /* synthetic */ xr7 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr7(xr7 xr7Var, Continuation continuation) {
        super(2, continuation);
        this.X = xr7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vr7 vr7Var = (vr7) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vr7Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vr7(this.X, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ((uma) this.X.c.getValue()).e(2, 1);
        return jue.a;
    }
}
