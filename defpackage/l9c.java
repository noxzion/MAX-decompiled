package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l9c extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ i26 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9c(i26 i26Var, Continuation continuation) {
        super(2, continuation);
        this.Z = i26Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((l9c) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        l9c l9cVar = new l9c(this.Z, continuation);
        l9cVar.Y = obj;
        return l9cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            this.X = 1;
            if (this.Z.invoke(ou3Var, this) == pu3Var) {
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
