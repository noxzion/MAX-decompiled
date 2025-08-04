package defpackage;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;

/* loaded from: classes2.dex */
public final class ij9 extends r6c {
    public final mr5 a;
    public final u16 b;
    public boolean c;

    public ij9(mr5 mr5Var, h87 h87Var) {
        this.a = mr5Var;
        this.b = h87Var;
    }

    @Override // defpackage.r6c
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            this.c = false;
        }
    }

    @Override // defpackage.r6c
    public final void b(RecyclerView recyclerView, int i, int i2) {
        if (this.c) {
            return;
        }
        a layoutManager = recyclerView.getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager == null) {
            return;
        }
        int iT0 = gridLayoutManager.T0();
        int iX0 = gridLayoutManager.X0();
        mr5 mr5Var = this.a;
        int iJ = mr5Var.j();
        if (iT0 == -1) {
            return;
        }
        this.b.invoke(iX0 == iJ + (-1) ? mr5Var.J(iX0) : mr5Var.J(iT0));
    }
}
