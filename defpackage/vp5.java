package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class vp5 extends l6c {
    public final /* synthetic */ int a;
    public final int b;
    public final int c;
    public final Object o;

    public vp5(int i, py9 py9Var) {
        this.a = 1;
        this.b = i;
        this.o = py9Var;
        this.c = a24.X(12 * dh4.c().getDisplayMetrics().density);
    }

    @Override // defpackage.l6c
    public final void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        GridLayoutManager gridLayoutManagerP;
        gc6 gc6Var;
        int iR;
        switch (this.a) {
            case 0:
                recyclerView.getClass();
                int iR2 = RecyclerView.R(view);
                f6c adapter = recyclerView.getAdapter();
                if (adapter != null && iR2 >= 0 && iR2 < adapter.j()) {
                    int i = this.c;
                    rect.left = i;
                    rect.right = i;
                    int i2 = ((otc) this.o).i(iR2);
                    if (i2 == 0 || i2 == 1 || i2 == 4) {
                        rect.top = this.b;
                        break;
                    }
                }
                break;
            default:
                f6c adapter2 = recyclerView.getAdapter();
                if (adapter2 != null && (gridLayoutManagerP = gp0.p(recyclerView)) != null && (gc6Var = gridLayoutManagerP.K) != null && (iR = RecyclerView.R(view)) >= 0 && iR < adapter2.j()) {
                    int iB = gc6Var.b(iR, 8);
                    int iA = gc6Var.a(iR, 8);
                    int iA2 = gc6Var.a(adapter2.j() - 1, 8);
                    int i3 = this.c / 2;
                    if (((Boolean) ((s16) this.o).invoke()).booleanValue()) {
                        if (iA == 0) {
                            rect.bottom = i3;
                        } else if (iA == iA2) {
                            rect.top = i3;
                        } else {
                            rect.bottom = i3;
                            rect.top = i3;
                        }
                    }
                    int i4 = this.b;
                    rect.left = (iB * i4) / 8;
                    rect.right = i4 - (((iB + 1) * i4) / 8);
                    break;
                }
                break;
        }
    }

    public vp5(r34 r34Var) {
        this.a = 0;
        this.o = r34Var;
        this.b = a24.X(16 * dh4.c().getDisplayMetrics().density);
        this.c = a24.X(12 * dh4.c().getDisplayMetrics().density);
    }
}
