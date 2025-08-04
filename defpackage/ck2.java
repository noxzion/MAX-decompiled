package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ck2 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ ou3 w0;
    public final /* synthetic */ dk2 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck2(ik5 ik5Var, Continuation continuation, ou3 ou3Var, dk2 dk2Var) {
        super(2, continuation);
        this.Z = ik5Var;
        this.w0 = ou3Var;
        this.x0 = dk2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ck2) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ck2 ck2Var = new ck2((ik5) this.Z, continuation, this.w0, this.x0);
        ck2Var.Y = obj;
        return ck2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            bk2 bk2Var = new bk2((rj5) this.Y, this.w0, this.x0);
            this.X = 1;
            if (this.Z.c(bk2Var, this) == pu3Var) {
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
