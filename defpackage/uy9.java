package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class uy9 extends l5e implements i26 {
    public int X;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((uy9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new uy9(2, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ik5 ik5VarG = ((b92) ((v72) nqc.a.getAccessor().c(v72.class))).g();
            this.X = 1;
            if (ez3.c0(ik5VarG, this) == pu3Var) {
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
