package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l4d extends l5e implements i26 {
    public int X;
    public final /* synthetic */ t97 Y;
    public final /* synthetic */ ap3 Z;
    public final /* synthetic */ v4d w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4d(t97 t97Var, ap3 ap3Var, v4d v4dVar, Continuation continuation) {
        super(2, continuation);
        this.Y = t97Var;
        this.Z = ap3Var;
        this.w0 = v4dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((l4d) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new l4d(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            t97 t97Var = this.Y;
            u09 u09Var = new u09(new ck5(am7.c(((j2b) ((g2b) t97Var.getValue())).a.t()), new k4d(t97Var, null)), 25);
            this.X = 1;
            obj = ez3.D(u09Var, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        t0c t0cVarC = this.Z.c(((Number) obj).longValue());
        bw bwVar = new bw(12, this.w0);
        this.X = 2;
        Object objC = t0cVarC.a.c(new sc5(bwVar, 5), this);
        if (objC != pu3Var) {
            objC = jueVar;
        }
        return objC == pu3Var ? pu3Var : jueVar;
    }
}
