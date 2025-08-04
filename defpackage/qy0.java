package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class qy0 extends l6c {
    public final int a = a24.X(20 * dh4.c().getDisplayMetrics().density);
    public final int b = a24.X(8 * dh4.c().getDisplayMetrics().density);
    public final int c = a24.X(12 * dh4.c().getDisplayMetrics().density);

    @Override // defpackage.l6c
    public final void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        recyclerView.getClass();
        int iR = RecyclerView.R(view);
        f6c adapter = recyclerView.getAdapter();
        ux0 ux0Var = adapter instanceof ux0 ? (ux0) adapter : null;
        if (ux0Var != null && iR >= 0 && iR < ux0Var.j()) {
            pg7 pg7Var = (pg7) ux0Var.C(iR);
            yy0 yy0Var = pg7Var instanceof yy0 ? (yy0) pg7Var : null;
            pg7 pg7VarG = ux0Var.G(iR + 1);
            yy0 yy0Var2 = pg7VarG instanceof yy0 ? (yy0) pg7VarG : null;
            int i = 0;
            boolean z = iR == 0;
            int i2 = this.c;
            rect.left = i2;
            rect.right = i2;
            boolean z2 = yy0Var instanceof xy0;
            int i3 = this.a;
            rect.top = (z2 || z) ? i3 : 0;
            if (!hhd.f(yy0Var != null ? Integer.valueOf(yy0Var.u()) : null, yy0Var2 != null ? Integer.valueOf(yy0Var2.u()) : null)) {
                i = i3;
            } else if (yy0Var != null && !yy0Var.i()) {
                i = this.b;
            }
            rect.bottom = i;
        }
    }
}
