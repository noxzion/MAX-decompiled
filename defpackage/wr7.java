package defpackage;

import androidx.work.WorkRequest;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wr7 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ xr7 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr7(xr7 xr7Var, Continuation continuation) {
        super(2, continuation);
        this.Z = xr7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((wr7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wr7 wr7Var = new wr7(this.Z, continuation);
        wr7Var.Y = obj;
        return wr7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            ou3Var = (ou3) this.Y;
            this.Y = ou3Var;
            this.X = 1;
            if (ek8.q(WorkRequest.MIN_BACKOFF_MILLIS, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ou3Var = (ou3) this.Y;
            wx3.H(obj);
        }
        if (!n1g.A(ou3Var)) {
            return jueVar;
        }
        xr7 xr7Var = this.Z;
        zr7 zr7VarC = ((n3a) xr7Var.a).c();
        vr7 vr7Var = new vr7(xr7Var, null);
        this.Y = null;
        this.X = 2;
        return xs7.U(zr7VarC, vr7Var, this) == pu3Var ? pu3Var : jueVar;
    }
}
