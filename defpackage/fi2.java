package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class fi2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ hi2 Y;
    public final /* synthetic */ ym8 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi2(hi2 hi2Var, ym8 ym8Var, Continuation continuation) {
        super(2, continuation);
        this.Y = hi2Var;
        this.Z = ym8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fi2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new fi2(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        hi2 hi2Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            ki2 ki2Var = (ki2) hi2Var.a;
            this.X = 1;
            obj = ez3.D(ki2Var.a, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        long jLongValue = ((Number) obj).longValue();
        to8 to8Var = (to8) ((t97) hi2Var.d).getValue();
        ym8 ym8Var = this.Z;
        vo8 vo8VarJ = to8Var.j(jLongValue, ym8Var.a);
        if (vo8VarJ == null) {
            long jS = ((lqc) ((f03) ((t97) hi2Var.f).getValue())).s();
            t97 t97Var = (t97) hi2Var.d;
            vo8VarJ = ((to8) t97Var.getValue()).q(((to8) t97Var.getValue()).f(jLongValue, jS, this.Z));
            ((t52) ((t97) hi2Var.e).getValue()).T(jLongValue, ym8Var.o == jS, vo8VarJ, false, 0L);
        }
        return vo8VarJ;
    }
}
