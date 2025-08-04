package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xe2 extends l5e implements i26 {
    public Object X;
    public List Y;
    public int Z;
    public final /* synthetic */ gf2 w0;
    public final /* synthetic */ vc2 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe2(gf2 gf2Var, vc2 vc2Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = gf2Var;
        this.x0 = vc2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xe2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xe2(this.w0, this.x0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        List listF;
        gf2 gf2Var;
        mc9 mc9Var;
        pu3 pu3Var = pu3.a;
        int i = this.Z;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = gf2.V0;
            gf2 gf2Var2 = this.w0;
            i22 i22VarV = gf2Var2.v();
            xm8 xm8Var = i22VarV != null ? i22VarV.c : null;
            Long lValueOf = xm8Var != null ? Long.valueOf(xm8Var.getC()) : null;
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                Object[] objArr = {Long.valueOf(jLongValue)};
                vc2 vc2Var = this.x0;
                udd.p(vc2Var.a, "getHistoryItems: %d", objArr);
                listF = vc2Var.b.f(jLongValue);
                this.X = gf2Var2;
                this.Y = listF;
                this.Z = 1;
                if (gf2.t(gf2Var2, listF, this) == pu3Var) {
                    return pu3Var;
                }
                gf2Var = gf2Var2;
            }
            return jue.a;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mc9Var = (mc9) this.X;
            wx3.H(obj);
            mc9Var.setValue(obj);
            return jue.a;
        }
        listF = this.Y;
        gf2Var = (gf2) this.X;
        wx3.H(obj);
        grd grdVar = gf2Var.S0;
        this.X = grdVar;
        this.Y = null;
        this.Z = 2;
        Object objA = gf2Var.A(listF, null, this);
        if (objA == pu3Var) {
            return pu3Var;
        }
        obj = objA;
        mc9Var = grdVar;
        mc9Var.setValue(obj);
        return jue.a;
    }
}
