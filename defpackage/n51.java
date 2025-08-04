package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class n51 extends l6c {
    public final /* synthetic */ int a;
    public final int b;

    public n51() {
        this.a = 5;
        this.b = a24.X(24 * dh4.c().getDisplayMetrics().density);
    }

    @Override // defpackage.l6c
    public final void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        int iR;
        int iR2;
        switch (this.a) {
            case 0:
                f6c adapter = recyclerView.getAdapter();
                if (adapter != null && (iR = RecyclerView.R(view)) >= 0 && iR <= adapter.j() && view.getLayoutParams().width != 0) {
                    int i = this.b;
                    rect.bottom = i;
                    rect.top = i;
                    rect.left = i;
                    rect.right = i;
                    break;
                }
                break;
            case 1:
                f6c adapter2 = recyclerView.getAdapter();
                if (adapter2 != null && (iR2 = RecyclerView.R(view)) >= 0 && iR2 <= adapter2.j()) {
                    int i2 = this.b;
                    rect.bottom = i2;
                    rect.top = i2;
                    rect.left = i2;
                    rect.right = i2;
                    break;
                }
                break;
            case 2:
                recyclerView.getClass();
                int iR3 = RecyclerView.R(view);
                int i3 = this.b;
                if (iR3 == 0) {
                    rect.top += i3;
                }
                if (iR3 == (recyclerView.getAdapter() != null ? r5.j() : 0) - 1) {
                    rect.bottom = a24.W(i3 * 1.0d) + rect.bottom;
                    break;
                }
                break;
            case 3:
                recyclerView.getClass();
                int iR4 = RecyclerView.R(view);
                int iB = x6cVar.b() - 1;
                int i4 = this.b;
                if (iR4 != iB) {
                    if (RecyclerView.R(view) != 0) {
                        rect.left = i4;
                        rect.right = i4;
                        break;
                    } else {
                        rect.left = 0;
                        rect.right = i4;
                        break;
                    }
                } else {
                    rect.left = i4;
                    rect.right = 0;
                    break;
                }
            case 4:
                int i5 = this.b;
                rect.right = i5;
                rect.left = i5;
                break;
            default:
                b7c b7cVarT = recyclerView.T(view);
                if (b7cVarT != null) {
                    int iR5 = RecyclerView.R(view);
                    f6c adapter3 = recyclerView.getAdapter();
                    if (b7cVarT.Y != 0 && adapter3 != null && iR5 >= 0 && iR5 < adapter3.j() && iR5 == 0) {
                        int i6 = this.b;
                        rect.top = i6;
                        rect.bottom = i6;
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ n51(int i, int i2) {
        this.a = i2;
        this.b = i;
    }
}
