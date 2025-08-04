package defpackage;

import android.content.Context;
import android.net.Uri;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class rk3 extends l5e implements i26 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ wk3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk3(Object obj, Continuation continuation, wk3 wk3Var) {
        super(2, continuation);
        this.X = obj;
        this.Y = wk3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rk3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rk3(this.X, continuation, this.Y);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        CharSequence string;
        wx3.H(obj);
        tf3 tf3Var = (tf3) this.X;
        wk3 wk3Var = this.Y;
        l2b l2bVarB = ((o2b) wk3Var.e.getValue()).b(tf3Var.n());
        boolean zE = ((o2b) wk3Var.e.getValue()).e(tf3Var.n());
        String strP = tf3Var.p(fj0.b);
        if (tf3Var.k() != 0 || tf3Var.w()) {
            string = null;
        } else {
            boolean z = tf3Var.Y;
            Context context = wk3Var.c;
            string = z ? context.getString(whc.F) : (tf3Var.t() && tf3Var.v()) ? context.getString(cic.K2) : tf3Var.t() ? context.getString(cic.p) : ((q2b) wk3Var.f.getValue()).b(tf3Var);
        }
        long jN = tf3Var.n();
        String strD = tf3Var.d();
        if (strD != null) {
            return new lk3(jN, strD, ehe.b(tf3Var.g()), hr1.o(tf3Var.o()), string, null, strP != null ? Uri.parse(strP) : null, zE, tf3Var.u(), tf3Var.m(), tf3Var.Y, null, l2bVarB.b, tf3Var.t(), 14336);
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }
}
