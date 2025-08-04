package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class nb3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ rb3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb3(rb3 rb3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = rb3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((nb3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new nb3(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        rb3 rb3Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            h70 h70Var = (h70) rb3Var.w0.getValue();
            this.X = 1;
            obj = h70Var.a(rb3Var.X, 2, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        g70 g70Var = (g70) obj;
        rb3Var.o = g70Var.c;
        long jQ = mt0.Q(g70Var.X, eq4.MILLISECONDS);
        int i2 = zp4.o;
        rb3Var.C0.m(null, new Long(zp4.i(jQ, eq4.SECONDS)));
        qod qodVar = rb3Var.H0;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        rb3Var.H0 = taf.n(rb3Var, null, null, new qb3(rb3Var, null), 3);
        eb6 eb6Var = (eb6) ((wkd) rb3Var.y0.getValue());
        eb6Var.g = rb3Var.c;
        eb6Var.b();
        return jue.a;
    }
}
