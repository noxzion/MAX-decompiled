package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ns2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ bt2 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ ym8 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns2(bt2 bt2Var, long j, ym8 ym8Var, Continuation continuation) {
        super(2, continuation);
        this.Y = bt2Var;
        this.Z = j;
        this.w0 = ym8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ns2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ns2(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            b29 b29Var = (b29) this.Y.B0.getValue();
            this.X = 1;
            b29Var.getClass();
            obj = a24.m0(b29Var.a.a.m(), new z19(b29Var, this.Z, this.w0, null), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        vo8 vo8Var = (vo8) obj;
        if (vo8Var != null) {
            return new Long(vo8Var.b);
        }
        return null;
    }
}
