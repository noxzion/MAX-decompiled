package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ii2 extends l5e implements i26 {
    public ki2 X;
    public pk Y;
    public int Z;
    public final /* synthetic */ ki2 w0;
    public final /* synthetic */ String x0;
    public final /* synthetic */ long y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii2(ki2 ki2Var, String str, long j, Continuation continuation) {
        super(2, continuation);
        this.w0 = ki2Var;
        this.x0 = str;
        this.y0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ii2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ii2(this.w0, this.x0, this.y0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ki2 ki2Var;
        pk pkVar;
        pu3 pu3Var = pu3.a;
        int i = this.Z;
        if (i == 0) {
            wx3.H(obj);
            ki2Var = this.w0;
            pk pkVar2 = ki2Var.b;
            this.X = ki2Var;
            this.Y = pkVar2;
            this.Z = 1;
            Object objD = ez3.D(ki2Var.a, this);
            if (objD == pu3Var) {
                return pu3Var;
            }
            pkVar = pkVar2;
            obj = objD;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pkVar = this.Y;
            ki2Var = this.X;
            wx3.H(obj);
        }
        long jLongValue = ((Number) obj).longValue();
        gy9 gy9Var = (gy9) pkVar;
        ki2Var.i = gy9.v(gy9Var, new b99(this.x0, ((j2b) gy9Var.z()).a.n(), jLongValue, this.y0));
        return jue.a;
    }
}
