package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v02 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ w02 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v02(w02 w02Var, Continuation continuation) {
        super(2, continuation);
        this.Z = w02Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((v02) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        v02 v02Var = new v02(this.Z, continuation);
        v02Var.Y = obj;
        return v02Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            rj5 rj5Var = (rj5) this.Y;
            this.X = 1;
            if (this.Z.m(rj5Var, this) == pu3Var) {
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
