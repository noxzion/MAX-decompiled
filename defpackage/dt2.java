package defpackage;

import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class dt2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ fu2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt2(fu2 fu2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = fu2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dt2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dt2(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        fu2 fu2Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = fu2.Z0;
            v72 v72Var = (v72) fu2Var.E0.getValue();
            this.X = 1;
            obj = ((b92) v72Var).d(fu2Var.c, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        ep5 ep5Var = (ep5) obj;
        Set set = ep5Var != null ? ep5Var.Y : null;
        fu2Var.O0.m(null, Boolean.valueOf(!(set == null || set.isEmpty())));
        return jue.a;
    }
}
