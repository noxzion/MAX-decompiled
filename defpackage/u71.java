package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u71 extends l5e implements i26 {
    public int X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((u71) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new u71(2, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            sk9 sk9Var = sk9.a;
            t71 t71Var = new t71(2, null);
            this.X = 1;
            if (xs7.U(sk9Var, t71Var, this) == pu3Var) {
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
