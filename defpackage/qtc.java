package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class qtc extends l6c implements mhe {
    public final x3a A0;
    public final RectF X;
    public final Rect Y;
    public final ub9 Z;
    public final otc a;
    public final int b;
    public final u16 c;
    public final Paint o;
    public final ub9 w0;
    public final ub9 x0;
    public final float[] y0;
    public final Path z0;

    public qtc(pda pdaVar, otc otcVar, o8 o8Var, int i) {
        int i2 = 4;
        int i3 = (i & 4) != 0 ? 4 : 0;
        u16 u1cVar = (i & 8) != 0 ? new u1c(i2) : o8Var;
        this.a = otcVar;
        this.b = i3;
        this.c = u1cVar;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        this.o = paint;
        this.X = new RectF();
        this.Y = new Rect();
        ub9 ub9Var = gz6.a;
        this.Z = new ub9();
        this.w0 = new ub9();
        this.x0 = new ub9();
        this.y0 = new float[8];
        this.z0 = new Path();
        this.A0 = new x3a(16);
        onThemeChanged(pdaVar);
    }

    public static final void i(qtc qtcVar, Canvas canvas) {
        Path path = qtcVar.z0;
        RectF rectF = qtcVar.X;
        Path.Direction direction = Path.Direction.CCW;
        float[] fArr = qtcVar.y0;
        path.addRoundRect(rectF, fArr, direction);
        Path path2 = qtcVar.z0;
        canvas.drawPath(path2, qtcVar.o);
        path2.reset();
        rectF.set(Float.MAX_VALUE, Float.MAX_VALUE, Float.MIN_VALUE, Float.MIN_VALUE);
        cs.U(fArr, 0.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l6c
    public final void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        recyclerView.getClass();
        int iR = RecyclerView.R(view);
        if (iR == -1) {
            return;
        }
        int i = this.a.i(iR);
        ub9 ub9Var = this.Z;
        ub9Var.h(iR);
        ub9 ub9Var2 = this.w0;
        ub9Var2.h(iR);
        ub9 ub9Var3 = this.x0;
        ub9Var3.h(iR);
        int i2 = i == 0 ? -1 : ptc.$EnumSwitchMapping$0[hr1.t(i)];
        if (i2 != -1) {
            int i3 = this.b;
            if (i2 == 1) {
                rect.top = me4.c(i3, dh4.c().getDisplayMetrics().density, rect.top);
                ub9Var.a(iR);
                gdc gdcVar = view instanceof gdc ? (gdc) view : null;
                if (gdcVar != null) {
                    gdcVar.setRippleMask(new RoundRectShape(new float[]{dh4.c().getDisplayMetrics().density * 16.0f, dh4.c().getDisplayMetrics().density * 16.0f, dh4.c().getDisplayMetrics().density * 16.0f, dh4.c().getDisplayMetrics().density * 16.0f, 0.0f, 0.0f, 0.0f, 0.0f}, null, null));
                }
            } else if (i2 == 2) {
                rect.bottom = me4.c(i3, dh4.c().getDisplayMetrics().density, rect.bottom);
                ub9Var3.a(iR);
                gdc gdcVar2 = view instanceof gdc ? (gdc) view : null;
                if (gdcVar2 != null) {
                    gdcVar2.setRippleMask(new RoundRectShape(new float[]{0.0f, 0.0f, 0.0f, 0.0f, dh4.c().getDisplayMetrics().density * 16.0f, dh4.c().getDisplayMetrics().density * 16.0f, dh4.c().getDisplayMetrics().density * 16.0f, dh4.c().getDisplayMetrics().density * 16.0f}, null, null));
                }
            } else if (i2 == 3) {
                float f = i3;
                rect.top = me4.c(f, dh4.c().getDisplayMetrics().density, rect.top);
                rect.bottom = me4.c(f, dh4.c().getDisplayMetrics().density, rect.bottom);
                ub9Var.a(iR);
                ub9Var3.a(iR);
                gdc gdcVar3 = view instanceof gdc ? (gdc) view : null;
                if (gdcVar3 != null) {
                    gdcVar3.setRippleMask(new RoundRectShape(new float[]{dh4.c().getDisplayMetrics().density * 16.0f, dh4.c().getDisplayMetrics().density * 16.0f, dh4.c().getDisplayMetrics().density * 16.0f, dh4.c().getDisplayMetrics().density * 16.0f, dh4.c().getDisplayMetrics().density * 16.0f, dh4.c().getDisplayMetrics().density * 16.0f, dh4.c().getDisplayMetrics().density * 16.0f, dh4.c().getDisplayMetrics().density * 16.0f}, null, null));
                }
            } else {
                if (i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                ub9Var2.a(iR);
            }
        }
        this.A0.E(rect, view, recyclerView);
    }

    @Override // defpackage.l6c
    public final void g(Canvas canvas, RecyclerView recyclerView, x6c x6cVar) {
        RectF rectF = this.X;
        rectF.set(Float.MAX_VALUE, Float.MAX_VALUE, Float.MIN_VALUE, Float.MIN_VALUE);
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            int iR = RecyclerView.R(childAt);
            x3a x3aVar = this.A0;
            Rect rect = this.Y;
            x3aVar.w(rect, childAt, iR);
            ub9 ub9Var = this.Z;
            boolean zC = ub9Var.c(iR);
            int i2 = this.b;
            float[] fArr = this.y0;
            if (zC) {
                float f = dh4.c().getDisplayMetrics().density * 16.0f;
                fArr[0] = f;
                fArr[1] = f;
                fArr[2] = f;
                fArr[3] = f;
                rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                int i3 = -a24.X(i2 * dh4.c().getDisplayMetrics().density);
                Drawable background = childAt.getBackground();
                RippleDrawable rippleDrawable = background instanceof RippleDrawable ? (RippleDrawable) background : null;
                if (rippleDrawable != null) {
                    d8.G(rippleDrawable, 0, i3, 0, 13);
                }
            }
            boolean zC2 = this.w0.c(iR);
            ub9 ub9Var2 = this.x0;
            if (zC2 || ub9Var2.c(iR)) {
                rectF.left = Math.min(rectF.left, rect.left);
                rectF.top = Math.min(rectF.top, rect.top);
                rectF.right = Math.max(rectF.right, rect.right);
                rectF.bottom = Math.max(rectF.bottom, rect.bottom);
                if (ub9Var2.c(iR)) {
                    float f2 = dh4.c().getDisplayMetrics().density * 16.0f;
                    fArr[4] = f2;
                    fArr[5] = f2;
                    fArr[6] = f2;
                    fArr[7] = f2;
                    int iP = ub9Var.c(iR) ? me4.p(i2, dh4.c().getDisplayMetrics().density, rect.height()) : rect.height();
                    Drawable background2 = childAt.getBackground();
                    RippleDrawable rippleDrawable2 = background2 instanceof RippleDrawable ? (RippleDrawable) background2 : null;
                    if (rippleDrawable2 != null) {
                        d8.G(rippleDrawable2, 0, 0, iP, 7);
                    }
                    i(this, canvas);
                }
            }
        }
        if (rectF.height() > 0.0f) {
            i(this, canvas);
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.o.setColor(((Number) this.c.invoke(pdaVar)).intValue());
    }
}
