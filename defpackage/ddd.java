package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class ddd extends TextView {
    public final Paint a;
    public final zcd b;
    public boolean c;

    public ddd(Context context) {
        super(context, null);
        Paint paint = new Paint();
        this.a = paint;
        zcd zcdVar = new zcd();
        this.b = zcdVar;
        this.c = true;
        setWillNotDraw(false);
        zcdVar.setCallback(this);
        c9 c9Var = new c9(21);
        wcd wcdVar = (wcd) c9Var.b;
        wcdVar.k = false;
        wcdVar.i = 0.0f;
        s59 s59Var = km4.y0;
        c9Var.s(s59Var.r(this).getText().g);
        s59Var.r(this);
        wcdVar.d = -1;
        c9Var.r();
        c9Var.v(a24.X(360 * dh4.c().getDisplayMetrics().density));
        wcd wcdVarI = c9Var.i();
        zcdVar.b(wcdVarI);
        if (wcdVarI.j) {
            setLayerType(2, paint);
        } else {
            setLayerType(0, null);
        }
    }

    public final void a(boolean z) {
        zcd zcdVar = this.b;
        if (!z) {
            zcdVar.d();
            this.c = false;
            invalidate();
        } else {
            this.c = true;
            if (z) {
                zcdVar.c();
            }
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.c) {
            this.b.draw(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.d();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.b;
    }
}
