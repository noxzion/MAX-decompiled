package defpackage;

import android.os.PowerManager;

/* loaded from: classes.dex */
public final class t40 implements lib {
    public final /* synthetic */ v40 a;

    public t40(v40 v40Var) {
        this.a = v40Var;
    }

    @Override // defpackage.lib
    public final void a() {
        v40 v40Var = this.a;
        if (v40.b(v40Var)) {
            return;
        }
        va9 va9Var = v40Var.a;
        nb9 nb9Var = (nb9) va9Var;
        nb9Var.getClass();
        k20 k20Var = new k20(1, 0, 2, 1, 0);
        r38 r38Var = nb9Var.m;
        if (r38Var != null) {
            r38Var.m0(k20Var, false);
        }
        mib mibVar = v40Var.b;
        mibVar.getClass();
        try {
            PowerManager.WakeLock wakeLock = mibVar.f;
            if (wakeLock != null) {
                wakeLock.acquire();
            }
        } catch (Exception e) {
            udd.u("ProximityHelperTag", e, e.getMessage(), new Object[0]);
        }
        long jLongValue = ((Number) ((nb9) va9Var).t.a.getValue()).longValue() - 1000;
        nb9 nb9Var2 = (nb9) va9Var;
        nb9Var2.getClass();
        xs7.E(nb9Var2.h, null, null, new jb9(jLongValue, nb9Var2, null), 3);
    }

    @Override // defpackage.lib
    public final void b() {
        v40 v40Var = this.a;
        if (v40.b(v40Var)) {
            return;
        }
        va9 va9Var = v40Var.a;
        nb9 nb9Var = (nb9) va9Var;
        nb9Var.getClass();
        k20 k20Var = new k20(1, 0, 1, 1, 0);
        r38 r38Var = nb9Var.m;
        if (r38Var != null) {
            r38Var.m0(k20Var, false);
        }
        v40Var.b.c();
        ((nb9) va9Var).q();
    }
}
