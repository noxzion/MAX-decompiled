package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class mgc extends Drawable implements ggc, dqe {
    public RectF E0;
    public Matrix K0;
    public Matrix L0;
    public eqe R0;
    public final Drawable a;
    public float[] z0;
    public boolean b = false;
    public boolean c = false;
    public float o = 0.0f;
    public final Path X = new Path();
    public boolean Y = true;
    public int Z = 0;
    public final Path w0 = new Path();
    public final float[] x0 = new float[8];
    public final float[] y0 = new float[8];
    public final RectF A0 = new RectF();
    public final RectF B0 = new RectF();
    public final RectF C0 = new RectF();
    public final RectF D0 = new RectF();
    public final Matrix F0 = new Matrix();
    public final Matrix G0 = new Matrix();
    public final Matrix H0 = new Matrix();
    public final Matrix I0 = new Matrix();
    public final Matrix J0 = new Matrix();
    public final Matrix M0 = new Matrix();
    public float N0 = 0.0f;
    public boolean O0 = false;
    public boolean P0 = false;
    public boolean Q0 = true;

    public mgc(Drawable drawable) {
        this.a = drawable;
    }

    @Override // defpackage.ggc
    public final void a(int i, float f) {
        if (this.Z == i && this.o == f) {
            return;
        }
        this.Z = i;
        this.o = f;
        this.Q0 = true;
        invalidateSelf();
    }

    @Override // defpackage.ggc
    public final void b(boolean z) {
        this.b = z;
        this.Q0 = true;
        invalidateSelf();
    }

    @Override // defpackage.ggc
    public final void c() {
        Arrays.fill(this.x0, 0.0f);
        this.c = false;
        this.Q0 = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void clearColorFilter() {
        this.a.clearColorFilter();
    }

    public final void d() {
        if (this.Q0) {
            Path path = this.w0;
            path.reset();
            RectF rectF = this.A0;
            float f = this.o;
            rectF.inset(f / 2.0f, f / 2.0f);
            boolean z = this.b;
            float[] fArr = this.y0;
            float[] fArr2 = this.x0;
            if (z) {
                path.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
            } else {
                for (int i = 0; i < fArr.length; i++) {
                    fArr[i] = (fArr2[i] + this.N0) - (this.o / 2.0f);
                }
                path.addRoundRect(rectF, fArr, Path.Direction.CW);
            }
            float f2 = this.o;
            rectF.inset((-f2) / 2.0f, (-f2) / 2.0f);
            Path path2 = this.X;
            path2.reset();
            float f3 = this.N0 + (this.O0 ? this.o : 0.0f);
            rectF.inset(f3, f3);
            if (this.b) {
                path2.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.width(), rectF.height()) / 2.0f, Path.Direction.CW);
            } else if (this.O0) {
                if (this.z0 == null) {
                    this.z0 = new float[8];
                }
                for (int i2 = 0; i2 < fArr.length; i2++) {
                    this.z0[i2] = fArr2[i2] - this.o;
                }
                path2.addRoundRect(rectF, this.z0, Path.Direction.CW);
            } else {
                path2.addRoundRect(rectF, fArr2, Path.Direction.CW);
            }
            float f4 = -f3;
            rectF.inset(f4, f4);
            path2.setFillType(Path.FillType.WINDING);
            this.Q0 = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (n06.w()) {
            n06.g("RoundedDrawable#draw");
        }
        this.a.draw(canvas);
        if (n06.w()) {
            n06.m();
        }
    }

    @Override // defpackage.ggc
    public final void e(boolean z) {
        if (this.P0 != z) {
            this.P0 = z;
            invalidateSelf();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f() {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mgc.f():void");
    }

    public void g() {
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.a.getOpacity();
    }

    @Override // defpackage.ggc
    public final void i(float f) {
        if (this.N0 != f) {
            this.N0 = f;
            this.Q0 = true;
            invalidateSelf();
        }
    }

    @Override // defpackage.ggc
    public final void k() {
        if (this.O0) {
            this.O0 = false;
            this.Q0 = true;
            invalidateSelf();
        }
    }

    @Override // defpackage.dqe
    public final void l(eqe eqeVar) {
        this.R0 = eqeVar;
    }

    @Override // defpackage.ggc
    public final void m(float[] fArr) {
        float[] fArr2 = this.x0;
        if (fArr == null) {
            Arrays.fill(fArr2, 0.0f);
            this.c = false;
        } else {
            ez3.k("radii should have exactly 8 values", fArr.length == 8);
            System.arraycopy(fArr, 0, fArr2, 0, 8);
            this.c = false;
            for (int i = 0; i < 8; i++) {
                this.c |= fArr[i] > 0.0f;
            }
        }
        this.Q0 = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(int i, PorterDuff.Mode mode) {
        this.a.setColorFilter(i, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
