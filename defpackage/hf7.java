package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class hf7 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ne7 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf7(ne7 ne7Var, Continuation continuation) {
        super(2, continuation);
        this.Z = ne7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hf7) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        hf7 hf7Var = new hf7(this.Z, continuation);
        hf7Var.Y = obj;
        return hf7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        rj5 rj5Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            rj5Var = (rj5) this.Y;
            this.Y = rj5Var;
            this.X = 1;
            if (ek8.q(300L, this) == pu3Var) {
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
            rj5Var = (rj5) this.Y;
            wx3.H(obj);
        }
        this.Y = null;
        this.X = 2;
        if (rj5Var.a(this.Z, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
