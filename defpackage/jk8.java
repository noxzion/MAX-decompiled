package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jk8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ pk8 Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk8(pk8 pk8Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = pk8Var;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((jk8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jk8(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            pk8 pk8Var = this.Y;
            v11 v11Var = new v11(new ik5(pk8Var.i, 25), pk8Var.h, new od1(pk8Var, this.Z, (Continuation) null, 4), 4);
            gk8 gk8Var = new gk8(pk8Var, null);
            this.X = 1;
            if (ez3.q(v11Var, gk8Var, this) == pu3Var) {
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
