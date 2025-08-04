package defpackage;

import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class ntc {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e = ez3.O(3, new vfc(7));

    public ntc(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
    }

    public final w6a a() {
        return (w6a) this.a.getValue();
    }

    public final void b(lg7 lg7Var, tf3 tf3Var, i22 i22Var) {
        icb icbVar;
        vqc vqcVar = (vqc) ((xzc) this.d.getValue());
        vqcVar.getClass();
        if (vqcVar.m(PmsKey.f25debugprofileinfo, false) || ((i03) ((f03) this.c.getValue())).g.getBoolean("app.debug.profile.info.enabled", false)) {
            if (tf3Var == null) {
                tf3Var = i22Var != null ? i22Var.k() : null;
            }
            if (tf3Var != null) {
                icbVar = new icb(tf3Var.n());
            } else if (i22Var == null) {
                return;
            } else {
                icbVar = new icb(i22Var.b.a);
            }
            lg7Var.add(icbVar);
        }
    }
}
