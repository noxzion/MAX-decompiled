package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ni1 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ aj1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni1(aj1 aj1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = aj1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ni1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ni1(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            aj1 aj1Var = this.Y;
            bc bcVarS = ez3.s(aj1Var.G0, aj1Var.A0, aj1Var.H0, new mi1(aj1Var, null, 0));
            this.X = 1;
            if (ez3.p(bcVarS, this) == pu3Var) {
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
