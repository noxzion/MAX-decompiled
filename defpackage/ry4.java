package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final class ry4 extends r6c {
    public final ny4 a;
    public int b = 1;
    public qy4 c;
    public final /* synthetic */ EndlessRecyclerView2 d;

    public ry4(EndlessRecyclerView2 endlessRecyclerView2, ny4 ny4Var) {
        this.d = endlessRecyclerView2;
        this.a = ny4Var;
    }

    @Override // defpackage.r6c
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qy4 qy4Var = this.c;
        EndlessRecyclerView2 endlessRecyclerView2 = this.d;
        if (qy4Var != null) {
            endlessRecyclerView2.removeCallbacks(qy4Var);
        }
        qy4 qy4Var2 = new qy4(this, i, i2);
        this.c = qy4Var2;
        endlessRecyclerView2.post(qy4Var2);
    }
}
