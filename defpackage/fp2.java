package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fp2 extends l5e implements i26 {
    public final /* synthetic */ gp2 X;
    public final /* synthetic */ i22 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fp2(gp2 gp2Var, i22 i22Var, Continuation continuation) {
        super(2, continuation);
        this.X = gp2Var;
        this.Y = i22Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        fp2 fp2Var = (fp2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        fp2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fp2(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        gp2.q(this.X, this.Y.a);
        return jue.a;
    }
}
