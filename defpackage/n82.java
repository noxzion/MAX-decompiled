package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class n82 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ b92 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n82(b92 b92Var, Continuation continuation) {
        super(2, continuation);
        this.Y = b92Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((n82) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new n82(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            String str = b92.O0;
            udc udcVarE = this.Y.e();
            this.X = 1;
            udcVarE.getClass();
            if (a24.m0(udcVarE.a, new e98(27, udcVarE), this) == pu3Var) {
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
