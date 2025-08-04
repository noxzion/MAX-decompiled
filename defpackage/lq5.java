package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class lq5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ rq5 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq5(rq5 rq5Var, Continuation continuation) {
        super(2, continuation);
        this.Y = rq5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((lq5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new lq5(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        rq5 rq5Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            v72 v72Var = rq5Var.X;
            this.X = 1;
            if (((b92) v72Var).c(rq5Var.b, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        taf.o(rq5Var.B0, new rp5(false));
        return jue.a;
    }
}
