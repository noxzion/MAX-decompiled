package defpackage;

import android.view.View;
import one.me.calls.ui.ui.call.CallScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class xj1 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ zj1 b;

    public /* synthetic */ xj1(zj1 zj1Var, int i) {
        this.a = i;
        this.b = zj1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zj1 zj1Var = this.b;
        switch (this.a) {
            case 0:
                yj1 yj1Var = zj1Var.Q0;
                if (yj1Var != null) {
                    le1 le1Var = zj1Var.V0;
                    smc smcVar = CallScreen.T0;
                    yl1 yl1Var = ((CallScreen) ((e3) yj1Var).a).z0().Z;
                    yl1Var.getClass();
                    if (!le1Var.equals(le1.c)) {
                        po1 po1Var = yl1Var.b;
                        if (((zw3) po1Var.b().getValue()).h) {
                            po1Var.h(le1Var, false);
                            break;
                        }
                    }
                }
                break;
            default:
                yj1 yj1Var2 = zj1Var.Q0;
                if (yj1Var2 != null) {
                    smc smcVar2 = CallScreen.T0;
                    ((CallScreen) ((e3) yj1Var2).a).z0().Z.c();
                    break;
                }
                break;
        }
    }
}
