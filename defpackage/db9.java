package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class db9 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ nb9 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db9(nb9 nb9Var, Continuation continuation) {
        super(2, continuation);
        this.Y = nb9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((db9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new db9(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            long j = nb9.J;
            this.X = 1;
            if (ek8.r(j, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        int i2 = nb9.K;
        this.Y.k(false);
        return jue.a;
    }
}
