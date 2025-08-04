package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ub5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ g0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub5(g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = g0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ub5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ub5(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            g0 g0Var = this.Y;
            this.X = 1;
            zv1 zv1Var = new zv1(1, urd.y(this));
            zv1Var.n();
            zv1Var.d(new sb5(g0Var, 0));
            g0Var.m(new tb5(0, zv1Var), new gr(2));
            obj = zv1Var.m();
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
