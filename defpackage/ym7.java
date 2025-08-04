package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ym7 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ an7 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym7(an7 an7Var, Continuation continuation) {
        super(2, continuation);
        this.Y = an7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ym7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ym7(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            an7 an7Var = this.Y;
            String str = an7Var.Z;
            StringBuilder sb = new StringBuilder("onFail: tasksIds=");
            List list = an7Var.X;
            sb.append(list);
            udd.q(str, sb.toString());
            in7 in7VarO = an7Var.o();
            this.X = 1;
            zec zecVarB = in7VarO.b();
            Object objU = xs7.U(((n3a) zecVarB.a).b(), new yec(zecVarB, list, 1, null), this);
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
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
