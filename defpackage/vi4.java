package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vi4 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ wi4 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi4(wi4 wi4Var, Continuation continuation) {
        super(2, continuation);
        this.Y = wi4Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vi4) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vi4(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            wi4 wi4Var = this.Y;
            lc9 lc9Var = (lc9) wi4Var.c.getValue();
            int i2 = zp4.o;
            q02 q02VarM = vx3.M(lc9Var, mt0.P(1, eq4.SECONDS));
            bw bwVar = new bw(5, wi4Var);
            this.X = 1;
            Object objC = q02VarM.c(new ac(bwVar, 18, wi4Var), this);
            if (objC != pu3Var) {
                objC = jueVar;
            }
            if (objC == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
