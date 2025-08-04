package defpackage;

import android.graphics.Point;
import one.me.calls.ui.ui.call.CallScreen;

/* loaded from: classes.dex */
public final class hk1 implements dd1 {
    public final /* synthetic */ ik1 a;

    public hk1(ik1 ik1Var) {
        this.a = ik1Var;
    }

    @Override // defpackage.pm1
    public final void G(le1 le1Var) {
        Object value;
        gk1 gk1Var = this.a.c1;
        if (gk1Var != null) {
            smc smcVar = CallScreen.T0;
            grd grdVar = ((yg1) gk1Var).a.z0().c.n;
            do {
                value = grdVar.getValue();
            } while (!grdVar.b(value, lm1.a((lm1) value, null, null, le1Var, null, false, null, 123)));
        }
    }

    @Override // defpackage.pm1
    public final void P() {
        gk1 gk1Var = this.a.c1;
        if (gk1Var != null) {
            smc smcVar = CallScreen.T0;
            ((yg1) gk1Var).a.z0().Z.c();
        }
    }

    @Override // defpackage.pm1
    public final void S(le1 le1Var) {
        gk1 gk1Var = this.a.c1;
        if (gk1Var != null) {
            smc smcVar = CallScreen.T0;
            ((yg1) gk1Var).a.z0().v(le1Var);
        }
    }

    @Override // defpackage.pm1
    public final void v(le1 le1Var, Point point) {
        gk1 gk1Var = this.a.c1;
        if (gk1Var != null) {
            smc smcVar = CallScreen.T0;
            ((yg1) gk1Var).a.z0().x(le1Var, point);
        }
    }

    @Override // defpackage.pm1
    public final void y(le1 le1Var) {
        gk1 gk1Var = this.a.c1;
        if (gk1Var != null) {
            smc smcVar = CallScreen.T0;
            yl1 yl1Var = ((yg1) gk1Var).a.z0().Z;
            yl1Var.getClass();
            if (le1Var.equals(le1.c)) {
                return;
            }
            po1 po1Var = yl1Var.b;
            if (((zw3) po1Var.b().getValue()).h) {
                po1Var.h(le1Var, false);
            }
        }
    }
}
