package defpackage;

import android.content.SharedPreferences;
import java.util.List;

/* loaded from: classes.dex */
public final class ezc implements pf4, SharedPreferences.OnSharedPreferenceChangeListener {
    public final f03 a;
    public final t97 b;
    public final long c = System.nanoTime();
    public final long d = System.nanoTime();
    public final grd e;
    public final t0c f;

    /* JADX WARN: Multi-variable type inference failed */
    public ezc(t97 t97Var, f03 f03Var) {
        this.a = f03Var;
        this.b = t97Var;
        grd grdVarA = hrd.a(e());
        this.e = grdVarA;
        this.f = new t0c(grdVarA);
        f3 f3Var = f03Var instanceof f3 ? (f3) f03Var : null;
        if (f3Var != null) {
            f3Var.g.registerOnSharedPreferenceChangeListener(this);
        }
    }

    @Override // defpackage.pf4
    public final void b() {
        Object obj = this.a;
        f3 f3Var = obj instanceof f3 ? (f3) obj : null;
        if (f3Var != null) {
            f3Var.g.unregisterOnSharedPreferenceChangeListener(this);
        }
    }

    @Override // defpackage.pf4
    public final zqd c() {
        return this.f;
    }

    @Override // defpackage.pf4
    public final void d(z14 z14Var) {
        long j = z14Var.a;
        long j2 = this.c;
        t97 t97Var = this.b;
        if (j == j2) {
            d34 d34Var = (d34) t97Var.getValue();
            gf4.b.getClass();
            d34Var.b(k34.a(gf4.h.a), null);
        } else if (j == this.d) {
            d34 d34Var2 = (d34) t97Var.getValue();
            gf4.b.getClass();
            d34Var2.b(k34.a(gf4.i.a), null);
        }
    }

    public final List e() {
        i03 i03Var = (i03) this.a;
        String strB = i03Var.B();
        if (strB == null) {
            strB = "";
        }
        z14 z14Var = new z14(this.c, new lge(strB), 0, new lge("Адрес сервера"), null, 20);
        String strC = i03Var.C();
        return p23.B(z14Var, new z14(this.d, new lge(strC != null ? strC : ""), 0, new lge("Порт сервера"), null, 20));
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        this.e.m(null, e());
    }
}
