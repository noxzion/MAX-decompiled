package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class lt5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ qt5 Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt5(qt5 qt5Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Y = qt5Var;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((lt5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new lt5(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            v72 v72Var = (v72) this.Y.Z.getValue();
            this.X = 1;
            if (((b92) v72Var).c(this.Z, this) == pu3Var) {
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
