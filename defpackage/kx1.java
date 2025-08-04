package defpackage;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class kx1 extends r6c {
    public final jgd a;
    public final u16 b;

    public kx1(jgd jgdVar, u16 u16Var) {
        this.a = jgdVar;
        this.b = u16Var;
    }

    @Override // defpackage.r6c
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int iT0;
        GridLayoutManager gridLayoutManagerP = gp0.p(recyclerView);
        if (gridLayoutManagerP == null || (iT0 = gridLayoutManagerP.T0()) == -1) {
            return;
        }
        this.b.invoke((pg7) o23.Y(iT0, this.a.o.f));
    }
}
