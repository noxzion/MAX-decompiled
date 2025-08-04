package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ji2 extends l5e implements i26 {
    public pk X;
    public int Y;
    public final /* synthetic */ ki2 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji2(ki2 ki2Var, Continuation continuation) {
        super(2, continuation);
        this.Z = ki2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ji2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ji2(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pk pkVar;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            ki2 ki2Var = this.Z;
            pk pkVar2 = ki2Var.b;
            this.X = pkVar2;
            this.Y = 1;
            obj = ez3.D(ki2Var.a, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
            pkVar = pkVar2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pkVar = this.X;
            wx3.H(obj);
        }
        long jLongValue = ((Number) obj).longValue();
        gy9 gy9Var = (gy9) pkVar;
        gy9Var.getClass();
        gy9.v(gy9Var, new cp0(((j2b) gy9Var.z()).a.n(), jLongValue, 1));
        return jue.a;
    }
}
