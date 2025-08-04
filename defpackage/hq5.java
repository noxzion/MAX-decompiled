package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class hq5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ rq5 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq5(Object obj, Continuation continuation, rq5 rq5Var) {
        super(2, continuation);
        this.Y = obj;
        this.Z = rq5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hq5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new hq5(this.Y, continuation, this.Z);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            long jLongValue = ((Number) this.Y).longValue();
            k77[] k77VarArr = rq5.H0;
            bv2 bv2Var = (bv2) this.Z.Z.getValue();
            this.X = 1;
            obj = ((aw2) bv2Var).k(jLongValue, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        i22 i22Var = (i22) obj;
        if (i22Var != null) {
            return new Long(i22Var.a);
        }
        return null;
    }
}
