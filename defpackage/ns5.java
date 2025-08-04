package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ns5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ os5 Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns5(os5 os5Var, String str, int i, Continuation continuation) {
        super(2, continuation);
        this.Y = os5Var;
        this.Z = str;
        this.w0 = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ns5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ns5(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            v72 v72Var = this.Y.b;
            this.X = 1;
            b92 b92Var = (b92) v72Var;
            b92Var.getClass();
            Object objU = xs7.U(b92Var.Y, new m82(b92Var, this.Z, this.w0, null), this);
            if (objU != pu3Var) {
                objU = jueVar;
            }
            if (objU == pu3Var) {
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
