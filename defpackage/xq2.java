package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xq2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kr2 Y;
    public final /* synthetic */ dq2 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq2(kr2 kr2Var, dq2 dq2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = kr2Var;
        this.Z = dq2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xq2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xq2(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            bq2 bq2Var = (bq2) this.Z;
            this.X = 1;
            if (kr2.a(this.Y, bq2Var, this) == pu3Var) {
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
