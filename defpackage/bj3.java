package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class bj3 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ hj3 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj3(ik5 ik5Var, Continuation continuation, hj3 hj3Var) {
        super(2, continuation);
        this.Z = ik5Var;
        this.w0 = hj3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bj3) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        bj3 bj3Var = new bj3((ik5) this.Z, continuation, this.w0);
        bj3Var.Y = obj;
        return bj3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            h42 h42Var = new h42((rj5) this.Y, this.w0, 4);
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
