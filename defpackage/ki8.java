package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ki8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ li8 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki8(li8 li8Var, Continuation continuation) {
        super(2, continuation);
        this.Y = li8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ki8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ki8(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.d;
            hi8 hi8Var = hi8.a;
            this.X = 1;
            if (hcdVar.a(hi8Var, this) == pu3Var) {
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
