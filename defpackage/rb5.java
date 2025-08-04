package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rb5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ i26 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb5(ub5 ub5Var, Continuation continuation) {
        super(2, continuation);
        this.Z = ub5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rb5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        rb5 rb5Var = new rb5((ub5) this.Z, continuation);
        rb5Var.Y = obj;
        return rb5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            this.X = 1;
            obj = this.Z.invoke(ou3Var, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
