package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class j11 extends ch {
    public final t97 A0;
    public final t97 B0;
    public final t97 C0;
    public final t97 D0;
    public final t97 E0;
    public final int z0;

    public j11() {
        this(0, 3);
    }

    public static boolean o(View view) {
        return view != null && view.getId() == o1a.P0;
    }

    @Override // defpackage.ch
    public final AnimatorSet l(ViewGroup viewGroup, View view, View view2, boolean z, boolean z2) {
        boolean zO = o(view2);
        t97 t97Var = this.D0;
        int i = this.z0;
        if (zO && i == 2) {
            return ((e31) t97Var.getValue()).l(viewGroup, view, view2, z, z2);
        }
        boolean zO2 = o(view2);
        t97 t97Var2 = this.B0;
        if (zO2 && i == 1) {
            return ((gg1) t97Var2.getValue()).l(viewGroup, view, view2, z, z2);
        }
        t97 t97Var3 = this.A0;
        if (view != null && view.getId() == o1a.Q0 && o(view2)) {
            return (AnimatorSet) t97Var3.getValue();
        }
        t97 t97Var4 = this.C0;
        if ((view2 != null && view2.getId() == o1a.Q0) || (view != null && view.getId() == o1a.Q0)) {
            return ((wj1) t97Var4.getValue()).l(viewGroup, view, view2, z, z2);
        }
        if ((view != null && view.getId() == o1a.p0) || (view2 != null && view2.getId() == o1a.p0)) {
            return (AnimatorSet) t97Var3.getValue();
        }
        boolean zO3 = o(view);
        t97 t97Var5 = this.E0;
        if (zO3 && ((ep1) ((so1) t97Var5.getValue())).p() && ((ep1) ((so1) t97Var5.getValue())).y()) {
            return ((gg1) t97Var2.getValue()).l(viewGroup, view, view2, z, z2);
        }
        if ((!o(view) || !((ep1) ((so1) t97Var5.getValue())).p()) && !((ep1) ((so1) t97Var5.getValue())).p()) {
            return ((e31) t97Var.getValue()).l(viewGroup, view, view2, z, z2);
        }
        return ((wj1) t97Var4.getValue()).l(viewGroup, view, view2, z, z2);
    }

    @Override // defpackage.ch
    public final void n(View view) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j11(int i, int i2) {
        super(0);
        i = (i2 & 1) != 0 ? 3 : i;
        this.z0 = i;
        this.A0 = ez3.O(3, new a01(3));
        long j = 250;
        this.B0 = ez3.O(3, new i11(j, 0));
        this.C0 = ez3.O(3, new i11(j, 1));
        this.D0 = ez3.O(3, new i11(j, 2));
        this.E0 = ez3.O(3, new a01(4));
    }
}
