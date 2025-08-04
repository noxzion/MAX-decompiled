package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q59 extends l5e implements i26 {
    public zc4 X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ long[] w0;
    public final /* synthetic */ r59 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q59(r59 r59Var, Continuation continuation, long[] jArr) {
        super(2, continuation);
        this.w0 = jArr;
        this.x0 = r59Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((q59) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        q59 q59Var = new q59(this.x0, continuation, this.w0);
        q59Var.Z = obj;
        return q59Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        zc4 zc4Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var2 = (ou3) this.Z;
            long[] jArr = this.w0;
            if (jArr.length != 0) {
                r59 r59Var = this.x0;
                if (r59Var.i() && n1g.A(ou3Var2)) {
                    zc4 zc4VarD = xs7.d(ou3Var2, null, new p59(r59Var, null, jArr), 3);
                    ArrayList arrayListX = cs.X(new yc4[]{zc4VarD, null});
                    this.Z = ou3Var2;
                    this.X = zc4VarD;
                    this.Y = 1;
                    if (lp.c(arrayListX, this) == pu3Var) {
                        return pu3Var;
                    }
                    ou3Var = ou3Var2;
                    zc4Var = zc4VarD;
                }
            }
            return null;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        zc4Var = this.X;
        ou3Var = (ou3) this.Z;
        wx3.H(obj);
        n1g.k(ou3Var);
        wj3 wj3Var = (wj3) zc4Var.m();
        if (wj3Var == null) {
            return null;
        }
        return new wia(wj3Var, null);
    }
}
