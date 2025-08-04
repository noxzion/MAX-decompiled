package defpackage;

import android.net.Uri;

/* loaded from: classes2.dex */
public class o94 {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public o94(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
    }

    public mge a(tf3 tf3Var) {
        return null;
    }

    public final f03 b() {
        return (f03) this.b.getValue();
    }

    public mge c(tf3 tf3Var) {
        return tf3Var.n() == ((lqc) b()).s() ? new hge(whc.F) : (tf3Var.t() && tf3Var.v()) ? new hge(cic.K2) : (!tf3Var.t() || tf3Var.v()) ? new lge(((q2b) ((s2b) this.c.getValue()).a.getValue()).b(tf3Var)) : new hge(cic.p);
    }

    public boolean d(tf3 tf3Var) {
        return true;
    }

    public boolean e(tf3 tf3Var) {
        return true;
    }

    public ei8 f(tf3 tf3Var) {
        l2b l2bVarB = ((o2b) this.a.getValue()).b(tf3Var.n());
        String strQ = tf3Var.q(((lqc) b()).p(), fj0.c);
        boolean z = tf3Var.n() == ((lqc) b()).s();
        long jN = tf3Var.n();
        String strD = tf3Var.d();
        if (strD == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        return new ei8(jN, strD, ehe.b(tf3Var.g()), c(tf3Var), strQ != null ? Uri.parse(strQ) : null, tf3Var.m(), tf3Var.u(), z, false, d(tf3Var), e(tf3Var), l2bVarB.b, a(tf3Var));
    }
}
