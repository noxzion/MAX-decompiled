package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class nz1 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ pz1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz1(pz1 pz1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = pz1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nz1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new nz1(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            dz1 dz1Var = this.Y.b;
            this.X = 1;
            if (dz1Var.c(this) == pu3Var) {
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
