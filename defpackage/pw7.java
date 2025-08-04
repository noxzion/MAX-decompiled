package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class pw7 extends ch {
    public final int A0;
    public final int z0;

    public pw7() {
        this(0);
    }

    public static ObjectAnimator p(View view, float f, float f2) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, scaleX * f, scaleX * f2), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, f * scaleY, f2 * scaleY));
        objectAnimatorOfPropertyValuesHolder.addListener(new ow7(view, scaleX, scaleY));
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static ObjectAnimator q(View view, float f, float f2, float f3) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f, f2));
        objectAnimatorOfPropertyValuesHolder.addListener(new nw7(view, f3, 2));
        return objectAnimatorOfPropertyValuesHolder;
    }

    @Override // defpackage.wr3
    public final wr3 b() {
        return new pw7(this.z0, null);
    }

    @Override // defpackage.ch
    public final AnimatorSet l(ViewGroup viewGroup, View view, View view2, boolean z, boolean z2) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new p85());
        if (view2 != null) {
            float alpha = view2.getAlpha() == 0.0f ? 1.0f : view2.getAlpha();
            animatorSet.play(o(view2, 0.0f, alpha, 0.35f, 1.0f, alpha));
        }
        if (view != null && (!z || this.y0)) {
            float alpha2 = view.getAlpha() == 0.0f ? 1.0f : view.getAlpha();
            animatorSet.play(o(view, alpha2, 0.0f, 0.0f, 0.35f, alpha2));
        }
        int iT = hr1.t(this.z0);
        if (iT == 0) {
            int i = this.A0;
            if (z) {
                if (view2 != null) {
                    animatorSet.play(q(view2, view2.getTranslationX() + i, view2.getTranslationX(), view2.getTranslationX()));
                }
                if (view != null) {
                    animatorSet.play(q(view, view.getTranslationX(), view.getTranslationX() - i, view.getTranslationX()));
                }
            } else {
                if (view2 != null) {
                    animatorSet.play(q(view2, view2.getTranslationX() - i, view2.getTranslationX(), view2.getTranslationX()));
                }
                if (view != null) {
                    animatorSet.play(q(view, view.getTranslationX(), view.getTranslationX() + i, view.getTranslationX()));
                }
            }
        } else {
            if (iT != 1) {
                throw new NoWhenBranchMatchedException();
            }
            if (z) {
                if (view2 != null) {
                    animatorSet.play(p(view2, 0.8f, 1.0f));
                }
                if (view != null) {
                    animatorSet.play(p(view, 1.0f, 1.1f));
                }
            } else {
                if (view2 != null) {
                    animatorSet.play(p(view2, 1.1f, 1.0f));
                }
                if (view != null) {
                    animatorSet.play(p(view, 1.0f, 0.8f));
                }
            }
        }
        return animatorSet;
    }

    @Override // defpackage.ch
    public final void n(View view) {
        view.setAlpha(1.0f);
    }

    public final ValueAnimator o(final View view, final float f, final float f2, final float f3, final float f4, float f5) {
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mw7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimatorOfFloat.getAnimatedValue()).floatValue();
                float f6 = f3;
                float f7 = f;
                if (fFloatValue >= f6) {
                    float f8 = f4;
                    float f9 = f2;
                    if (fFloatValue > f8) {
                        f7 = f9;
                    } else {
                        this.getClass();
                        f7 += (f9 - f7) * ((fFloatValue - f6) / (f8 - f6));
                    }
                }
                view.setAlpha(f7);
            }
        });
        valueAnimatorOfFloat.addListener(new nw7(view, f5, 1));
        valueAnimatorOfFloat.addListener(new nw7(view, f5, 0));
        return valueAnimatorOfFloat;
    }

    public /* synthetic */ pw7(int i) {
        this(1, null);
    }

    public pw7(int i, hr1 hr1Var) {
        super(300L, 2);
        this.z0 = i;
        this.A0 = a24.X(30 * dh4.c().getDisplayMetrics().density);
    }
}
