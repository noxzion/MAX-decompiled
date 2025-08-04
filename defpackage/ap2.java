package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ap2 extends l5e implements i26 {
    public final /* synthetic */ gp2 X;
    public final /* synthetic */ vv3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap2(gp2 gp2Var, vv3 vv3Var, Continuation continuation) {
        super(2, continuation);
        this.X = gp2Var;
        this.Y = vv3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ap2 ap2Var = (ap2) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ap2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ap2(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        gp2.q(this.X, ((uv3) this.Y).b);
        return jue.a;
    }
}
