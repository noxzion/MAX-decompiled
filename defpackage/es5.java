package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

/* loaded from: classes.dex */
public final class es5 extends l6c implements mhe {
    public final Object X;
    public final /* synthetic */ int a;
    public final Parcelable b;
    public final x3a c;
    public final Object o;

    public es5(jj7 jj7Var) {
        this.a = 4;
        this.o = jj7Var;
        this.b = new Rect();
        TextPaint textPaint = new TextPaint();
        jj7Var.H(textPaint);
        this.X = textPaint;
        this.c = new x3a(16);
    }

    public static boolean i(RecyclerView recyclerView, int i) {
        f6c adapter = recyclerView.getAdapter();
        if (adapter == null || i == -1 || i == 0) {
            return false;
        }
        int iL = adapter.l(i);
        int i2 = d5a.l;
        return iL == i2 && adapter.l(i - 1) != i2;
    }

    @Override // defpackage.l6c
    public final void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        int iR;
        switch (this.a) {
            case 0:
                super.f(rect, view, recyclerView, x6cVar);
                f6c adapter = recyclerView.getAdapter();
                if (adapter != null && (iR = RecyclerView.R(view)) > 0 && adapter.l(iR) == d5a.i) {
                    rect.top = (int) ((a24.X(6 * dh4.c().getDisplayMetrics().density) * 2) + 0.5f);
                }
                this.c.E(rect, view, recyclerView);
                break;
            case 1:
                super.f(rect, view, recyclerView, x6cVar);
                recyclerView.getClass();
                if (i(recyclerView, RecyclerView.R(view))) {
                    rect.top = a24.X(48 * dh4.c().getDisplayMetrics().density);
                }
                this.c.E(rect, view, recyclerView);
                break;
            case 2:
                int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
                rect.set(iX, iX, iX, iX);
                this.c.E(rect, view, recyclerView);
                break;
            case 3:
                super.f(rect, view, recyclerView, x6cVar);
                if (j(recyclerView, view)) {
                    rect.top = (int) ((a24.X(10 * dh4.c().getDisplayMetrics().density) * 2) + 0.5f);
                }
                this.c.E(rect, view, recyclerView);
                break;
            default:
                super.f(rect, view, recyclerView, x6cVar);
                recyclerView.getClass();
                if (((jj7) this.o).D(RecyclerView.R(view))) {
                    int i = rect.top;
                    int iX2 = a24.X(6 * dh4.c().getDisplayMetrics().density) * 2;
                    TextPaint textPaint = (TextPaint) this.X;
                    rect.top = iX2 + ((int) (textPaint.descent() - textPaint.ascent())) + i;
                }
                this.c.E(rect, view, recyclerView);
                break;
        }
    }

    @Override // defpackage.l6c
    public void g(Canvas canvas, RecyclerView recyclerView, x6c x6cVar) {
        int iR;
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
                    f6c adapter = recyclerView.getAdapter();
                    if (adapter != null && (iR = RecyclerView.R(childAt)) > 0 && adapter.l(iR) == d5a.i) {
                        int iR2 = RecyclerView.R(childAt);
                        this.c.x((Rect) this.b, childAt, iR2);
                        float f = 12;
                        canvas.drawRect(me4.c(f, dh4.c().getDisplayMetrics().density, r4.left), r4.top, me4.p(f, dh4.c().getDisplayMetrics().density, r4.right), r4.bottom, (Paint) this.X);
                        float f2 = 24;
                        canvas.drawLine(me4.c(f2, dh4.c().getDisplayMetrics().density, r4.left), r4.centerY(), me4.p(f2, dh4.c().getDisplayMetrics().density, r4.right), r4.centerY(), (Paint) this.o);
                    }
                    i = i2;
                }
                break;
            case 1:
                int i3 = 0;
                while (true) {
                    if (!(i3 < recyclerView.getChildCount())) {
                        return;
                    }
                    int i4 = i3 + 1;
                    View childAt2 = recyclerView.getChildAt(i3);
                    if (childAt2 == null) {
                        throw new IndexOutOfBoundsException();
                    }
                    recyclerView.getClass();
                    int iR3 = RecyclerView.R(childAt2);
                    if (i(recyclerView, iR3)) {
                        String upperCase = ((Context) this.o).getString(f5a.b).toUpperCase(Locale.ROOT);
                        this.c.x((Rect) this.b, childAt2, iR3);
                        canvas.drawText(upperCase, r5.left + a24.X(28 * dh4.c().getDisplayMetrics().density), r5.bottom - a24.X(10 * dh4.c().getDisplayMetrics().density), (TextPaint) this.X);
                    }
                    i3 = i4;
                }
            default:
                return;
        }
    }

    @Override // defpackage.l6c
    public void h(Canvas canvas, RecyclerView recyclerView) {
        switch (this.a) {
            case 2:
                int childCount = recyclerView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = recyclerView.getChildAt(i);
                    int iR = RecyclerView.R(childAt);
                    if (iR != -1) {
                        if (((Boolean) ((u16) this.X).invoke(Integer.valueOf(iR))).booleanValue()) {
                            int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
                            float left = childAt.getLeft() - iX;
                            float top = childAt.getTop() - iX;
                            float right = childAt.getRight() + iX;
                            float bottom = childAt.getBottom() + iX;
                            RectF rectF = (RectF) this.b;
                            rectF.set(left, top, right, bottom);
                            float f = 2;
                            canvas.drawRoundRect(rectF, rectF.width() / f, rectF.width() / f, (Paint) this.o);
                        }
                    }
                }
                return;
            case 3:
                int i2 = 0;
                while (true) {
                    if (!(i2 < recyclerView.getChildCount())) {
                        return;
                    }
                    int i3 = i2 + 1;
                    View childAt2 = recyclerView.getChildAt(i2);
                    if (childAt2 == null) {
                        throw new IndexOutOfBoundsException();
                    }
                    if (j(recyclerView, childAt2)) {
                        int iX2 = a24.X(12 * dh4.c().getDisplayMetrics().density);
                        int iX3 = a24.X(18 * dh4.c().getDisplayMetrics().density);
                        int iR2 = RecyclerView.R(childAt2);
                        this.c.x((Rect) this.b, childAt2, iR2);
                        canvas.drawLine(r6.left + iX2, r6.centerY(), r6.right - iX3, r6.centerY(), (Paint) this.o);
                    }
                    i2 = i3;
                }
            case 4:
                int i4 = 0;
                while (true) {
                    if (!(i4 < recyclerView.getChildCount())) {
                        return;
                    }
                    int i5 = i4 + 1;
                    View childAt3 = recyclerView.getChildAt(i4);
                    if (childAt3 == null) {
                        throw new IndexOutOfBoundsException();
                    }
                    recyclerView.getClass();
                    int iR3 = RecyclerView.R(childAt3);
                    if (iR3 != -1) {
                        jj7 jj7Var = (jj7) this.o;
                        if (jj7Var.D(iR3)) {
                            x3a x3aVar = this.c;
                            Rect rect = (Rect) this.b;
                            x3aVar.x(rect, childAt3, iR3);
                            float fCenterY = rect.centerY();
                            TextPaint textPaint = (TextPaint) this.X;
                            canvas.drawText((String) jj7Var.b, rect.left + a24.X(16 * dh4.c().getDisplayMetrics().density), textPaint.descent() + fCenterY, textPaint);
                        }
                    }
                    i4 = i5;
                }
            default:
                return;
        }
    }

    public boolean j(RecyclerView recyclerView, View view) {
        int iR;
        f6c adapter = recyclerView.getAdapter();
        if (adapter == null || (iR = RecyclerView.R(view)) <= 0 || ((gk3) this.X).c(iR)) {
            return false;
        }
        int iL = adapter.l(iR);
        int i = p2a.s;
        return iL == i && adapter.l(iR - 1) != i;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        switch (this.a) {
            case 0:
                ((Paint) this.o).setColor(pdaVar.h().j);
                ((Paint) this.X).setColor(pdaVar.b().f);
                break;
            case 1:
                nge ngeVar = nte.q;
                DisplayMetrics displayMetrics = ((Context) this.o).getResources().getDisplayMetrics();
                TextPaint textPaint = (TextPaint) this.X;
                ngeVar.a(textPaint, displayMetrics, yq4.b);
                textPaint.setColor(pdaVar.getText().f);
                break;
            case 2:
                pdaVar.b().a.getClass();
                ((Paint) this.o).setColor(-16745729);
                break;
            case 3:
                ((Paint) this.o).setColor(pdaVar.h().j);
                break;
            default:
                ((jj7) this.o).H((TextPaint) this.X);
                break;
        }
    }

    public es5(ui9 ui9Var, Context context) {
        this.a = 2;
        this.X = ui9Var;
        this.c = new x3a(16);
        Paint paint = new Paint(1);
        paint.setStrokeWidth(dh4.c().getDisplayMetrics().density * 3.0f);
        paint.setStyle(Paint.Style.STROKE);
        this.o = paint;
        this.b = new RectF();
        onThemeChanged(km4.y0.n(context).g());
    }

    public es5(pda pdaVar) {
        this.a = 0;
        Paint paint = new Paint();
        paint.setStrokeWidth(dh4.c().getDisplayMetrics().density * 0.5f);
        this.o = paint;
        this.X = new Paint();
        this.b = new Rect();
        this.c = new x3a(16);
        onThemeChanged(pdaVar);
    }

    public es5(pda pdaVar, qpd qpdVar) {
        this.a = 3;
        this.X = qpdVar;
        Paint paint = new Paint();
        paint.setStrokeWidth(dh4.c().getDisplayMetrics().density * 0.5f);
        this.o = paint;
        this.b = new Rect();
        this.c = new x3a(16);
        onThemeChanged(pdaVar);
    }

    public es5(Context context) {
        this.a = 1;
        this.o = context;
        this.b = new Rect();
        this.X = new TextPaint();
        onThemeChanged(km4.y0.n(context).g());
        this.c = new x3a(16);
    }
}
