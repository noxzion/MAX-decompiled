package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d92 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ e92 Y;
    public final /* synthetic */ f92 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d92(e92 e92Var, f92 f92Var, Continuation continuation) {
        super(2, continuation);
        this.Y = e92Var;
        this.Z = f92Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((d92) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new d92(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            r59 r59VarQ = this.Y.q();
            int i2 = zp4.o;
            long jP = mt0.P(2, eq4.SECONDS);
            this.X = 1;
            if (r59VarQ.l(this.Z, jP, this) == pu3Var) {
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
