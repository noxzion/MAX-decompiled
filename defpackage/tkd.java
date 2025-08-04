package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class tkd extends l5e implements i26 {
    public int X;
    public final /* synthetic */ i26 Y;
    public final /* synthetic */ hx6 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tkd(i26 i26Var, hx6 hx6Var, Continuation continuation) {
        super(2, continuation);
        this.Y = i26Var;
        this.Z = hx6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((tkd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new tkd(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            this.X = 1;
            if (this.Y.invoke(this.Z, this) == pu3Var) {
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
