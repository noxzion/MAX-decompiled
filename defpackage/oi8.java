package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class oi8 extends l6c implements mhe {
    public final /* synthetic */ int a;
    public final Paint b;
    public final Rect c;
    public final Object o;

    public oi8(int i, pda pdaVar) {
        this.a = i;
        switch (i) {
            case 1:
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.FILL);
                this.b = paint;
                this.o = new RectF();
                this.c = new Rect();
                onThemeChanged(pdaVar);
                break;
            default:
                Paint paint2 = new Paint();
                paint2.setStrokeWidth(dh4.c().getDisplayMetrics().density * 0.5f);
                this.b = paint2;
                this.c = new Rect();
                this.o = new x3a(16);
                onThemeChanged(pdaVar);
                break;
        }
    }

    public static boolean i(RecyclerView recyclerView, View view) {
        f6c adapter = recyclerView.getAdapter();
        jgd jgdVar = adapter instanceof jgd ? (jgd) adapter : null;
        if (jgdVar == null) {
            return false;
        }
        int iR = RecyclerView.R(view);
        int i = iR - 1;
        if (iR <= 0) {
            return false;
        }
        int iL = jgdVar.l(iR);
        int iL2 = jgdVar.l(i);
        mu muVar = jgdVar.o;
        Object objY = o23.Y(iR, muVar.f);
        di8 di8Var = objY instanceof di8 ? (di8) objY : null;
        boolean z = (di8Var == null || di8Var.x0) ? false : true;
        Object objY2 = o23.Y(i, muVar.f);
        di8 di8Var2 = objY2 instanceof di8 ? (di8) objY2 : null;
        return (iL == a7a.F && iL2 == a7a.D) || (z && (di8Var2 != null && di8Var2.x0));
    }

    @Override // defpackage.l6c
    public final void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        int iR;
        switch (this.a) {
            case 0:
                super.f(rect, view, recyclerView, x6cVar);
                if (i(recyclerView, view)) {
                    rect.top = (int) ((a24.X(10 * dh4.c().getDisplayMetrics().density) * 2) + 0.5f);
                }
                ((x3a) this.o).E(rect, view, recyclerView);
                break;
            default:
                b7c b7cVarT = recyclerView.T(view);
                if (b7cVarT != null && (b7cVarT instanceof pp2) && (iR = RecyclerView.R(view)) != -1) {
                    Boolean boolValueOf = Boolean.valueOf(((pp2) b7cVarT).Y == qp2.b);
                    if (x6cVar.b == null) {
                        x6cVar.b = new SparseArray();
                    }
                    x6cVar.b.put(iR, boolValueOf);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.l6c
    public void g(Canvas canvas, RecyclerView recyclerView, x6c x6cVar) {
        switch (this.a) {
            case 1:
                RectF rectF = (RectF) this.o;
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                int childCount = recyclerView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = recyclerView.getChildAt(i);
                    int iR = RecyclerView.R(childAt);
                    if (recyclerView.T(childAt) instanceof pp2) {
                        SparseArray sparseArray = x6cVar.b;
                        boolean zF = hhd.f(sparseArray == null ? null : sparseArray.get(iR), Boolean.TRUE);
                        if (zF) {
                            Rect rect = this.c;
                            RecyclerView.V(rect, childAt);
                            if (rectF.height() == 0.0f) {
                                rectF.set(rect);
                            } else {
                                rectF.left = Math.min(rectF.left, rect.left);
                                rectF.top = Math.min(rectF.top, rect.top);
                                rectF.right = Math.max(rectF.right, rect.right);
                                rectF.bottom = Math.max(rectF.bottom, rect.bottom);
                            }
                        }
                        if ((!zF || i == recyclerView.getChildCount() - 1) && rectF.height() != 0.0f) {
                            canvas.drawRect(rectF, this.b);
                            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                    }
                }
                break;
        }
    }

    @Override // defpackage.l6c
    public void h(Canvas canvas, RecyclerView recyclerView) {
        switch (this.a) {
            case 0:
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
                    if (i(recyclerView, childAt)) {
                        int iR = RecyclerView.R(childAt);
                        ((x3a) this.o).x(this.c, childAt, iR);
                        canvas.drawLine(r5.left, r5.centerY(), r5.right, r5.centerY(), this.b);
                    }
                    i = i2;
                }
            default:
                return;
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        switch (this.a) {
            case 0:
                this.b.setColor(pdaVar.h().j);
                break;
            default:
                this.b.setColor(pdaVar.b().k);
                break;
        }
    }
}
