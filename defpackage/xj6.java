package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;

/* loaded from: classes2.dex */
public final class xj6 extends l6c {
    public final /* synthetic */ int a = 0;
    public final Object b;

    public xj6(hj2 hj2Var) {
        this.b = hj2Var;
    }

    @Override // defpackage.l6c
    public void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        switch (this.a) {
            case 2:
                super.f(rect, view, recyclerView, x6cVar);
                recyclerView.getClass();
                int iR = RecyclerView.R(view);
                hj2 hj2Var = (hj2) this.b;
                Character chD = hj2Var.d(iR);
                if (chD != null) {
                    char cCharValue = chD.charValue();
                    if (iR > 0) {
                        Character chD2 = hj2Var.d(iR - 1);
                        if (chD2 == null || cCharValue != chD2.charValue()) {
                            rect.top = a24.X(16 * dh4.c().getDisplayMetrics().density);
                            break;
                        }
                    }
                }
                break;
            default:
                super.f(rect, view, recyclerView, x6cVar);
                break;
        }
    }

    @Override // defpackage.l6c
    public void g(Canvas canvas, RecyclerView recyclerView, x6c x6cVar) {
        switch (this.a) {
            case 1:
                if ((recyclerView.getAdapter() instanceof lvf) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                    ((MaterialCalendar) this.b).getClass();
                    throw null;
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.l6c
    public void h(Canvas canvas, RecyclerView recyclerView) {
        switch (this.a) {
            case 0:
                int paddingLeft = recyclerView.getPaddingLeft();
                int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
                int childCount = recyclerView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = recyclerView.getChildAt(i);
                    int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((n6c) childAt.getLayoutParams())).bottomMargin;
                    Drawable drawable = (Drawable) this.b;
                    drawable.setBounds(paddingLeft, bottom, width, drawable.getIntrinsicHeight() + bottom);
                    drawable.draw(canvas);
                }
                break;
        }
    }

    public xj6(ColorDrawable colorDrawable) {
        this.b = colorDrawable.mutate();
    }

    public xj6(MaterialCalendar materialCalendar) {
        this.b = materialCalendar;
        jze.d(null);
        jze.d(null);
    }
}
