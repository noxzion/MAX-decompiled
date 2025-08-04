package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final class cx8 implements o6c {
    public final RecyclerView a;
    public final s16 b;

    public cx8(EndlessRecyclerView2 endlessRecyclerView2, a09 a09Var) {
        this.a = endlessRecyclerView2;
        this.b = a09Var;
    }

    @Override // defpackage.o6c
    public final void b(View view) {
    }

    @Override // defpackage.o6c
    public final void d(View view) {
        RecyclerView recyclerView = this.a;
        View viewI = recyclerView.I(view);
        if ((viewI == null ? null : recyclerView.T(viewI)) instanceof gt8) {
            afa.a(view, new vp6(15, view, this));
        }
    }
}
