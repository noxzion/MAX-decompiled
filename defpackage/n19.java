package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class n19 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ t97 Z;
    public final /* synthetic */ tf3 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n19(t97 t97Var, tf3 tf3Var, Continuation continuation) {
        super(2, continuation);
        this.Z = t97Var;
        this.w0 = tf3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((n19) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        n19 n19Var = new n19(this.Z, this.w0, continuation);
        n19Var.Y = obj;
        return n19Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Throwable th;
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ou3Var = (ou3) this.Y;
                try {
                    wx3.H(obj);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    udd.s(ou3Var.getClass().getName(), "fail to fetch self avatar", th);
                    return null;
                }
            }
            wx3.H(obj);
            ou3 ou3Var2 = (ou3) this.Y;
            t97 t97Var = this.Z;
            tf3 tf3Var = this.w0;
            try {
                h7a h7aVar = (h7a) t97Var.getValue();
                this.Y = ou3Var2;
                this.X = 1;
                obj = h7aVar.c(tf3Var, this);
                if (obj == pu3Var) {
                    return pu3Var;
                }
                return obj;
            } catch (Throwable th3) {
                th = th3;
                ou3Var = ou3Var2;
                udd.s(ou3Var.getClass().getName(), "fail to fetch self avatar", th);
                return null;
            }
        } catch (CancellationException e) {
            throw e;
        }
    }
}
