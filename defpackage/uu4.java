package defpackage;

import java.util.List;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class uu4 extends nt4 implements nu4 {
    public final t97 a;
    public final t97 b;
    public tt4 c;
    public dv4 d;
    public boolean e;

    public uu4(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
    }

    @Override // defpackage.nu4
    public final boolean a(int i, CharSequence charSequence) {
        return j().a(i, charSequence);
    }

    @Override // defpackage.nu4
    public final List c(CharSequence charSequence) {
        return j().c(charSequence);
    }

    @Override // defpackage.nu4
    public final CharSequence e(CharSequence charSequence) {
        return j().e(charSequence);
    }

    @Override // defpackage.nu4
    public final List f(CharSequence charSequence) {
        return j().f(charSequence);
    }

    @Override // defpackage.nu4
    public final boolean g(CharSequence charSequence) {
        return j().g(charSequence);
    }

    @Override // defpackage.nt4
    public final void h(Throwable th) {
        pu4 pu4Var;
        t97 t97Var = this.b;
        if (t97Var == null || (pu4Var = (pu4) t97Var.getValue()) == null) {
            return;
        }
        ((r4a) ((g15) pu4Var.e.getValue())).c(new HandledException("Can't load emoji", th), true);
    }

    @Override // defpackage.nt4
    public final void i() {
        pu4 pu4Var;
        int i = 11;
        int i2 = 1;
        this.c = new tt4(pt4.a());
        this.e = true;
        t97 t97Var = this.b;
        if (t97Var == null || (pu4Var = (pu4) t97Var.getValue()) == null) {
            return;
        }
        ((nbe) ((mbe) pu4Var.d.getValue())).a().b(new oc4(i, pu4Var));
        mu4 mu4Var = (mu4) pu4Var.f.getValue();
        if (mu4Var.d == null) {
            udd.q("mu4", "invalidate: palette is null. Ignore");
        } else {
            udd.q("mu4", "invalidate");
            new au9(ms9.j(mu4Var.d), new lu4(mu4Var, 0), 1).v().m(((nbe) mu4Var.b).a()).k(new pn1(new lu4(mu4Var, i2), 2, new i74(i)));
        }
    }

    public final nu4 j() {
        tt4 tt4Var = this.c;
        if (tt4Var != null) {
            return tt4Var;
        }
        if (this.d == null) {
            this.d = new dv4();
        }
        return this.d;
    }
}
