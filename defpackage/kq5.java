package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class kq5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ Set Y;
    public final /* synthetic */ rq5 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq5(rq5 rq5Var, Set set, Continuation continuation) {
        super(2, continuation);
        this.Y = set;
        this.Z = rq5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((kq5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new kq5(this.Z, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Set set;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            if (this.Y.isEmpty() && (!((Collection) this.Z.C0.get()).isEmpty())) {
                rq5 rq5Var = this.Z;
                ep5 ep5Var = rq5Var.E0;
                if (ep5Var != null && (set = ep5Var.z0) != null) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        rq5Var.s(((Number) it.next()).longValue());
                    }
                }
                rq5Var.C0.updateAndGet(new pb2(2));
            } else if (!this.Y.isEmpty()) {
                rq5 rq5Var2 = this.Z;
                Set set2 = this.Y;
                this.X = 1;
                if (rq5.q(rq5Var2, set2, this) == pu3Var) {
                    return pu3Var;
                }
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
        rq5 rq5Var3 = this.Z;
        this.X = 2;
        if (rq5.r(rq5Var3, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
