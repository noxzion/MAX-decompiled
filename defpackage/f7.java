package defpackage;

import android.content.Context;
import android.view.View;

/* loaded from: classes.dex */
public final class f7 extends bm8 {
    public final /* synthetic */ int m = 1;
    public final /* synthetic */ i7 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(i7 i7Var, Context context, pl8 pl8Var, View view) {
        super(ylb.actionOverflowMenuStyle, 0, pl8Var, context, view, true);
        this.n = i7Var;
        this.g = 8388613;
        lhd lhdVar = i7Var.L0;
        this.i = lhdVar;
        zl8 zl8Var = this.j;
        if (zl8Var != null) {
            zl8Var.e(lhdVar);
        }
    }

    @Override // defpackage.bm8
    public final void c() {
        switch (this.m) {
            case 0:
                this.n.I0 = null;
                super.c();
                break;
            default:
                i7 i7Var = this.n;
                pl8 pl8Var = i7Var.c;
                if (pl8Var != null) {
                    pl8Var.c(true);
                }
                i7Var.H0 = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(i7 i7Var, Context context, w0e w0eVar, View view) {
        super(ylb.actionOverflowMenuStyle, 0, w0eVar, context, view, false);
        this.n = i7Var;
        if (!w0eVar.P0.f()) {
            View view2 = i7Var.x0;
            this.f = view2 == null ? (View) i7Var.w0 : view2;
        }
        lhd lhdVar = i7Var.L0;
        this.i = lhdVar;
        zl8 zl8Var = this.j;
        if (zl8Var != null) {
            zl8Var.e(lhdVar);
        }
    }
}
