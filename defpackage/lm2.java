package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class lm2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ nn2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm2(nn2 nn2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = nn2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((lm2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new lm2(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            nn2 nn2Var = this.Y;
            i22 i22Var = (i22) nn2Var.Z0.a.getValue();
            if (i22Var != null) {
                zod zodVar = (zod) nn2Var.D0.getValue();
                this.X = 1;
                if (zodVar.a(i22Var.a, this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
