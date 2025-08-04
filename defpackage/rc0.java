package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class rc0 extends Drawable implements mhe {
    public final Paint X;
    public final t97 Y;
    public final Drawable a;
    public final gz9 b;
    public final u16 c;
    public final u16 o;

    public rc0(Drawable drawable, gz9 gz9Var, pda pdaVar, u16 u16Var, u16 u16Var2) {
        Paint paint;
        this.a = drawable;
        this.b = gz9Var;
        this.c = u16Var;
        this.o = u16Var2;
        if (u16Var2 != null) {
            paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(((Number) u16Var2.invoke(pdaVar)).intValue());
        } else {
            paint = null;
        }
        this.X = paint;
        t97 t97VarO = ez3.O(3, new m(17));
        this.Y = t97VarO;
        if ((gz9Var instanceof fz9) && paint != null) {
            oad.a((Path) t97VarO.getValue(), getBounds());
        }
        if (u16Var != null) {
            um4.g(drawable, ((Number) u16Var.invoke(pdaVar)).intValue());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint = this.X;
        if (paint != null) {
            gz9 gz9Var = this.b;
            if (gz9Var instanceof dz9) {
                canvas.drawCircle(getBounds().exactCenterX(), getBounds().exactCenterY(), getBounds().width() / 2.0f, paint);
            } else if (gz9Var instanceof fz9) {
                canvas.drawPath((Path) this.Y.getValue(), paint);
            } else if (!hhd.f(gz9Var, ez9.a)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        Drawable drawable = this.a;
        float fWidth = drawable.getBounds().width() / 2.0f;
        float fExactCenterX = getBounds().exactCenterX() - fWidth;
        float fExactCenterY = getBounds().exactCenterY() - fWidth;
        int iSave = canvas.save();
        canvas.translate(fExactCenterX, fExactCenterY);
        try {
            drawable.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        gz9 gz9Var = this.b;
        boolean z = gz9Var instanceof fz9;
        Drawable drawable = this.a;
        Paint paint = this.X;
        if (z) {
            oad.a((Path) this.Y.getValue(), rect);
        } else if (gz9Var instanceof ez9) {
            int iMin = Math.min(rect.width(), rect.height());
            if (paint != null) {
                int i = mz9.O0;
                iMin = pfa.q(iMin);
            }
            drawable.setBounds(0, 0, iMin, iMin);
        }
        int iMin2 = Math.min(rect.width(), rect.height());
        if (paint != null) {
            int i2 = mz9.O0;
            iMin2 = pfa.q(iMin2);
        }
        drawable.setBounds(0, 0, iMin2, iMin2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        u16 u16Var;
        Paint paint = this.X;
        if (paint != null && (u16Var = this.o) != null) {
            paint.setColor(((Number) u16Var.invoke(pdaVar)).intValue());
        }
        Drawable drawable = this.a;
        u16 u16Var2 = this.c;
        if (u16Var2 != null) {
            um4.g(drawable, ((Number) u16Var2.invoke(pdaVar)).intValue());
        }
        if (paint == null && u16Var2 == null) {
            mhe mheVar = drawable instanceof mhe ? (mhe) drawable : null;
            if (mheVar != null) {
                mheVar.onThemeChanged(pdaVar);
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
