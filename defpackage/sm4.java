package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class sm4 extends View implements mhe {
    public final Paint a;
    public final RectF b;
    public float c;

    public sm4(Context context) {
        super(context);
        this.a = new Paint();
        this.b = new RectF();
        onThemeChanged(km4.y0.r(this));
        setClickable(false);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 49));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.b;
        float f = this.c;
        canvas.drawRoundRect(rectF, f, f, this.a);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, dh4.c().getDisplayMetrics().density * 40.0f, dh4.c().getDisplayMetrics().density * 4.0f);
        this.c = rectF.centerY();
        setMeasuredDimension((int) rectF.width(), (int) rectF.height());
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.a.setColor(pdaVar.getIcon().g);
    }
}
