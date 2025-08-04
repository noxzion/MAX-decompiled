package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class gi2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ hi2 Y;
    public final /* synthetic */ ym8 Z;
    public final /* synthetic */ ds8 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi2(hi2 hi2Var, ym8 ym8Var, ds8 ds8Var, Continuation continuation) {
        super(2, continuation);
        this.Y = hi2Var;
        this.Z = ym8Var;
        this.w0 = ds8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gi2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gi2(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        hi2 hi2Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            obj = hi2.b(hi2Var, this.Z, this);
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
        ((grd) hi2Var.h).m(null, new cg6(vo8Var.o, vo8Var.b, vo8Var.c, this.w0.o));
        return jue.a;
    }
}
