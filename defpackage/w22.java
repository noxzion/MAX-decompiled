package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w22 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ y22 Z;
    public final /* synthetic */ i22 w0;
    public final /* synthetic */ List x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w22(Object obj, Continuation continuation, y22 y22Var, i22 i22Var, List list) {
        super(2, continuation);
        this.Y = obj;
        this.Z = y22Var;
        this.w0 = i22Var;
        this.x0 = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((w22) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new w22(this.Y, continuation, this.Z, this.w0, this.x0);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            long jLongValue = ((Number) this.Y).longValue();
            y22 y22Var = this.Z;
            de4 de4Var = (de4) y22Var.Y.getValue();
            long j = y22Var.b;
            i22 i22Var = this.w0;
            long j2 = i22Var.b.a;
            int iD = i22Var.d(jLongValue);
            this.X = 1;
            ((gy9) ((pk) de4Var.a.getValue())).J(j, j2, this.x0, true, iD);
            if (jueVar == pu3Var) {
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
