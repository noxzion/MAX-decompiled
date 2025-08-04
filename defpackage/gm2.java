package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class gm2 extends l5e implements i26 {
    public oz2 X;
    public int Y;
    public final /* synthetic */ nn2 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm2(nn2 nn2Var, Continuation continuation) {
        super(2, continuation);
        this.Z = nn2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((gm2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new gm2(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        oz2 oz2Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            nn2 nn2Var = this.Z;
            oz2Var = nn2Var.Z;
            this.X = oz2Var;
            this.Y = 1;
            obj = nn2Var.y(this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jue.a;
            }
            oz2Var = this.X;
            wx3.H(obj);
        }
        long jLongValue = ((Number) obj).longValue();
        this.X = null;
        this.Y = 2;
        if (oz2Var.i(jLongValue, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
