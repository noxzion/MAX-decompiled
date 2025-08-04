package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class b72 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ n72 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b72(n72 n72Var, Continuation continuation) {
        super(2, continuation);
        this.Y = n72Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((b72) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new b72(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            n72 n72Var = this.Y;
            boolean z = n72Var.B && n72Var.C;
            luf lufVar = (luf) n72Var.u.getValue();
            long j = n72Var.n;
            lufVar.a(new f0d(j, z));
            if (z) {
                hcd hcdVar = n72Var.d;
                y8b y8bVar = new y8b(j);
                this.X = 1;
                if (hcdVar.a(y8bVar, this) == pu3Var) {
                    return pu3Var;
                }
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
