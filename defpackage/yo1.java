package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class yo1 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ep1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo1(ep1 ep1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ep1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yo1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new yo1(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            return jueVar;
        }
        wx3.H(obj);
        ep1 ep1Var = this.Y;
        hcd hcdVar = ((jp1) ep1Var.q.getValue()).a;
        bw bwVar = new bw(4, ep1Var);
        this.X = 1;
        hcdVar.c(new wi1(bwVar, 4), this);
        return pu3Var;
    }
}
