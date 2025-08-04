package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class vp0 extends ibe {
    public final boolean o = true;
    public final int X = 1;
    public final String Y = vp0.class.getName();

    public static final boolean h0(vp0 vp0Var, RecyclerView recyclerView, int i) {
        vp0Var.getClass();
        int i2 = i - 1;
        View childAt = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
        if (childAt != null && RecyclerView.R(childAt) == i2) {
            int iK = gp0.k(recyclerView, 1.0f);
            View childAt2 = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
            if (childAt2 != null && RecyclerView.R(childAt2) == iK) {
                return true;
            }
        }
        return false;
    }

    public static final void i0(vp0 vp0Var, RecyclerView recyclerView, f6c f6cVar, int i) {
        if (vp0Var.o && i == f6cVar.j() - 1) {
            recyclerView.B0(f6cVar.j() - 1);
        } else {
            recyclerView.x0(f6cVar.j() - 1);
        }
    }

    @Override // defpackage.ibe
    public final h6c W(RecyclerView recyclerView, f6c f6cVar) {
        return new sy4(this, recyclerView, f6cVar);
    }
}
