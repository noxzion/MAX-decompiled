package defpackage;

import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final class qy4 implements Runnable {
    public final /* synthetic */ ry4 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public qy4(ry4 ry4Var, int i, int i2) {
        this.a = ry4Var;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ry4 ry4Var = this.a;
        ny4 ny4Var = ry4Var.a;
        if (this.b != 0 || this.c != 0) {
            ny4Var.getClass();
        }
        EndlessRecyclerView2 endlessRecyclerView2 = ry4Var.d;
        int iY0 = endlessRecyclerView2.getLinearLayoutManager().Y0();
        f6c adapter = endlessRecyclerView2.getAdapter();
        if ((adapter != null ? adapter.j() : 0) - iY0 <= ry4Var.b && ((endlessRecyclerView2.getIgnoreRefreshingFlagsForScrollEvent() || !endlessRecyclerView2.f2) && ny4Var.m())) {
            endlessRecyclerView2.setRefreshingNext(true);
            ny4Var.l();
        }
        int iW0 = endlessRecyclerView2.getLinearLayoutManager().W0();
        if (iW0 < 0 || iW0 > ry4Var.b) {
            return;
        }
        if ((endlessRecyclerView2.getIgnoreRefreshingFlagsForScrollEvent() || !endlessRecyclerView2.g2) && ny4Var.c()) {
            endlessRecyclerView2.setRefreshingPrev(true);
            ny4Var.i();
        }
    }
}
