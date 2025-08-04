package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rk5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ pj5 w0;
    public final /* synthetic */ d5b x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk5(long j, pj5 pj5Var, d5b d5bVar, Continuation continuation) {
        super(2, continuation);
        this.Z = j;
        this.w0 = pj5Var;
        this.x0 = d5bVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rk5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        rk5 rk5Var = new rk5(this.Z, this.w0, this.x0, continuation);
        rk5Var.Y = obj;
        return rk5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            long jE = zp4.e(this.Z);
            hu3 coroutineContext = ou3Var.getCoroutineContext();
            qk5 qk5Var = new qk5(new k7c(), jE, this.x0, new l7c(), ou3Var, coroutineContext);
            this.X = 1;
            if (this.w0.c(qk5Var, this) == pu3Var) {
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
