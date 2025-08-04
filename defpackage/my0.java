package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class my0 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ py0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my0(py0 py0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = py0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((my0) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new my0(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            py0 py0Var = this.Y;
            bs bsVar = (bs) py0Var.Y.get();
            this.X = 1;
            if (py0.b(py0Var, bsVar, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
