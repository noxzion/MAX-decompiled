package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zm7 extends l5e implements i26 {
    public tt0 X;
    public int Y;
    public final /* synthetic */ an7 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm7(an7 an7Var, Continuation continuation) {
        super(2, continuation);
        this.Z = an7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zm7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zm7(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        tt0 tt0Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        an7 an7Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            String str = an7Var.Z;
            StringBuilder sb = new StringBuilder("onSuccess: tasksIds=");
            List list = an7Var.X;
            sb.append(list);
            udd.q(str, sb.toString());
            in7 in7VarO = an7Var.o();
            this.Y = 1;
            zec zecVarB = in7VarO.b();
            Object objU = xs7.U(((n3a) zecVarB.a).b(), new sec(zecVarB, list, null), this);
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                tt0Var = this.X;
                wx3.H(obj);
                ((Number) obj).longValue();
                tt0Var.c(new wt(7));
                return jueVar;
            }
            wx3.H(obj);
        }
        if (an7Var.Y) {
            tt0 tt0VarL = an7Var.l();
            in7 in7VarO2 = an7Var.o();
            this.X = tt0VarL;
            this.Y = 2;
            zec zecVarB2 = in7VarO2.b();
            Object objU2 = xs7.U(((n3a) zecVarB2.a).b(), new rec(zecVarB2, null), this);
            if (objU2 == pu3Var) {
                return pu3Var;
            }
            obj = objU2;
            tt0Var = tt0VarL;
            ((Number) obj).longValue();
            tt0Var.c(new wt(7));
        }
        return jueVar;
    }
}
