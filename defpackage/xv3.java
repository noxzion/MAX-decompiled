package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xv3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ yv3 Y;
    public final /* synthetic */ jh0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv3(yv3 yv3Var, jh0 jh0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = yv3Var;
        this.Z = jh0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xv3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xv3(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.a;
            tv3 tv3Var = new tv3(this.Z.a);
            this.X = 1;
            if (hcdVar.a(tv3Var, this) == pu3Var) {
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
