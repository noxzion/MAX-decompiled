package defpackage;

import android.text.Layout;

/* loaded from: classes2.dex */
public final class txc extends ibe implements vxc {
    public txc() {
        super(new u1c(5));
    }

    public final int h0() {
        if (!ek8.L((t97) this.c)) {
            return 0;
        }
        return me4.c(4, dh4.c().getDisplayMetrics().density, L());
    }

    @Override // defpackage.vxc
    public final void setAlias(Layout layout) {
        if (layout != null) {
            ((uxc) Q()).setLayout(layout);
            Q().setVisibility(0);
            u();
        } else {
            t97 t97Var = (t97) this.c;
            if (t97Var.a()) {
                ((uxc) t97Var.getValue()).setVisibility(8);
            }
        }
    }

    @Override // defpackage.vxc
    public final void setAliasColor(int i) {
        t97 t97Var = (t97) this.c;
        if (t97Var.a()) {
            ((uxc) t97Var.getValue()).setTextColor(i);
        }
    }
}
