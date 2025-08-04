package defpackage;

import android.content.Context;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes2.dex */
public final class o1b {
    public final w6a a;
    public final di3 b;
    public final g2b c;
    public final vo8 d;
    public final rj e;
    public i22 f;
    public CharSequence g;
    public CharSequence h;
    public CharSequence i;
    public CharSequence j;
    public String k;
    public String l;
    public String m;
    public l04 n;
    public boolean o;
    public boolean p;
    public boolean q;

    public o1b(w6a w6aVar, di3 di3Var, g2b g2bVar, vo8 vo8Var, i22 i22Var, rj rjVar) {
        this.a = w6aVar;
        this.b = di3Var;
        this.c = g2bVar;
        this.d = vo8Var;
        this.e = rjVar;
        if (i22Var != null) {
            h(i22Var);
            return;
        }
        d();
        f();
        e();
        c(w6aVar.g());
    }

    public final String a(i22 i22Var, vo8 vo8Var) {
        boolean z = ((j2b) this.c).c.g.getBoolean("audio.transcription.enabled", true);
        boolean zM = vo8Var.m();
        String str = vo8Var.w0;
        if (!zM) {
            return str;
        }
        if (!vo8Var.B() && !r1g.p(str)) {
            return str;
        }
        w6a w6aVar = this.a;
        if (i22Var == null || i22Var.G() || i22Var.J() || i22Var.N()) {
            return w6aVar.e.f(w6aVar.a, w6aVar, vo8Var, false, false, false, z, w6aVar.c.s(), true);
        }
        String strF = w6aVar.e.f(w6aVar.a, w6aVar, vo8Var, false, false, false, z, w6aVar.c.s(), true);
        w6aVar.e.f(w6aVar.a, w6aVar, vo8Var, false, false, false, z, w6aVar.c.s(), true);
        return strF;
    }

    public final CharSequence b(i22 i22Var) {
        this.f = i22Var;
        w6a w6aVar = this.a;
        i(i22Var, w6aVar.f(), w6aVar.e());
        return this.i;
    }

    public final void c(int i) {
        tf3 tf3VarI = this.b.i(this.d.Y, true);
        if (this.h == null) {
            this.h = this.a.j.b(i, tf3VarI.d());
        }
    }

    public final void d() {
        if (this.n == null) {
            vo8 vo8Var = this.d;
            this.n = l04.g(vo8Var.n() ? vo8Var.X0.a : vo8Var.k(), TimeZone.getDefault());
        }
    }

    public final void e() {
        String strW;
        if (this.l == null) {
            d();
            l04 l04Var = this.n;
            w6a w6aVar = this.a;
            Locale localeU = w6aVar.c.u();
            l04 l04VarG = l04.g(System.currentTimeMillis(), TimeZone.getDefault());
            boolean zC = xs7.C(l04VarG, l04Var);
            Context context = w6aVar.a;
            if (zC) {
                strW = context.getString(avb.tt_dates_today);
            } else {
                l04Var.f();
                Integer num = l04Var.c;
                l04Var.f();
                l04 l04VarL = new l04(l04Var.a, l04Var.b, num, 0, 0, 0, 0).l(1);
                l04VarG.f();
                Integer num2 = l04VarG.c;
                l04VarG.f();
                if (l04VarL.equals(new l04(l04VarG.a, l04VarG.b, num2, 0, 0, 0, 0))) {
                    strW = context.getString(avb.tt_dates_yesterday);
                } else {
                    long jH = l04Var.h(TimeZone.getDefault());
                    strW = l04VarG.a.equals(l04Var.a) ? xs7.w(localeU, jH, false) : xs7.w(localeU, jH, true);
                }
            }
            this.l = strW;
        }
    }

    public final void f() {
        if (this.k == null) {
            vo8 vo8Var = this.d;
            long jK = vo8Var.n() ? vo8Var.X0.a : vo8Var.k();
            w6a w6aVar = this.a;
            this.k = xs7.p(w6aVar.a, jK, w6aVar.c.u());
        }
    }

    public final void g(i22 i22Var) {
        boolean z;
        if (this.p) {
            return;
        }
        vo8 vo8Var = this.d;
        boolean zV = vo8Var.v();
        g2b g2bVar = this.c;
        if (!zV) {
            z = true;
        } else if (zV) {
            ((j2b) g2bVar).a.getClass();
            z = true;
        } else {
            z = false;
        }
        if (!r1g.p(this.g) && z) {
            this.g = mt0.F(this.a.a(this.g, i22Var != null && (i22Var.H() || i22Var.N()), i22Var != null && i22Var.k0(), !zV, vo8Var.V0, vo8Var.Y != ((j2b) g2bVar).a.s()));
        }
        this.p = true;
    }

    public final void h(i22 i22Var) {
        this.f = i22Var;
        w6a w6aVar = this.a;
        i(i22Var, w6aVar.f(), w6aVar.e());
        g(i22Var);
        d();
        f();
        e();
        c(w6aVar.g());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(defpackage.i22 r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o1b.i(i22, int, int):void");
    }
}
