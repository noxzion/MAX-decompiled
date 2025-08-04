package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class fm8 extends xg7 implements tl8 {
    public tl8 P0;

    @Override // defpackage.tl8
    public final void e(pl8 pl8Var, ul8 ul8Var) {
        tl8 tl8Var = this.P0;
        if (tl8Var != null) {
            tl8Var.e(pl8Var, ul8Var);
        }
    }

    @Override // defpackage.xg7
    public final yo4 p(Context context, boolean z) {
        em8 em8Var = new em8(context, z);
        em8Var.setHoverListener(this);
        return em8Var;
    }

    @Override // defpackage.tl8
    public final void x(pl8 pl8Var, ul8 ul8Var) {
        tl8 tl8Var = this.P0;
        if (tl8Var != null) {
            tl8Var.x(pl8Var, ul8Var);
        }
    }
}
