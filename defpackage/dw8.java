package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dw8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ew8 Y;
    public final /* synthetic */ qp8 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw8(ew8 ew8Var, qp8 qp8Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ew8Var;
        this.Z = qp8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dw8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dw8(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.c;
            this.X = 1;
            if (hcdVar.a(this.Z, this) == pu3Var) {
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
