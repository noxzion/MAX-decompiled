package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class g9d extends l6c implements mhe {
    public final float a = 0.5f;
    public final Rect b = new Rect();
    public final Paint c;

    public g9d(Context context) {
        Paint paint = new Paint();
        paint.setColor(km4.y0.n(context).g().h().j);
        this.c = paint;
    }

    @Override // defpackage.l6c
    public final void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        b7c b7cVarU;
        f6c f6cVar = recyclerView.E0;
        long j = (f6cVar == null || !f6cVar.b || (b7cVarU = RecyclerView.U(view)) == null) ? -1L : b7cVarU.X;
        if (j != -1 && j == waa.g) {
            rect.bottom = me4.c(this.a, dh4.c().getDisplayMetrics().density, rect.bottom);
        }
    }

    @Override // defpackage.l6c
    public final void h(Canvas canvas, RecyclerView recyclerView) {
        b7c b7cVarU;
        int i = 0;
        while (true) {
            if (!(i < recyclerView.getChildCount())) {
                return;
            }
            int i2 = i + 1;
            View childAt = recyclerView.getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            f6c f6cVar = recyclerView.E0;
            long j = -1;
            if (f6cVar != null && f6cVar.b && (b7cVarU = RecyclerView.U(childAt)) != null) {
                j = b7cVarU.X;
            }
            if (j == waa.g) {
                int left = childAt.getLeft();
                Rect rect = this.b;
                rect.left = left;
                rect.top = childAt.getBottom();
                rect.bottom = me4.c(this.a, dh4.c().getDisplayMetrics().density, childAt.getBottom());
                rect.right = childAt.getRight();
                canvas.drawRect(rect, this.c);
                return;
            }
            i = i2;
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.c.setColor(pdaVar.h().j);
    }
}
