package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class nm5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ z63 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm5(pj5 pj5Var, a73 a73Var, Continuation continuation) {
        super(2, continuation);
        this.Z = pj5Var;
        this.w0 = a73Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nm5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        nm5 nm5Var = new nm5(this.Z, (a73) this.w0, continuation);
        nm5Var.Y = obj;
        return nm5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        z63 z63Var = this.w0;
        try {
            if (i == 0) {
                wx3.H(obj);
                ou3 ou3Var = (ou3) this.Y;
                l7c l7cVar = new l7c();
                pj5 pj5Var = this.Z;
                a40 a40Var = new a40(l7cVar, ou3Var, z63Var, 6);
                this.X = 1;
                if (pj5Var.c(a40Var, this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
            return jue.a;
        } catch (Throwable th) {
            a73 a73Var = (a73) z63Var;
            a73Var.getClass();
            a73Var.makeCompleting$kotlinx_coroutines_core(new r73(th, false));
            throw th;
        }
    }
}
