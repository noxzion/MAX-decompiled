package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class g66 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ m66 Y;
    public final /* synthetic */ Set Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g66(m66 m66Var, Set set, Continuation continuation) {
        super(2, continuation);
        this.Y = m66Var;
        this.Z = set;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((g66) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new g66(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        m66 m66Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            ik5 ik5Var = new ik5(m66Var.A0, 4);
            this.X = 1;
            if (ez3.D(ik5Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        this.X = 2;
        Object objU = xs7.U(((n3a) m66Var.s()).e(), new s56(m66Var, this.Z, null), this);
        if (objU != pu3Var) {
            objU = jueVar;
        }
        return objU == pu3Var ? pu3Var : jueVar;
    }
}
