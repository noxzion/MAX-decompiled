package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class tm2 extends l5e implements i26 {
    public km4 X;
    public int Y;
    public final /* synthetic */ nn2 Z;
    public final /* synthetic */ CharSequence w0;
    public final /* synthetic */ Long x0;
    public final /* synthetic */ Long y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm2(nn2 nn2Var, CharSequence charSequence, Long l, Long l2, Continuation continuation) {
        super(2, continuation);
        this.Z = nn2Var;
        this.w0 = charSequence;
        this.x0 = l;
        this.y0 = l2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((tm2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new tm2(this.Z, this.w0, this.x0, this.y0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        km4 km4Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            nn2 nn2Var = this.Z;
            km4Var = nn2Var.w0;
            this.X = km4Var;
            this.Y = 1;
            obj = nn2Var.y(this);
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
            km4Var = this.X;
            wx3.H(obj);
        }
        km4 km4Var2 = km4Var;
        long jLongValue = ((Number) obj).longValue();
        this.X = null;
        this.Y = 2;
        Object objU = xs7.U(((n3a) ((pae) ((t97) km4Var2.x0).getValue())).b(), new jm4(km4Var2, jLongValue, this.w0, this.y0, this.x0, null), this);
        if (objU != pu3Var) {
            objU = jueVar;
        }
        return objU == pu3Var ? pu3Var : jueVar;
    }
}
