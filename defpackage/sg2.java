package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class sg2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ah2 Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg2(ah2 ah2Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = ah2Var;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((sg2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new sg2(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        v2f v2fVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = ah2.h1;
            ah2 ah2Var = this.Y;
            k68 k68VarX = ah2Var.x();
            i68 i68Var = k68VarX instanceof i68 ? (i68) k68VarX : null;
            if (i68Var == null || (v2fVar = ((cg2) ah2Var.Z0.getValue()).b) == null) {
                return jueVar;
            }
            okc okcVar = (okc) ah2Var.G0.getValue();
            long jC = v2fVar.c();
            boolean zC0 = v2fVar.c0();
            this.X = 1;
            if (okcVar.a(i68Var.a, i68Var.X, this.Z, jC, zC0, this) == pu3Var) {
                return pu3Var;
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
