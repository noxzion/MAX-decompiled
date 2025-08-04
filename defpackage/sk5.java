package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sk5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ pj5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk5(long j, pj5 pj5Var, Continuation continuation) {
        super(2, continuation);
        this.Z = j;
        this.w0 = pj5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sk5) n((d5b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        sk5 sk5Var = new sk5(this.Z, this.w0, continuation);
        sk5Var.Y = obj;
        return sk5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            d5b d5bVar = (d5b) this.Y;
            rk5 rk5Var = new rk5(this.Z, this.w0, d5bVar, null);
            this.X = 1;
            if (n1g.f(rk5Var, this) == pu3Var) {
                return pu3Var;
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
