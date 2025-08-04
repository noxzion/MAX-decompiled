package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zm5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ s16 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm5(kqc kqcVar, Continuation continuation) {
        super(2, continuation);
        this.Z = kqcVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zm5) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zm5 zm5Var = new zm5((kqc) this.Z, continuation);
        zm5Var.Y = obj;
        return zm5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            rj5 rj5Var = (rj5) this.Y;
            Object objInvoke = this.Z.invoke();
            this.X = 1;
            if (rj5Var.a(objInvoke, this) == pu3Var) {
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
