package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xn0 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ao0 Y;
    public final /* synthetic */ lp3 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn0(ao0 ao0Var, lp3 lp3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ao0Var;
        this.Z = lp3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xn0) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xn0(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.b;
            un0 un0Var = new un0(this.Z);
            this.X = 1;
            if (hcdVar.a(un0Var, this) == pu3Var) {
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
