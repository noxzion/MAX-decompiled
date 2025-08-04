package defpackage;

import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class lt1 extends FrameLayout {
    public static final /* synthetic */ int E0 = 0;
    public int A0;
    public final lme B0;
    public kt1 C0;
    public boolean D0;
    public vkb a;
    public ValueAnimator b;
    public final IntEvaluator c;
    public final FloatEvaluator o;
    public int w0;
    public int x0;
    public float y0;
    public int z0;

    public lt1(Context context) {
        super(context, null, 0, 0);
        this.c = new IntEvaluator();
        this.o = new FloatEvaluator();
        lme lmeVar = new lme();
        lmeVar.a = 0;
        lmeVar.b = 0;
        this.B0 = lmeVar;
        setOutlineProvider(lmeVar);
    }

    public static final void b(lt1 lt1Var, int i, int i2, int i3, int i4, float f, float f2, int i5, int i6, int i7, int i8, float f3) {
        Integer numEvaluate = lt1Var.c.evaluate(f3, Integer.valueOf(i), Integer.valueOf(i2));
        IntEvaluator intEvaluator = lt1Var.c;
        Integer numEvaluate2 = intEvaluator.evaluate(f3, Integer.valueOf(i3), Integer.valueOf(i4));
        Float fEvaluate = lt1Var.o.evaluate(f3, (Number) Float.valueOf(f), (Number) Float.valueOf(f2));
        Integer numEvaluate3 = intEvaluator.evaluate(f3, Integer.valueOf(i5), Integer.valueOf(i6));
        Integer numEvaluate4 = intEvaluator.evaluate(f3, Integer.valueOf(i7), Integer.valueOf(i8));
        lt1Var.getLayoutParams().width = numEvaluate.intValue();
        lt1Var.getLayoutParams().height = numEvaluate2.intValue();
        lt1Var.setLayoutParams(lt1Var.getLayoutParams());
        lt1Var.setTranslationY(fEvaluate.floatValue());
        int iIntValue = numEvaluate3.intValue();
        lme lmeVar = lt1Var.B0;
        lmeVar.a = iIntValue;
        lmeVar.b = numEvaluate4.intValue();
        lt1Var.invalidateOutline();
    }

    public final void a(boolean z, boolean z2) {
        if (this.D0 == z) {
            return;
        }
        this.D0 = z;
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        vkb vkbVar = this.a;
        if (vkbVar == null) {
            vkbVar = null;
        }
        boolean z3 = this.D0;
        if (vkbVar.b != z3) {
            vkbVar.b = z3;
            ValueAnimator valueAnimator2 = vkbVar.c;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            final float alpha = vkbVar.z0.getAlpha();
            final float f = z3 ? 0.0f : 1.0f;
            final float alpha2 = vkbVar.H0.getAlpha();
            final float f2 = z3 ? 1.0f : 0.0f;
            if (z2) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                vkbVar.c = valueAnimatorOfFloat;
                final vkb vkbVar2 = vkbVar;
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rkb
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        vkb.b(vkbVar2, alpha, f, alpha2, f2, ((Float) valueAnimator3.getAnimatedValue()).floatValue());
                    }
                });
                valueAnimatorOfFloat.setStartDelay(z3 ? 50L : 0L);
                valueAnimatorOfFloat.setDuration(150L);
                valueAnimatorOfFloat.start();
            } else {
                vkb.b(vkbVar, alpha, f, alpha2, f2, 1.0f);
            }
        }
        final int measuredWidth = getMeasuredWidth();
        final int measuredHeight = getMeasuredHeight();
        final int measuredWidth2 = this.D0 ? jjd.n(this).getMeasuredWidth() : this.w0;
        final int measuredHeight2 = this.D0 ? jjd.n(this).getMeasuredHeight() : this.x0;
        final float translationY = getTranslationY();
        boolean z4 = this.D0;
        float f3 = z4 ? 0.0f : this.y0;
        lme lmeVar = this.B0;
        final int i = lmeVar.a;
        int i2 = z4 ? 0 : this.z0;
        final int i3 = lmeVar.b;
        final int i4 = z4 ? 0 : this.A0;
        if (!z2) {
            b(this, measuredWidth, measuredWidth2, measuredHeight, measuredHeight2, translationY, f3, i, i2, i3, i4, 1.0f);
            return;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.b = valueAnimatorOfFloat2;
        final float f4 = f3;
        final int i5 = i2;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jt1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                lt1.b(this.a, measuredWidth, measuredWidth2, measuredHeight, measuredHeight2, translationY, f4, i, i5, i3, i4, ((Float) valueAnimator3.getAnimatedValue()).floatValue());
            }
        });
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.start();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof vkb)) {
            throw new IllegalArgumentException("child must be QuickCameraView instance".toString());
        }
        super.addView(view, layoutParams);
    }

    public final kt1 getListener() {
        return this.C0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.D0;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        lme lmeVar = this.B0;
        boolean z = y <= ((float) lmeVar.a);
        boolean z2 = motionEvent.getY() >= ((float) (getMeasuredHeight() - lmeVar.b));
        if (this.D0 || !(z || z2)) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final void setListener(kt1 kt1Var) {
        this.C0 = kt1Var;
    }

    public final void setPreviewTranslationY(float f) {
        this.y0 = f;
        if (this.D0) {
            return;
        }
        setTranslationY(f);
    }
}
