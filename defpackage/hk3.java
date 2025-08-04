package defpackage;

import android.R;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class hk3 extends l6c implements mhe {
    public final Object X;
    public Object Y;
    public final Object Z;
    public final /* synthetic */ int a;
    public final Rect b;
    public final Object c;
    public final Object o;

    public hk3(hj2 hj2Var, pda pdaVar, gk3 gk3Var) {
        this.a = 0;
        this.o = hj2Var;
        this.X = gk3Var;
        this.b = new Rect();
        ub9 ub9Var = gz6.a;
        this.Y = new ub9();
        Paint paint = new Paint();
        paint.setStrokeWidth(dh4.c().getDisplayMetrics().density * 0.5f);
        this.Z = paint;
        this.c = new x3a(16);
        onThemeChanged(pdaVar);
    }

    public static boolean j(int i, Integer num, Integer num2) {
        int i2 = rca.r;
        return i == i2 && (num == null || num.intValue() != i2) && (num2 == null || num2.intValue() != i2);
    }

    public static final void k(hk3 hk3Var, Canvas canvas) {
        Path path = (Path) hk3Var.Y;
        RectF rectF = (RectF) hk3Var.o;
        Path.Direction direction = Path.Direction.CCW;
        float[] fArr = (float[]) hk3Var.X;
        path.addRoundRect(rectF, fArr, direction);
        Path path2 = (Path) hk3Var.Y;
        canvas.drawPath(path2, (Paint) hk3Var.Z);
        path2.reset();
        rectF.set(Float.MAX_VALUE, Float.MAX_VALUE, Float.MIN_VALUE, Float.MIN_VALUE);
        cs.U(fArr, 0.0f);
    }

    public static final void l(hk3 hk3Var) {
        RectF rectF = (RectF) hk3Var.o;
        float f = rectF.left;
        Rect rect = hk3Var.b;
        rectF.left = Math.min(f, rect.left);
        RectF rectF2 = (RectF) hk3Var.o;
        rectF2.top = Math.min(rectF2.top, rect.top);
        rectF2.right = Math.max(rectF2.right, rect.right);
        rectF2.bottom = Math.max(rectF2.bottom, rect.bottom);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0106  */
    @Override // defpackage.l6c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(android.graphics.Rect r6, android.view.View r7, androidx.recyclerview.widget.RecyclerView r8, defpackage.x6c r9) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hk3.f(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, x6c):void");
    }

    @Override // defpackage.l6c
    public void g(Canvas canvas, RecyclerView recyclerView, x6c x6cVar) {
        switch (this.a) {
            case 2:
                RectF rectF = (RectF) this.o;
                rectF.set(Float.MAX_VALUE, Float.MAX_VALUE, Float.MIN_VALUE, Float.MIN_VALUE);
                float f = dh4.c().getDisplayMetrics().density * 16.0f;
                f6c adapter = recyclerView.getAdapter();
                jgd jgdVar = adapter instanceof jgd ? (jgd) adapter : null;
                if (jgdVar != null) {
                    int childCount = recyclerView.getChildCount();
                    char c = 0;
                    int i = 0;
                    while (i < childCount) {
                        View childAt = recyclerView.getChildAt(i);
                        int iR = RecyclerView.R(childAt);
                        if (iR == -1) {
                            break;
                        } else {
                            ((x3a) this.c).w(this.b, childAt, iR);
                            mu muVar = jgdVar.o;
                            pg7 pg7Var = (pg7) o23.Y(iR - 1, muVar.f);
                            Integer numValueOf = pg7Var != null ? Integer.valueOf(pg7Var.getL0()) : null;
                            int iL = jgdVar.l(iR);
                            pg7 pg7Var2 = (pg7) o23.Y(iR + 1, muVar.f);
                            Integer numValueOf2 = pg7Var2 != null ? Integer.valueOf(pg7Var2.getL0()) : null;
                            int i2 = rca.r;
                            char c2 = (iL != i2 || (numValueOf != null && numValueOf.intValue() == i2) || numValueOf2 == null || numValueOf2.intValue() != i2) ? c : (char) 1;
                            float[] fArr = (float[]) this.X;
                            if (c2 != 0 || j(iL, numValueOf, numValueOf2)) {
                                fArr[c] = f;
                                fArr[1] = f;
                                fArr[2] = f;
                                fArr[3] = f;
                                rectF.set(r12.left, r12.top, r12.right, r12.bottom);
                            }
                            if ((iL == i2 && numValueOf != null && numValueOf.intValue() == i2 && (numValueOf2 == null || numValueOf2.intValue() != i2)) || j(iL, numValueOf, numValueOf2)) {
                                l(this);
                                fArr[4] = f;
                                fArr[5] = f;
                                fArr[6] = f;
                                fArr[7] = f;
                                k(this, canvas);
                            } else if (iL == i2 && numValueOf != null && numValueOf.intValue() == i2 && numValueOf2 != null && numValueOf2.intValue() == i2) {
                                l(this);
                            }
                            i++;
                            c = 0;
                        }
                    }
                    if (rectF.height() > 0.0f) {
                        k(this, canvas);
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.l6c
    public void h(Canvas canvas, RecyclerView recyclerView) {
        switch (this.a) {
            case 0:
                int iX = a24.X(12 * dh4.c().getDisplayMetrics().density);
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
                    recyclerView.getClass();
                    int iR = RecyclerView.R(childAt);
                    if (((ub9) this.Y).c(iR)) {
                        ((x3a) this.c).x(this.b, childAt, iR);
                        canvas.drawLine(r6.left + iX, r6.centerY(), r6.right - iX, r6.centerY(), (Paint) this.Z);
                    }
                    i = i2;
                }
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
                    int iR2 = RecyclerView.R(childAt2);
                    if (iR2 != -1 && i(iR2)) {
                        String str = (String) ((u16) this.Y).invoke(Integer.valueOf(iR2));
                        x3a x3aVar = (x3a) this.c;
                        Rect rect = this.b;
                        x3aVar.x(rect, childAt2, iR2);
                        float f = rect.left;
                        float fC = me4.c(10, dh4.c().getDisplayMetrics().density, rect.top);
                        TextPaint textPaint = (TextPaint) this.Z;
                        canvas.drawText(str, f, textPaint.descent() + fC, textPaint);
                    }
                    i3 = i4;
                }
                break;
            case 2:
            default:
                return;
            case 3:
                int iX2 = a24.X(4 * dh4.c().getDisplayMetrics().density);
                int iX3 = a24.X(24 * dh4.c().getDisplayMetrics().density);
                int i5 = 0;
                while (true) {
                    if (!(i5 < recyclerView.getChildCount())) {
                        return;
                    }
                    int i6 = i5 + 1;
                    View childAt3 = recyclerView.getChildAt(i5);
                    if (childAt3 == null) {
                        throw new IndexOutOfBoundsException();
                    }
                    recyclerView.getClass();
                    int iR3 = RecyclerView.R(childAt3);
                    Rect rect2 = this.b;
                    RecyclerView.V(rect2, childAt3);
                    if (((Boolean) ((u16) this.X).invoke(Integer.valueOf(iR3))).booleanValue()) {
                        ((Drawable) this.Y).setState((int[]) this.Z);
                    } else {
                        ((Drawable) this.Y).setState((int[]) this.c);
                    }
                    Drawable drawable = (Drawable) this.Y;
                    drawable.setAlpha(a24.X(childAt3.getAlpha() * 255));
                    int i7 = rect2.right - iX2;
                    int i8 = rect2.top;
                    drawable.setBounds(i7 - iX3, i8 + iX2, i7, i8 + iX3 + iX2);
                    drawable.draw(canvas);
                    i5 = i6;
                }
        }
    }

    public boolean i(int i) {
        if (i <= 0) {
            return false;
        }
        mr5 mr5Var = (mr5) this.X;
        if (mr5Var.j() <= 0) {
            return false;
        }
        mi9 mi9VarJ = mr5Var.J(i - 1);
        Integer numValueOf = mi9VarJ != null ? Integer.valueOf(mi9VarJ.c) : null;
        return !hhd.f(numValueOf, mr5Var.J(i) != null ? Integer.valueOf(r2.c) : null);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        switch (this.a) {
            case 0:
                ((Paint) this.Z).setColor(pdaVar.h().j);
                break;
            case 1:
                nge ngeVar = nte.n;
                RecyclerView recyclerView = (RecyclerView) this.o;
                DisplayMetrics displayMetrics = recyclerView.getResources().getDisplayMetrics();
                TextPaint textPaint = (TextPaint) this.Z;
                ngeVar.a(textPaint, displayMetrics, yq4.b);
                textPaint.setColor(km4.y0.r(recyclerView).getText().h);
                break;
            case 2:
                ((Paint) this.Z).setColor(pdaVar.b().f);
                break;
            default:
                this.Y = (Drawable) ((s16) this.o).invoke();
                break;
        }
    }

    public hk3(z99 z99Var, aa9 aa9Var) {
        this.a = 3;
        this.o = z99Var;
        this.X = aa9Var;
        this.Y = (Drawable) z99Var.invoke();
        this.b = new Rect();
        this.Z = new int[]{R.attr.state_checked};
        this.c = new int[]{-16842912};
    }

    public hk3(pda pdaVar) {
        this.a = 2;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.Z = paint;
        this.o = new RectF();
        this.b = new Rect();
        this.X = new float[8];
        this.Y = new Path();
        this.c = new x3a(16);
        onThemeChanged(pdaVar);
    }

    public hk3(RecyclerView recyclerView, mr5 mr5Var, ui9 ui9Var) {
        this.a = 1;
        this.o = recyclerView;
        this.X = mr5Var;
        this.Y = ui9Var;
        this.b = new Rect();
        this.Z = new TextPaint();
        onThemeChanged(km4.y0.r(recyclerView));
        this.c = new x3a(16);
    }
}
