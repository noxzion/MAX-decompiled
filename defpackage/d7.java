package defpackage;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* loaded from: classes.dex */
public final class d7 extends sw5 {
    public final /* synthetic */ int y0 = 0;
    public final /* synthetic */ View z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.z0 = actionMenuItemView;
    }

    @Override // defpackage.sw5
    public final ped b() {
        f7 f7Var;
        switch (this.y0) {
            case 0:
                e7 e7Var = ((ActionMenuItemView) this.z0).D0;
                if (e7Var == null || (f7Var = ((g7) e7Var).a.I0) == null) {
                    return null;
                }
                return f7Var.a();
            default:
                f7 f7Var2 = ((h7) this.z0).o.H0;
                if (f7Var2 == null) {
                    return null;
                }
                return f7Var2.a();
        }
    }

    @Override // defpackage.sw5
    public final boolean c() {
        ped pedVarB;
        switch (this.y0) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.z0;
                ol8 ol8Var = actionMenuItemView.B0;
                return ol8Var != null && ol8Var.a(actionMenuItemView.y0) && (pedVarB = b()) != null && pedVarB.a();
            default:
                ((h7) this.z0).o.l();
                return true;
        }
    }

    @Override // defpackage.sw5
    public boolean d() {
        switch (this.y0) {
            case 1:
                i7 i7Var = ((h7) this.z0).o;
                if (i7Var.J0 != null) {
                    return false;
                }
                i7Var.g();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(h7 h7Var, View view) {
        super(view);
        this.z0 = h7Var;
    }
}
