package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ny8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zz8 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny8(zz8 zz8Var, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ny8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ny8(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            zz8 zz8Var = this.Y;
            bv2 bv2Var = zz8Var.w0;
            long j = zz8Var.b.a;
            this.X = 1;
            obj = bv2Var.d(j, this);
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
            wx3.H(obj);
        }
        long j2 = ((i22) obj).o.a.b;
        String str = this.Y.F0;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, us8.i(j2, "Scrolling to last mention with id="), null);
        }
        zz8 zz8Var2 = this.Y;
        this.X = 2;
        if (zz8.r(zz8Var2, j2, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
