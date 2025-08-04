package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d72 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ n72 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d72(n72 n72Var, Continuation continuation) {
        super(2, continuation);
        this.Y = n72Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((d72) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new d72(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = n72.E;
            n72 n72Var = this.Y;
            ((aw2) ((bv2) n72Var.r.getValue())).l().Q(n72Var.n);
            hcd hcdVar = n72Var.d;
            z8b z8bVar = z8b.b;
            this.X = 1;
            if (hcdVar.a(z8bVar, this) == pu3Var) {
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
