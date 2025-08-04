package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class gkd extends Drawable implements Animatable, mhe {
    public int X;
    public int Y;
    public final u16 a;
    public boolean w0;
    public float x0;
    public final Integer[] b = {3, 1, 2};
    public final Paint c = new Paint(1);
    public final RectF o = new RectF();
    public final vp6 Z = new vp6(27, this);

    public gkd(pda pdaVar, hd1 hd1Var) {
        this.a = hd1Var;
        onThemeChanged(pdaVar);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float fWidth = bounds.width() / 2.0f;
        float fHeight = bounds.height() / 2.0f;
        int i = this.X;
        Integer[] numArr = this.b;
        float f = 2;
        float length = fWidth - ((((numArr.length - 1) * a24.X(dh4.c().getDisplayMetrics().density * f)) + (i * numArr.length)) / 2);
        int length2 = numArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length2) {
            int i4 = i3 + 1;
            int iIntValue = numArr[i2].intValue();
            RectF rectF = this.o;
            float fX = ((a24.X(dh4.c().getDisplayMetrics().density * f) + this.X) * i3) + length;
            rectF.left = fX;
            int i5 = this.Y;
            rectF.top = fHeight - (i5 / 2);
            rectF.right = fX + this.X;
            rectF.bottom = (i5 / 2) + fHeight;
            float fHeight2 = rectF.height() * Math.max(0.3f, (((float) Math.sin(this.x0 + ((numArr.length - iIntValue) + 1))) + 1) / f);
            canvas.drawRoundRect(rectF.left, fHeight - fHeight2, rectF.right, fHeight + fHeight2, dh4.c().getDisplayMetrics().density * 4.0f, dh4.c().getDisplayMetrics().density * 4.0f, this.c);
            i2++;
            i3 = i4;
        }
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
        return this.w0;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        int iWidth = getBounds().width();
        int iX = a24.X(2 * dh4.c().getDisplayMetrics().density);
        Integer[] numArr = this.b;
        this.X = (int) (((iWidth - ((numArr.length - 1) * iX)) / numArr.length) * 0.5f);
        this.Y = (int) (r5.height() * 0.3f);
        invalidateSelf();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.c.setColor(((Number) this.a.invoke(qda.a)).intValue());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.setColorFilter(colorFilter);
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
        if (this.w0) {
            return;
        }
        this.w0 = true;
        scheduleSelf(this.Z, SystemClock.uptimeMillis() + 3);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.w0) {
            this.w0 = false;
            unscheduleSelf(this.Z);
        }
    }
}
