package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class b86 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ g86 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b86(Object obj, Continuation continuation, g86 g86Var) {
        super(2, continuation);
        this.Y = obj;
        this.Z = g86Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((b86) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new b86(this.Y, continuation, this.Z);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            long jLongValue = ((Number) this.Y).longValue();
            sk7 sk7Var = (sk7) this.Z.c.getValue();
            sk7Var.getClass();
            mv9 mv9VarB = sk7.b(sk7Var, jLongValue, false, 26);
            this.X = 1;
            obj = e07.d(mv9VarB, this);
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
