package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ru6 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ bv6 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru6(bv6 bv6Var, Continuation continuation) {
        super(2, continuation);
        this.Y = bv6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ru6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ru6(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            bv6 bv6Var = this.Y;
            bv6Var.z0.setValue(null);
            udd.q(bv6.I0, "cancel prefetchJob");
            g37 g37Var = bv6Var.C0;
            if (g37Var != null) {
                g37Var.cancel(null);
            }
            bv6Var.C0 = null;
            bv6Var.f();
            g37 g37Var2 = bv6Var.C0;
            if (g37Var2 != null) {
                this.X = 1;
                if (g37Var2.join(this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
