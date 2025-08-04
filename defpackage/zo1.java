package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zo1 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ep1 Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo1(ep1 ep1Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Z = ep1Var;
        this.w0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zo1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zo1 zo1Var = new zo1(this.Z, this.w0, continuation);
        zo1Var.Y = obj;
        return zo1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        try {
            if (i == 0) {
                wx3.H(obj);
                ep1 ep1Var = this.Z;
                long j = this.w0;
                r59 r59Var = (r59) ep1Var.z.getValue();
                int i2 = zp4.o;
                long jP = mt0.P(10, eq4.SECONDS);
                this.X = 1;
                if (r59Var.s(j, jP, this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
            kccVar = jueVar;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            udd.s("CallEngineTag", "fail to fetch missed user", thA);
        }
        return jueVar;
    }
}
