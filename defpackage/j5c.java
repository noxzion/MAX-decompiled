package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.animation.LinearInterpolator;

/* loaded from: classes.dex */
public final class j5c extends Drawable implements Animatable {
    public final t97 X;
    public final t97 Y;
    public final hg a;
    public final ObjectAnimator b;
    public final hg c;
    public final ObjectAnimator o;

    public j5c() {
        hg hgVar = new hg("bgAlpha", 255);
        this.a = hgVar;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt((Object) null, hgVar, 255, 128, 255);
        objectAnimatorOfInt.setDuration(2000L);
        objectAnimatorOfInt.setRepeatCount(-1);
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        final int i = 0;
        objectAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: i5c
            public final /* synthetic */ j5c b;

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
                        this.b.invalidateSelf();
                        break;
                }
            }
        });
        this.b = objectAnimatorOfInt;
        hg hgVar2 = new hg("indicatorAlpha", 255);
        this.c = hgVar2;
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt((Object) null, hgVar2, 255, 0, 255);
        objectAnimatorOfInt2.setDuration(2000L);
        objectAnimatorOfInt2.setRepeatCount(-1);
        objectAnimatorOfInt2.setInterpolator(new LinearInterpolator());
        final int i2 = 1;
        objectAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: i5c
            public final /* synthetic */ j5c b;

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
                        this.b.invalidateSelf();
                        break;
                }
            }
        });
        this.o = objectAnimatorOfInt2;
        this.X = ez3.O(3, new k6b(25));
        this.Y = ez3.O(3, new k6b(26));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        t97 t97Var = this.X;
        ((ShapeDrawable) t97Var.getValue()).setAlpha(this.a.a);
        ((ShapeDrawable) t97Var.getValue()).draw(canvas);
        int iWidth = getBounds().width() / 2;
        t97 t97Var2 = this.Y;
        float fWidth = iWidth - (((ShapeDrawable) t97Var2.getValue()).getBounds().width() / 2);
        float fHeight = (getBounds().height() / 2) - (((ShapeDrawable) t97Var2.getValue()).getBounds().height() / 2);
        int iSave = canvas.save();
        canvas.translate(fWidth, fHeight);
        try {
            ((ShapeDrawable) t97Var2.getValue()).setAlpha(this.c.a);
            ((ShapeDrawable) t97Var2.getValue()).draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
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
        return this.b.isRunning() || this.o.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        ((ShapeDrawable) this.X.getValue()).setBounds(0, 0, rect.width(), rect.height());
        int iMin = Math.min(rect.height(), rect.width()) / 3;
        ((ShapeDrawable) this.Y.getValue()).setBounds(0, 0, iMin, iMin);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.b.start();
        this.o.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.b.cancel();
        this.o.cancel();
    }
}
