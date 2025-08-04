package defpackage;

import java.util.Collections;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class t71 extends l5e implements i26 {
    public int X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((t71) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new t71(2, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            if (ek8.q(300L, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        tt6 tt6VarI = o2a.a.i();
        if (tt6VarI != null) {
            tt6VarI.f(Collections.singleton(new st6(qt6.x0, 1)), mnc.CALL);
        }
        return jue.a;
    }
}
