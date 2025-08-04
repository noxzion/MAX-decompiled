package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o8b extends l5e implements i26 {
    public int X;
    public final /* synthetic */ p8b Y;
    public final /* synthetic */ op2 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8b(p8b p8bVar, op2 op2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = p8bVar;
        this.Z = op2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((o8b) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new o8b(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.a;
            f8b f8bVar = new f8b(this.Z.a);
            this.X = 1;
            if (hcdVar.a(f8bVar, this) == pu3Var) {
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
