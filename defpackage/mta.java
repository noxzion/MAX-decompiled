package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public final class mta {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public mta(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
    }

    public final ira a(tf3 tf3Var, boolean z) {
        mge hgeVar;
        int i = ((o2b) this.c.getValue()).b(tf3Var.n()).a;
        boolean z2 = i == 10 || i == 20 || i == 40;
        t97 t97Var = this.a;
        String strQ = tf3Var.q(((lqc) ((f03) t97Var.getValue())).p(), fj0.c);
        if (tf3Var.t()) {
            hgeVar = new hge(cic.p);
        } else {
            CharSequence charSequenceB = ((q2b) this.b.getValue()).b(tf3Var);
            hgeVar = charSequenceB.length() == 0 ? new hge(h2a.G) : new lge(charSequenceB);
        }
        mge mgeVar = hgeVar;
        long jS = z ? ((lqc) ((f03) t97Var.getValue())).s() ^ tf3Var.n() : tf3Var.n();
        long jN = tf3Var.n();
        long jN2 = tf3Var.n();
        String strD = tf3Var.d();
        if (strD != null) {
            return new ira(jN, jN2, strD, mgeVar, strQ != null ? Uri.parse(strQ) : null, z2, tf3Var.u(), new zta(jS, yta.b), tf3Var.m(), true);
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }
}
