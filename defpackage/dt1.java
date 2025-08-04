package defpackage;

import android.animation.ArgbEvaluator;
import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* loaded from: classes2.dex */
public final class dt1 extends View {
    public static final /* synthetic */ k77[] A0;
    public static final float B0;
    public static final float C0;
    public static final float D0;
    public static final float E0;
    public static final float F0;
    public static final float G0;
    public final yj a;
    public final ArgbEvaluator b;
    public final FloatEvaluator c;
    public ValueAnimator o;
    public final Paint w0;
    public final Paint x0;
    public float y0;
    public float z0;

    static {
        hc9 hc9Var = new hc9(dt1.class, "type", "getType()Lone/me/sdk/gallery/view/quickcamera/CameraCentralButton$Type;");
        m7c.a.getClass();
        A0 = new k77[]{hc9Var};
        float f = dh4.c().getDisplayMetrics().density * 4.0f;
        B0 = f;
        C0 = f / 2;
        D0 = dh4.c().getDisplayMetrics().density * 4.0f;
        E0 = dh4.c().getDisplayMetrics().density * 8.0f;
        F0 = dh4.c().getDisplayMetrics().density * 4.0f;
        G0 = dh4.c().getDisplayMetrics().density * 14.0f;
    }

    public dt1(Context context) {
        super(context, null);
        this.a = new yj(this);
        this.b = new ArgbEvaluator();
        this.c = new FloatEvaluator();
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(B0);
        this.w0 = paint;
        Paint paint2 = new Paint();
        km4.y0.r(this);
        paint2.setColor(1308622847);
        this.x0 = paint2;
        this.y0 = D0;
    }

    public final ct1 getType() {
        k77 k77Var = A0[0];
        return (ct1) this.a.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth() / 2.0f;
        canvas.drawCircle(width, width, width - C0, this.w0);
        float f = B0 + this.y0;
        float fFloatValue = this.c.evaluate(this.z0, (Number) Float.valueOf(1.0f), (Number) Float.valueOf(0.5f)).floatValue() * ((getWidth() - f) / 2);
        canvas.drawRoundRect(f, f, getWidth() - f, getHeight() - f, fFloatValue, fFloatValue, this.x0);
        super.onDraw(canvas);
    }

    public final void setType(ct1 ct1Var) {
        this.a.o1(this, A0[0], ct1Var);
    }
}
