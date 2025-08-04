package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class s6e extends wr3 {
    public final String X;
    public final wr3 o;

    public s6e() {
        this(0);
    }

    @Override // defpackage.wr3
    public final void a() {
        this.o.a();
    }

    @Override // defpackage.wr3
    public final void f(wr3 wr3Var, rr3 rr3Var) {
        this.o.f(wr3Var, rr3Var);
    }

    @Override // defpackage.wr3
    public final void g(ViewGroup viewGroup, View view, View view2, boolean z, ur3 ur3Var) {
        if (view == null && !z) {
            String str = this.X;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, str, "Already swiped controller manually, skip performChange", null);
            }
            ur3Var.q();
            return;
        }
        if (view != null || !z) {
            this.o.g(viewGroup, view, view2, z, ur3Var);
            return;
        }
        String str2 = this.X;
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.X, str2, "Showing controller without animation", null);
        }
        new bhd(true).g(viewGroup, view, view2, z, ur3Var);
    }

    @Override // defpackage.wr3
    public final void h(Bundle bundle) {
        this.o.h(bundle);
    }

    @Override // defpackage.wr3
    public final void i(Bundle bundle) {
        this.o.i(bundle);
    }

    public s6e(int i) {
        this.o = new pw7(0);
        this.X = s6e.class.getName();
    }
}
