package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class oy0 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ py0 Y;
    public final /* synthetic */ bs Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy0(py0 py0Var, bs bsVar, Continuation continuation) {
        super(2, continuation);
        this.Y = py0Var;
        this.Z = bsVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((oy0) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new oy0(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            km1 km1Var = this.Y.b;
            this.X = 1;
            if (km1Var.b(this.Z, this) == pu3Var) {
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
