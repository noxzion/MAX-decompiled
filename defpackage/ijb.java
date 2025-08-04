package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class ijb {
    public final t97 a;

    public /* synthetic */ ijb(t97 t97Var) {
        this.a = t97Var;
    }

    public f03 a() {
        return (f03) this.a.getValue();
    }

    public void b(boolean z) {
        udd.q("SavedBackgroundThemeMigration", "Start theme background migration for theme: isDark=" + z + ".");
        String strM = js.m(a(), z);
        List list = z ? ud0.c : ud0.b;
        i03 i03Var = (i03) a();
        if (z ? i03Var.g.getBoolean("app.chat.background.was.set.as.solid.color.dark", false) : i03Var.g.getBoolean("app.chat.background.was.set.as.solid.color.light", false)) {
            js.C(null, z, a());
        } else if (strM == null || !list.contains(strM)) {
            js.C((String) o23.X(list), z, a());
        } else {
            js.C(strM, z, a());
        }
    }

    public ijb(t97 t97Var, t97 t97Var2) {
        this.a = t97Var2;
        new r7e(new u5b(2, this));
    }

    public ijb() {
        this.a = tad.a.getAccessor().d(u98.class);
    }
}
