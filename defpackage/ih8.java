package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class ih8 extends View implements mhe {
    public final int a;
    public final int b;
    public final float c;
    public final Drawable o;
    public final t97 w0;

    public ih8(Context context) {
        super(context);
        int iX = a24.X(16 * dh4.c().getDisplayMetrics().density);
        this.a = a24.X(2 * dh4.c().getDisplayMetrics().density);
        this.b = a24.X(6 * dh4.c().getDisplayMetrics().density);
        this.c = dh4.c().getDisplayMetrics().density * 16.0f;
        Drawable drawableB = gq3.b(getContext(), phc.R);
        drawableB.setBounds(0, 0, iX, iX);
        drawableB.setTint(getDrawableColor());
        this.o = drawableB;
        this.w0 = ez3.O(3, new ib7(23));
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        setTranslationZ(Float.MAX_VALUE);
    }

    private final int getBackgroundColor() {
        km4.y0.r(this).a().o().a.getClass();
        return 1543503872;
    }

    private final Paint getBackgroundPaint() {
        return (Paint) this.w0.getValue();
    }

    private final int getDrawableColor() {
        km4.y0.r(this).a().o().c.getClass();
        return -1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        getBackgroundPaint().setColor(getBackgroundColor());
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float f = this.c;
        canvas.drawRoundRect(0.0f, 0.0f, measuredWidth, measuredHeight, f, f, getBackgroundPaint());
        float f2 = this.b;
        float f3 = this.a;
        int iSave = canvas.save();
        canvas.translate(f2, f3);
        try {
            this.o.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Drawable drawable = this.o;
        setMeasuredDimension((this.b * 2) + drawable.getBounds().width(), (this.a * 2) + drawable.getBounds().height());
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.o.setTint(getDrawableColor());
    }
}
