package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class lgc extends ow5 implements ggc {
    public boolean A0;
    public float B0;
    public int C0;
    public int D0;
    public float E0;
    public boolean F0;
    public boolean G0;
    public final Path H0;
    public final Path I0;
    public final RectF J0;
    public final int X;
    public final RectF Y;
    public RectF Z;
    public Matrix w0;
    public final float[] x0;
    public final float[] y0;
    public final Paint z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lgc(Drawable drawable) {
        super(drawable);
        drawable.getClass();
        this.X = 1;
        this.Y = new RectF();
        this.x0 = new float[8];
        this.y0 = new float[8];
        this.z0 = new Paint(1);
        this.A0 = false;
        this.B0 = 0.0f;
        this.C0 = 0;
        this.D0 = 0;
        this.E0 = 0.0f;
        this.F0 = false;
        this.G0 = false;
        this.H0 = new Path();
        this.I0 = new Path();
        this.J0 = new RectF();
    }

    @Override // defpackage.ggc
    public final void a(int i, float f) {
        this.C0 = i;
        this.B0 = f;
        p();
        invalidateSelf();
    }

    @Override // defpackage.ggc
    public final void b(boolean z) {
        this.A0 = z;
        p();
        invalidateSelf();
    }

    @Override // defpackage.ggc
    public final void c() {
        Arrays.fill(this.x0, 0.0f);
        p();
        invalidateSelf();
    }

    @Override // defpackage.ow5, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        RectF rectF = this.Y;
        rectF.set(getBounds());
        int iT = hr1.t(this.X);
        Path path = this.H0;
        Paint paint = this.z0;
        if (iT == 0) {
            if (this.F0) {
                RectF rectF2 = this.Z;
                if (rectF2 == null) {
                    this.Z = new RectF(rectF);
                    this.w0 = new Matrix();
                } else {
                    rectF2.set(rectF);
                }
                RectF rectF3 = this.Z;
                float f = this.B0;
                rectF3.inset(f, f);
                Matrix matrix = this.w0;
                if (matrix != null) {
                    matrix.setRectToRect(rectF, this.Z, Matrix.ScaleToFit.FILL);
                }
                int iSave = canvas.save();
                canvas.clipRect(rectF);
                canvas.concat(this.w0);
                super.draw(canvas);
                canvas.restoreToCount(iSave);
            } else {
                super.draw(canvas);
            }
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.D0);
            paint.setStrokeWidth(0.0f);
            paint.setFilterBitmap(this.G0);
            path.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(path, paint);
            if (this.A0) {
                float fWidth = ((rectF.width() - rectF.height()) + this.B0) / 2.0f;
                float fHeight = ((rectF.height() - rectF.width()) + this.B0) / 2.0f;
                if (fWidth > 0.0f) {
                    float f2 = rectF.left;
                    canvas.drawRect(f2, rectF.top, f2 + fWidth, rectF.bottom, paint);
                    float f3 = rectF.right;
                    canvas.drawRect(f3 - fWidth, rectF.top, f3, rectF.bottom, paint);
                }
                if (fHeight > 0.0f) {
                    float f4 = rectF.left;
                    float f5 = rectF.top;
                    canvas.drawRect(f4, f5, rectF.right, f5 + fHeight, paint);
                    float f6 = rectF.left;
                    float f7 = rectF.bottom;
                    canvas.drawRect(f6, f7 - fHeight, rectF.right, f7, paint);
                }
            }
        } else if (iT == 1) {
            int iSave2 = canvas.save();
            canvas.clipPath(path);
            super.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        if (this.C0 != 0) {
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(this.C0);
            paint.setStrokeWidth(this.B0);
            path.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.I0, paint);
        }
    }

    @Override // defpackage.ggc
    public final void e(boolean z) {
        if (this.G0 != z) {
            this.G0 = z;
            invalidateSelf();
        }
    }

    @Override // defpackage.ggc
    public final void g() {
    }

    @Override // defpackage.ggc
    public final void i(float f) {
        this.E0 = f;
        p();
        invalidateSelf();
    }

    @Override // defpackage.ggc
    public final void k() {
        this.F0 = false;
        p();
        invalidateSelf();
    }

    @Override // defpackage.ggc
    public final void m(float[] fArr) {
        float[] fArr2 = this.x0;
        if (fArr == null) {
            Arrays.fill(fArr2, 0.0f);
        } else {
            ez3.k("radii should have exactly 8 values", fArr.length == 8);
            System.arraycopy(fArr, 0, fArr2, 0, 8);
        }
        p();
        invalidateSelf();
    }

    @Override // defpackage.ow5, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        p();
    }

    public final void p() {
        float[] fArr;
        Path path = this.H0;
        path.reset();
        Path path2 = this.I0;
        path2.reset();
        RectF rectF = this.J0;
        rectF.set(getBounds());
        float f = this.E0;
        rectF.inset(f, f);
        if (this.X == 1) {
            path.addRect(rectF, Path.Direction.CW);
        }
        boolean z = this.A0;
        float[] fArr2 = this.x0;
        if (z) {
            path.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
        } else {
            path.addRoundRect(rectF, fArr2, Path.Direction.CW);
        }
        float f2 = -this.E0;
        rectF.inset(f2, f2);
        float f3 = this.B0 / 2.0f;
        rectF.inset(f3, f3);
        if (this.A0) {
            path2.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i = 0;
            while (true) {
                fArr = this.y0;
                if (i >= fArr.length) {
                    break;
                }
                fArr[i] = (fArr2[i] + this.E0) - (this.B0 / 2.0f);
                i++;
            }
            path2.addRoundRect(rectF, fArr, Path.Direction.CW);
        }
        float f4 = (-this.B0) / 2.0f;
        rectF.inset(f4, f4);
    }
}
