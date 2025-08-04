package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class sm2 extends l5e implements i26 {
    public acc X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ nn2 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm2(nn2 nn2Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = nn2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sm2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        sm2 sm2Var = new sm2(this.w0, continuation);
        sm2Var.Z = obj;
        return sm2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        ou3 ou3Var;
        acc accVar;
        Object objY;
        ou3 ou3Var2;
        ybc ybcVar;
        CharSequence charSequence;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        nn2 nn2Var = this.w0;
        if (i == 0) {
            wx3.H(obj);
            ou3Var = (ou3) this.Z;
            accVar = nn2Var.Y;
            this.Z = ou3Var;
            this.X = accVar;
            this.Y = 1;
            objY = nn2Var.y(this);
            if (objY == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ou3Var2 = (ou3) this.Z;
                wx3.H(obj);
                ybcVar = (ybc) obj;
                jue jueVar = jue.a;
                if (ybcVar != null && (charSequence = ybcVar.a) != null && !h0e.c0(charSequence)) {
                    udd.q(ou3Var2.getClass().getName(), "send restored draft on UI");
                    taf.o(nn2Var.c1, new bm2(charSequence, ybcVar.c, ybcVar.b));
                }
                return jueVar;
            }
            accVar = this.X;
            ou3 ou3Var3 = (ou3) this.Z;
            wx3.H(obj);
            objY = obj;
            ou3Var = ou3Var3;
        }
        long jLongValue = ((Number) objY).longValue();
        this.Z = ou3Var;
        this.X = null;
        this.Y = 2;
        Object objU = xs7.U(((n3a) ((pae) accVar.c.getValue())).b(), new zbc(accVar, jLongValue, null), this);
        if (objU == pu3Var) {
            return pu3Var;
        }
        ou3 ou3Var4 = ou3Var;
        obj = objU;
        ou3Var2 = ou3Var4;
        ybcVar = (ybc) obj;
        jue jueVar2 = jue.a;
        if (ybcVar != null) {
            udd.q(ou3Var2.getClass().getName(), "send restored draft on UI");
            taf.o(nn2Var.c1, new bm2(charSequence, ybcVar.c, ybcVar.b));
        }
        return jueVar2;
    }
}
