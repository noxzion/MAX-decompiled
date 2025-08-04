package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class im1 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ km1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im1(km1 km1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = km1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((im1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new im1(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            obj = ((ap3) this.Y.b.getValue()).d(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        tf3 tf3Var = (tf3) obj;
        long jN = tf3Var.n();
        String strD = tf3Var.d();
        if (strD == null) {
            strD = "";
        }
        return new cze(jN, strD, tf3Var.m(), tf3Var.w(), tf3Var.p(fj0.o));
    }
}
