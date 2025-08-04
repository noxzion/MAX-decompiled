package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k72 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ n72 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k72(ik5 ik5Var, Continuation continuation, n72 n72Var) {
        super(2, continuation);
        this.Z = ik5Var;
        this.w0 = n72Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((k72) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        k72 k72Var = new k72((ik5) this.Z, continuation, this.w0);
        k72Var.Y = obj;
        return k72Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            h42 h42Var = new h42((rj5) this.Y, this.w0, 1);
            this.X = 1;
            if (this.Z.c(h42Var, this) == pu3Var) {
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
