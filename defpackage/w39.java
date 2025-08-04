package defpackage;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* loaded from: classes.dex */
public final class w39 extends Drawable implements Animatable {
    public final ObjectAnimator X;
    public final bg Y;
    public final ObjectAnimator Z;
    public final Context a;
    public final t97 b = ez3.O(3, new qk8(5, this));
    public final t97 c;
    public final hg o;
    public final Path w0;
    public float x0;

    public w39(Context context) {
        final int i = 0;
        final int i2 = 1;
        this.a = context;
        this.c = ez3.O(3, new m29(i2));
        hg hgVar = new hg("waveX", 0);
        this.o = hgVar;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt((Object) null, hgVar, 0, getBounds().width());
        objectAnimatorOfInt.setDuration(1000L);
        objectAnimatorOfInt.setRepeatCount(-1);
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        objectAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: v39
            public final /* synthetic */ w39 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i) {
                    case 0:
                        this.b.invalidateSelf();
                        break;
                    default:
                        w39 w39Var = this.b;
                        w39Var.a(w39Var.w0);
                        w39Var.invalidateSelf();
                        break;
                }
            }
        });
        this.X = objectAnimatorOfInt;
        bg bgVar = new bg("volume", 0.0f);
        this.Y = bgVar;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, bgVar, 0.0f, 0.7f);
        objectAnimatorOfFloat.setDuration(150L);
        objectAnimatorOfFloat.setRepeatCount(0);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: v39
            public final /* synthetic */ w39 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i2) {
                    case 0:
                        this.b.invalidateSelf();
                        break;
                    default:
                        w39 w39Var = this.b;
                        w39Var.a(w39Var.w0);
                        w39Var.invalidateSelf();
                        break;
                }
            }
        });
        this.Z = objectAnimatorOfFloat;
        this.w0 = new Path();
        this.x0 = 0.7f;
    }

    public final void a(Path path) {
        float fWidth = getBounds().width();
        float fHeight = getBounds().height();
        float f = fHeight - (this.Y.a * fHeight);
        float f2 = 4;
        float fX = f + (a24.X(dh4.c().getDisplayMetrics().density * f2) / 2);
        path.rewind();
        path.moveTo(0.0f, fX);
        float f3 = fWidth / 3.0f;
        path.cubicTo(f3, f + (a24.X(dh4.c().getDisplayMetrics().density * f2) / 2), f3 * 2, f, fWidth, f + (a24.X(f2 * dh4.c().getDisplayMetrics().density) / 2));
        path.lineTo(fWidth, fHeight);
        path.lineTo(0.0f, fHeight);
        path.lineTo(0.0f, fX);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(new RectF(getBounds()), null);
        ((Drawable) this.b.getValue()).draw(canvas);
        hg hgVar = this.o;
        canvas.translate(-hgVar.a, 0.0f);
        Path path = this.w0;
        t97 t97Var = this.c;
        canvas.drawPath(path, (Paint) t97Var.getValue());
        canvas.translate(((Drawable) r1.getValue()).getIntrinsicWidth(), 0.0f);
        canvas.drawPath(path, (Paint) t97Var.getValue());
        canvas.translate(hgVar.a - ((Drawable) r1.getValue()).getIntrinsicWidth(), 0.0f);
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return getBounds().height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return getBounds().width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.X.isRunning() || this.Z.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        ((Drawable) this.b.getValue()).setBounds(rect);
        this.X.setValues(PropertyValuesHolder.ofInt(this.o, 0, rect.width()));
        a(this.w0);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.X.start();
        this.Z.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.X.cancel();
        this.Z.cancel();
    }
}
