package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class oc0 extends Drawable {
    public final Drawable a;
    public final gz9 b;
    public final Paint c;
    public final t97 d;

    public oc0(Drawable drawable, gz9 gz9Var, Context context, u16 u16Var, u16 u16Var2) {
        this.a = drawable;
        this.b = gz9Var;
        s59 s59Var = km4.y0;
        um4.g(drawable, ((Number) u16Var.invoke(s59Var.n(context).g())).intValue());
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(((Number) u16Var2.invoke(s59Var.n(context).g())).intValue());
        this.c = paint;
        t97 t97VarO = ez3.O(3, new m(16));
        this.d = t97VarO;
        if (gz9Var instanceof fz9) {
            oad.a((Path) t97VarO.getValue(), getBounds());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int iMin = Math.min(getBounds().width(), getBounds().height());
        gz9 gz9Var = this.b;
        boolean z = gz9Var instanceof dz9;
        Paint paint = this.c;
        if (z) {
            canvas.drawCircle(getBounds().exactCenterX(), getBounds().exactCenterY(), getBounds().width() / 2.0f, paint);
        } else if (gz9Var instanceof fz9) {
            canvas.drawPath((Path) this.d.getValue(), paint);
        } else if (!hhd.f(gz9Var, ez9.a)) {
            throw new NoWhenBranchMatchedException();
        }
        int i = mz9.O0;
        int iQ = pfa.q(iMin);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, iQ, iQ);
        canvas.save();
        float f = iQ / 2.0f;
        canvas.translate(getBounds().exactCenterX() - f, getBounds().exactCenterY() - f);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        if (this.b instanceof fz9) {
            oad.a((Path) this.d.getValue(), rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
