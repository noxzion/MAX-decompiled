package defpackage;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class t41 extends w84 {
    public final /* synthetic */ u41 t;

    public t41(u41 u41Var) {
        this.t = u41Var;
        this.d = 300L;
        this.c = 300L;
        this.f = 300L;
        this.e = 300L;
    }

    @Override // defpackage.w84
    public final void l() {
        RecyclerView recyclerView = this.t.a;
        if (recyclerView != null) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = -2;
            recyclerView.setLayoutParams(layoutParams);
        }
    }
}
