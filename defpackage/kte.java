package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* loaded from: classes2.dex */
public final class kte extends Drawable implements Animatable, mhe {
    public boolean B0;
    public float C0;
    public int Y;
    public int Z;
    public final u16 a;
    public float w0;
    public float x0;
    public float y0;
    public float z0;
    public final int b = 3;
    public final Paint c = new Paint(1);
    public int o = 255;
    public final Rect X = new Rect();
    public final lde A0 = new lde(6, this);

    public kte(pda pdaVar, u16 u16Var) {
        this.a = u16Var;
        onThemeChanged(pdaVar);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i = 0;
        while (true) {
            if (i >= this.b) {
                break;
            }
            int i2 = bounds.left;
            int i3 = this.Y;
            int i4 = (i3 * i) + i2;
            Rect rect = this.X;
            rect.left = i4;
            int i5 = bounds.top;
            rect.top = i5;
            rect.right = i4 + i3;
            rect.bottom = i5 + this.Z;
            float f = 2;
            float fSin = (((float) Math.sin(this.C0 + ((r2 - i) + 1))) + 1) / f;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            float f2 = this.w0;
            float f3 = (((this.x0 - f2) * fSin) + f2) / f;
            float f4 = this.y0;
            float f5 = (((this.z0 - f4) * fSin) + f4) * (this.o / 255.0f);
            Paint paint = this.c;
            paint.setAlpha((int) (f5 * 255));
            canvas.drawCircle(fExactCenterX, fExactCenterY, f3, paint);
            i++;
        }
        if (this.B0) {
            this.C0 += 0.1f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.B0;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Rect bounds = getBounds();
        this.Y = bounds.width() / this.b;
        int iHeight = bounds.height();
        this.Z = iHeight;
        float fMin = Math.min(this.Y, iHeight);
        this.w0 = 0.44f * fMin;
        this.x0 = fMin * 0.66f;
        this.y0 = 0.4f;
        this.z0 = 1.0f;
        invalidateSelf();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        int iIntValue = ((Number) this.a.invoke(pdaVar)).intValue();
        int iAlpha = Color.alpha(iIntValue);
        Paint paint = this.c;
        if (iIntValue == paint.getColor() && this.o == iAlpha) {
            return;
        }
        paint.setColor(iIntValue);
        setAlpha(iAlpha);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.o != i) {
            this.o = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.c;
        if (hhd.f(colorFilter, paint.getColorFilter())) {
            return;
        }
        paint.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        if (z) {
            start();
        } else {
            stop();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.B0) {
            return;
        }
        this.B0 = true;
        scheduleSelf(this.A0, SystemClock.uptimeMillis() + 8);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.B0) {
            this.B0 = false;
            unscheduleSelf(this.A0);
            this.C0 = 0.0f;
        }
    }
}
