package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a12 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ b12 Z;
    public final /* synthetic */ rj5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a12(b12 b12Var, rj5 rj5Var, Continuation continuation) {
        super(2, continuation);
        this.Z = b12Var;
        this.w0 = rj5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((a12) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        a12 a12Var = new a12(this.Z, this.w0, continuation);
        a12Var.Y = obj;
        return a12Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var = (ou3) this.Y;
            l7c l7cVar = new l7c();
            b12 b12Var = this.Z;
            pj5 pj5Var = b12Var.o;
            t02 t02Var = new t02(l7cVar, ou3Var, b12Var, this.w0, 1);
            this.X = 1;
            if (pj5Var.c(t02Var, this) == pu3Var) {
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
