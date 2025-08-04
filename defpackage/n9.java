package defpackage;

import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class n9 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ o9 Z;
    public final /* synthetic */ Set w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(int i, o9 o9Var, Set set, Continuation continuation) {
        super(2, continuation);
        this.Y = i;
        this.Z = o9Var;
        this.w0 = set;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((n9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new n9(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        o9 o9Var = this.Z;
        if (i == 0) {
            wx3.H(obj);
            boolean z = this.Y == j8a.j;
            k77[] k77VarArr = o9.i;
            bv2 bv2Var = (bv2) o9Var.b.getValue();
            List listS0 = o23.s0(this.w0);
            this.X = 1;
            if (((aw2) bv2Var).e(o9Var.a, listS0, z, this) == pu3Var) {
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
            wx3.H(obj);
        }
        hcd hcdVar = o9Var.e;
        v03 v03Var = v03.b;
        this.X = 2;
        if (hcdVar.a(v03Var, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
