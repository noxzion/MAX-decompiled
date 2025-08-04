package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class x82 extends l5e implements i26 {
    public b92 X;
    public int Y;
    public final /* synthetic */ b92 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x82(b92 b92Var, Continuation continuation) {
        super(2, continuation);
        this.Z = b92Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((x82) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new x82(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        b92 b92Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            String str = b92.O0;
            b92Var = this.Z;
            udc udcVarE = b92Var.e();
            this.X = b92Var;
            this.Y = 1;
            obj = udcVarE.d(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jue.a;
            }
            b92Var = this.X;
            wx3.H(obj);
        }
        this.X = null;
        this.Y = 2;
        if (b92.j(b92Var, (List) obj, false, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
