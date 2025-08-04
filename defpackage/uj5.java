package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class uj5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ k26 Z;
    public final /* synthetic */ rj5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj5(k26 k26Var, rj5 rj5Var, Continuation continuation) {
        super(2, continuation);
        this.Z = k26Var;
        this.w0 = rj5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((uj5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        uj5 uj5Var = new uj5(this.Z, this.w0, continuation);
        uj5Var.Y = obj;
        return uj5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            this.X = 1;
            if (this.Z.invoke(ou3Var, this.w0, this) == pu3Var) {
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
