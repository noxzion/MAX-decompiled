package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.Collections;

/* loaded from: classes.dex */
public final class bw2 {
    public final Context a;
    public final o2b b;
    public final q2b c;

    public bw2(Context context, o2b o2bVar, q2b q2bVar) {
        this.a = context;
        this.b = o2bVar;
        this.c = q2bVar;
    }

    public final lk3 a(tf3 tf3Var) {
        CharSequence string;
        int i = this.b.b(tf3Var.n()).a;
        boolean z = i == 10 || i == 20 || i == 40;
        String strP = tf3Var.p(fj0.b);
        if (tf3Var.k() != 0 || tf3Var.w()) {
            string = null;
        } else {
            boolean z2 = tf3Var.Y;
            Context context = this.a;
            string = z2 ? context.getString(whc.F) : (tf3Var.t() && tf3Var.v()) ? context.getString(cic.K2) : tf3Var.t() ? context.getString(cic.p) : this.c.b(tf3Var);
        }
        long jN = tf3Var.n();
        String strD = tf3Var.d();
        if (strD == null) {
            strD = "";
        }
        return new lk3(jN, strD, ehe.b(tf3Var.g()), Collections.singletonList(Long.valueOf(tf3Var.o())), string, null, strP != null ? Uri.parse(strP) : null, z, tf3Var.u(), tf3Var.m(), false, null, 0, tf3Var.t(), 27648);
    }

    public final t1c b(tf3 tf3Var) {
        int i = this.b.b(tf3Var.n()).a;
        return new t1c(tf3Var.n(), tf3Var.e(), tf3Var.p(fj0.c), tf3Var.m(), i == 10 || i == 20 || i == 40, tf3Var.u(), false, 192);
    }
}
