package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xk8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ cl8 Y;
    public final /* synthetic */ i22 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk8(cl8 cl8Var, i22 i22Var, Continuation continuation) {
        super(2, continuation);
        this.Y = cl8Var;
        this.Z = i22Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xk8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xk8(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            cl8 cl8Var = this.Y;
            l86 l86Var = (l86) cl8Var.B0.getValue();
            long j = this.Z.b.a;
            Integer num = new Integer(((Number) cl8Var.M0.getValue()).intValue());
            this.X = 1;
            obj = l86Var.a(j, cl8Var.o, null, null, num, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
