package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class eme extends Drawable implements mhe {
    public final Path X;
    public final Paint Y;
    public final s16 a;
    public final int b;
    public final int c;
    public final ShapeDrawable o;

    public eme(int i, int i2, s16 s16Var) {
        this.a = s16Var;
        this.b = i;
        this.c = i2;
        float[] fArr = new float[8];
        for (int i3 = 0; i3 < 8; i3++) {
            fArr[i3] = dh4.c().getDisplayMetrics().density * 12.0f;
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.getPaint().setColor(((Number) this.a.invoke()).intValue());
        this.o = shapeDrawable;
        this.X = new Path();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(((Number) this.a.invoke()).intValue());
        this.Y = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.o.draw(canvas);
        canvas.drawPath(this.X, this.Y);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        float fX;
        float fX2;
        super.onBoundsChange(rect);
        Rect rect2 = new Rect(rect.left, rect.top, rect.right, rect.bottom);
        int i = this.b;
        int iT = hr1.t(i);
        if (iT == 0) {
            rect2.top = me4.c(8, dh4.c().getDisplayMetrics().density, rect.top);
        } else {
            if (iT != 1) {
                throw new NoWhenBranchMatchedException();
            }
            rect2.bottom = me4.p(8, dh4.c().getDisplayMetrics().density, rect.bottom);
        }
        this.o.setBounds(rect2);
        Path path = this.X;
        path.reset();
        int iT2 = hr1.t(i);
        int i2 = this.c;
        if (iT2 == 0) {
            int iX = a24.X(16 * dh4.c().getDisplayMetrics().density);
            int iX2 = a24.X(8 * dh4.c().getDisplayMetrics().density);
            int iT3 = hr1.t(i2);
            if (iT3 == 0) {
                fX = (iX / 2.0f) + a24.X(10 * dh4.c().getDisplayMetrics().density);
            } else if (iT3 == 1) {
                fX = rect.width() / 2.0f;
            } else {
                if (iT3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                fX = (rect.width() - (iX / 2.0f)) - a24.X(10 * dh4.c().getDisplayMetrics().density);
            }
            float f = fX;
            float f2 = iX / 2.0f;
            float f3 = rect.top + iX2;
            path.moveTo(f + f2, f3);
            float f4 = rect.top;
            path.cubicTo(f, f4, f, f4, f - f2, f3);
            return;
        }
        if (iT2 != 1) {
            throw new NoWhenBranchMatchedException();
        }
        int iX3 = a24.X(16 * dh4.c().getDisplayMetrics().density);
        int iX4 = a24.X(8 * dh4.c().getDisplayMetrics().density);
        int iT4 = hr1.t(i2);
        if (iT4 == 0) {
            fX2 = (iX3 / 2.0f) + a24.X(10 * dh4.c().getDisplayMetrics().density);
        } else if (iT4 == 1) {
            fX2 = rect.width() / 2.0f;
        } else {
            if (iT4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            fX2 = (rect.width() - (iX3 / 2.0f)) - a24.X(10 * dh4.c().getDisplayMetrics().density);
        }
        float f5 = fX2;
        float f6 = iX3 / 2.0f;
        float f7 = rect.bottom - iX4;
        path.moveTo(f5 - f6, f7);
        float f8 = rect.bottom;
        path.cubicTo(f5, f8, f5, f8, f5 + f6, f7);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        Paint paint = this.o.getPaint();
        s16 s16Var = this.a;
        paint.setColor(((Number) s16Var.invoke()).intValue());
        this.Y.setColor(((Number) s16Var.invoke()).intValue());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
