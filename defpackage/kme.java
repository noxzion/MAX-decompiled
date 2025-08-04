package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;

/* loaded from: classes2.dex */
public final class kme extends ibe {
    public final ga3 o;

    public kme(ga3 ga3Var) {
        this.o = ga3Var;
    }

    public static final void h0(kme kmeVar, RecyclerView recyclerView) {
        kmeVar.getClass();
        a layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            if (recyclerView.canScrollVertically(-1)) {
                return;
            }
        } else if (linearLayoutManager.W0() > 0) {
            return;
        }
        if (kmeVar.o.b) {
            recyclerView.B0(0);
        } else {
            recyclerView.x0(0);
        }
    }

    @Override // defpackage.ibe
    public final h6c W(RecyclerView recyclerView, f6c f6cVar) {
        return new pyd(this, recyclerView, 1);
    }
}
