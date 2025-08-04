package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ri3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ hj3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri3(hj3 hj3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = hj3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ri3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ri3(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            hj3 hj3Var = this.Y;
            xf3 xf3Var = (xf3) hj3Var.x.getValue();
            this.X = 1;
            xf3Var.a(hj3Var.n);
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
