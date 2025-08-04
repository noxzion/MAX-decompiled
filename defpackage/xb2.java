package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xb2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zb2 Y;
    public final /* synthetic */ bm9 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb2(zb2 zb2Var, bm9 bm9Var, Continuation continuation) {
        super(2, continuation);
        this.Y = zb2Var;
        this.Z = bm9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((xb2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new xb2(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            pk pkVar = (pk) this.Y.Z.getValue();
            this.X = 1;
            obj = ((gy9) pkVar).K(this.Z, this);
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
