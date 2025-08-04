package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pj3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ rj3 Y;
    public final /* synthetic */ lp3 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj3(rj3 rj3Var, lp3 lp3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = rj3Var;
        this.Z = lp3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pj3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new pj3(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.a;
            kj3 kj3Var = new kj3(lp.V(this.Z.b));
            this.X = 1;
            if (hcdVar.a(kj3Var, this) == pu3Var) {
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
