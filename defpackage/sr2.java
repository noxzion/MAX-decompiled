package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes.dex */
public final class sr2 implements o6c {
    public final RecyclerView a;
    public final s16 b;

    public sr2(EndlessRecyclerView2 endlessRecyclerView2, gu2 gu2Var) {
        this.a = endlessRecyclerView2;
        this.b = gu2Var;
    }

    @Override // defpackage.o6c
    public final void b(View view) {
    }

    @Override // defpackage.o6c
    public final void d(View view) {
        RecyclerView recyclerView = this.a;
        View viewI = recyclerView.I(view);
        b7c b7cVarT = viewI == null ? null : recyclerView.T(viewI);
        if ((b7cVarT instanceof a85) || (b7cVarT instanceof w75)) {
            afa.a(view, new rr2(view, this, 0));
        } else if (b7cVarT instanceof pp2) {
            afa.a(view, new rr2(view, this, 1));
        }
    }
}
