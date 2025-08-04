package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class er2 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((er2) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        er2 er2Var = new er2(2, continuation);
        er2Var.Y = obj;
        return er2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            rj5 rj5Var = (rj5) this.Y;
            cq2 cq2Var = cq2.a;
            this.X = 1;
            if (rj5Var.a(cq2Var, this) == pu3Var) {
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
