package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vo1 extends l5e implements i26 {
    public ep1 X;
    public int Y;
    public final /* synthetic */ ep1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo1(ep1 ep1Var, Continuation continuation) {
        super(2, continuation);
        this.Z = ep1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vo1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vo1(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ep1 ep1Var;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = ep1.K;
            ep1 ep1Var2 = this.Z;
            zi1 zi1Var = new zi1(((oka) ep1Var2.t()).A0, 2);
            this.X = ep1Var2;
            this.Y = 1;
            Object objF = ez3.F(zi1Var, this);
            if (objF == pu3Var) {
                return pu3Var;
            }
            obj = objF;
            ep1Var = ep1Var2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ep1Var = this.X;
            wx3.H(obj);
        }
        ep1Var.F = obj != null;
        return jue.a;
    }
}
