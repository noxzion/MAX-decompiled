package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class nx2 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ km4 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx2(km4 km4Var, Continuation continuation) {
        super(2, continuation);
        this.Z = km4Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nx2) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nx2 nx2Var = new nx2(this.Z, continuation);
        nx2Var.Y = obj;
        return nx2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            rj5 rj5Var = (rj5) this.Y;
            bk9 bk9VarR = ((jg8) this.Z.Y).r();
            this.X = 1;
            if (rj5Var.a(bk9VarR, this) == pu3Var) {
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
