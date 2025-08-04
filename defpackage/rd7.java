package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rd7 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ td7 Y;
    public final /* synthetic */ qd7 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd7(td7 td7Var, qd7 qd7Var, Continuation continuation) {
        super(2, continuation);
        this.Y = td7Var;
        this.Z = qd7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rd7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rd7(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            hcd hcdVar = this.Y.a;
            qd7 qd7Var = this.Z;
            ld7 ld7Var = new ld7(qd7Var.a, qd7Var.b, new Long(qd7Var.c), qd7Var.o, qd7Var.X, qd7Var.Y, qd7Var.Z, qd7Var.w0);
            this.X = 1;
            if (hcdVar.a(ld7Var, this) == pu3Var) {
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
