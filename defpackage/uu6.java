package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class uu6 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ bv6 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu6(bv6 bv6Var, Continuation continuation) {
        super(2, continuation);
        this.Y = bv6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((uu6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new uu6(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            String str = bv6.I0;
            bv6 bv6Var = this.Y;
            bv6Var.getClass();
            Object objF = n1g.f(new nu6(bv6Var, null), this);
            if (objF != pu3Var) {
                objF = jueVar;
            }
            if (objF == pu3Var) {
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
