package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class grf extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ i26 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public grf(i26 i26Var, Continuation continuation) {
        super(2, continuation);
        this.Z = i26Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((grf) n(obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        grf grfVar = new grf(this.Z, continuation);
        grfVar.Y = obj;
        return grfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            Object obj2 = this.Y;
            this.X = 1;
            if (this.Z.invoke(obj2, this) == pu3Var) {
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
