package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hy6 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ly6 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy6(ly6 ly6Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ly6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hy6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new hy6(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.Z;
            this.X = 1;
            if (hcdVar.a(null, this) == pu3Var) {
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
