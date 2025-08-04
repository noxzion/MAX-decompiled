package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class due extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ rj5 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public due(rj5 rj5Var, Continuation continuation) {
        super(2, continuation);
        this.Z = rj5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((due) n(obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        due dueVar = new due(this.Z, continuation);
        dueVar.Y = obj;
        return dueVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            Object obj2 = this.Y;
            this.X = 1;
            if (this.Z.a(obj2, this) == pu3Var) {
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
