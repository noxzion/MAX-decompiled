package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class it2 extends l5e implements i26 {
    public int X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((it2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new it2(2, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            int i2 = zp4.o;
            long jP = mt0.P(2, eq4.SECONDS);
            this.X = 1;
            if (ek8.r(jP, this) == pu3Var) {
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
