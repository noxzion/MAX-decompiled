package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class y02 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ b12 Y;
    public final /* synthetic */ rj5 Z;
    public final /* synthetic */ Object w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y02(b12 b12Var, rj5 rj5Var, Object obj, Continuation continuation) {
        super(2, continuation);
        this.Y = b12Var;
        this.Z = rj5Var;
        this.w0 = obj;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((y02) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new y02(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            k26 k26Var = this.Y.X;
            this.X = 1;
            if (k26Var.invoke(this.Z, this.w0, this) == pu3Var) {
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
