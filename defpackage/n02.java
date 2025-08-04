package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class n02 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ rj5 Z;
    public final /* synthetic */ p02 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n02(rj5 rj5Var, p02 p02Var, Continuation continuation) {
        super(2, continuation);
        this.Z = rj5Var;
        this.w0 = p02Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((n02) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        n02 n02Var = new n02(this.Z, this.w0, continuation);
        n02Var.Y = obj;
        return n02Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            n1c n1cVarL = this.w0.l((ou3) this.Y);
            this.X = 1;
            Object objW = a24.w(this.Z, n1cVarL, true, this);
            if (objW != pu3Var) {
                objW = jueVar;
            }
            if (objW == pu3Var) {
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
