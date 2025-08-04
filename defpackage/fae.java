package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fae extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((fae) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        fae faeVar = new fae(2, continuation);
        faeVar.Y = obj;
        return faeVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            rj5 rj5Var = (rj5) this.Y;
            Object value = wce.d0.a.getValue();
            this.X = 1;
            if (rj5Var.a(value, this) == pu3Var) {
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
