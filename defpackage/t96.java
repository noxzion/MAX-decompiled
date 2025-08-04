package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.widget.ImageView;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;

/* loaded from: classes2.dex */
public final class t96 extends ImageView {
    public final Paint a;
    public LinearGradient b;
    public final Matrix c;
    public s96 o;
    public float w0;
    public ValueAnimator x0;

    public t96(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        this.a = paint;
        this.c = new Matrix();
        this.o = new s96(-1, 7000L, CallsAudioManagerV3Impl.USED_DEVICE_RECOVER_TIMEOUT_MS, 15.0f, 48);
    }

    public final void a() {
        this.w0 = -getWidth();
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        s96 s96Var = this.o;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-getWidth(), (getWidth() * s96Var.e) + getWidth());
        valueAnimatorOfFloat.setDuration(s96Var.c);
        valueAnimatorOfFloat.setStartDelay(s96Var.b);
        valueAnimatorOfFloat.setRepeatCount(s96Var.a);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.addUpdateListener(new c00(9, this));
        valueAnimatorOfFloat.start();
        this.x0 = valueAnimatorOfFloat;
    }

    public final s96 getAnimConfig() {
        return this.o;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.onDraw(canvas);
        Matrix matrix = this.c;
        matrix.reset();
        matrix.setRotate(this.o.d, getWidth() / 2.0f, getHeight() / 2.0f);
        matrix.postTranslate(this.w0, 0.0f);
        LinearGradient linearGradient = this.b;
        if (linearGradient != null) {
            linearGradient.setLocalMatrix(matrix);
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, i * this.o.e, 0.0f, new int[]{0, n1g.c0(-1, 0.3f), 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.b = linearGradient;
        this.a.setShader(linearGradient);
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.setFloatValues(-getWidth(), (getWidth() * this.o.e) + getWidth());
        }
        this.w0 = -getWidth();
    }

    public final void setAnimConfig(s96 s96Var) {
        this.o = s96Var;
    }
}
