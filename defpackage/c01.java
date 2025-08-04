package defpackage;

import android.view.View;
import one.me.calls.ui.ui.call.panels.CallBottomPanelWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class c01 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ f01 b;

    public /* synthetic */ c01(f01 f01Var, int i) {
        this.a = i;
        this.b = f01Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        Object value;
        jue jueVar = jue.a;
        f01 f01Var = this.b;
        switch (this.a) {
            case 0:
                View viewT = ek8.t(f01Var, uob.call_bottom_control_container);
                if (viewT != null) {
                    break;
                }
                break;
            case 1:
                f01Var.V0 = null;
                break;
            default:
                f01Var.W0 = null;
                e01 e01Var = f01Var.R0;
                if (e01Var != null) {
                    k77[] k77VarArr = CallBottomPanelWidget.w0;
                    grd grdVar = ((CallBottomPanelWidget) ((lv1) e01Var).b).m0().r().n;
                    do {
                        value = grdVar.getValue();
                    } while (!grdVar.b(value, lm1.a((lm1) value, null, null, null, null, true, null, 95)));
                }
                break;
        }
        return jueVar;
    }
}
