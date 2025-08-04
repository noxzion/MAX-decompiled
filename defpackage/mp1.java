package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class mp1 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ op1 Y;
    public final /* synthetic */ m21 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp1(op1 op1Var, m21 m21Var, Continuation continuation) {
        super(2, continuation);
        this.Y = op1Var;
        this.Z = m21Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((mp1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new mp1(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.a;
            g61 g61Var = new g61(this.Z);
            this.X = 1;
            if (hcdVar.a(g61Var, this) == pu3Var) {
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
