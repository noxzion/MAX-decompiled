package defpackage;

import android.widget.PopupWindow;

/* loaded from: classes.dex */
public final /* synthetic */ class xz0 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ zz0 b;

    public /* synthetic */ xz0(zz0 zz0Var, int i) {
        this.a = i;
        this.b = zz0Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        switch (this.a) {
            case 0:
                this.b.U0 = null;
                break;
            case 1:
                zz0 zz0Var = this.b;
                l31 l31Var = zz0Var.T0;
                if (l31Var != null) {
                    boolean z = l31Var instanceof h31;
                    dgc dgcVar = zz0Var.M0;
                    if (!z) {
                        zz0.A(dgcVar, l31Var.a(), l31Var.getContentDescription());
                        break;
                    } else {
                        h31 h31Var = (h31) l31Var;
                        zz0.x(dgcVar, h31Var.c, h31Var.f);
                        break;
                    }
                }
                break;
            default:
                zz0.x(this.b.P0, phc.s0, new hge(ftb.call_more_accessibility));
                break;
        }
    }
}
