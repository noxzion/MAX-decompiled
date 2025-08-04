package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes.dex */
public final class gg1 extends ch {
    public final t97 z0;

    public gg1() {
        this(-1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o(gg1 gg1Var, View view, boolean z) {
        gg1Var.getClass();
        zh1 zh1Var = view instanceof zh1 ? (zh1) view : null;
        if (zh1Var != null) {
            zh1Var.o(z);
        }
        if (z) {
            kjd.j(view, new Rect(0, 0, view.getWidth(), view.getHeight()), 0.0f);
        }
    }

    @Override // defpackage.ch
    public final AnimatorSet l(ViewGroup viewGroup, View view, View view2, boolean z, boolean z2) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (z && view2 != null) {
            p(animatorSet, view2, true);
        } else if (!z && view != null) {
            p(animatorSet, view, false);
        }
        return animatorSet;
    }

    @Override // defpackage.ch
    public final void n(View view) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(AnimatorSet animatorSet, final View view, final boolean z) {
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.addListener(new fg1(this, view, z, view, z, view, z, 0));
        lg7 lg7VarC = hwf.c();
        m81 m81Var = (m81) ((l81) this.z0.getValue());
        m81Var.getClass();
        PointF pointF = m81Var.b;
        final PointF pointF2 = new PointF(pointF.x, pointF.y);
        float f = z ? 0.0f : 1.0f;
        float f2 = z ? 1.0f : 0.0f;
        bg bgVar = new bg("bounds", f);
        boolean z2 = view instanceof zh1;
        zh1 zh1Var = z2 ? (zh1) view : null;
        final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, bgVar, f, f2);
        final zh1 zh1Var2 = zh1Var;
        objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: eg1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                gg1 gg1Var = this;
                long j = gg1Var.o;
                ObjectAnimator objectAnimator = objectAnimatorOfFloat;
                objectAnimator.setDuration(j);
                boolean z3 = z;
                float animatedFraction = z3 ? objectAnimator.getAnimatedFraction() : 1 - objectAnimator.getAnimatedFraction();
                View view2 = view;
                int width = view2.getWidth();
                int height = view2.getHeight();
                PointF pointF3 = pointF2;
                float f3 = pointF3.x;
                float f4 = 1 - animatedFraction;
                float f5 = pointF3.y * f4;
                float fMin = Math.min(f3, f3 * f4);
                float fMin2 = Math.min(pointF3.y, f5);
                float f6 = width * animatedFraction;
                float f7 = height * animatedFraction;
                float f8 = pointF3.x;
                t97 t97Var = gg1Var.z0;
                ((m81) ((l81) t97Var.getValue())).getClass();
                float fMax = Math.max(f8 + a24.X(118 * dh4.c().getDisplayMetrics().density), f6);
                float f9 = pointF3.y;
                ((m81) ((l81) t97Var.getValue())).getClass();
                RectF rectF = new RectF(fMin, fMin2, fMax, Math.max(f9 + a24.X(174 * dh4.c().getDisplayMetrics().density), f7));
                zh1 zh1Var3 = zh1Var2;
                if (zh1Var3 != null) {
                    zh1Var3.d(rectF, z3);
                }
                Rect rect = new Rect();
                rectF.roundOut(rect);
                kjd.j(view2, rect, dh4.c().getDisplayMetrics().density * 20.0f);
            }
        });
        if (z) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, f, f2);
            objectAnimatorOfFloat2.setDuration(50L);
            lg7VarC.add(objectAnimatorOfFloat2);
        }
        lg7VarC.add(objectAnimatorOfFloat);
        zh1 zh1Var3 = z2 ? (zh1) view : null;
        if (zh1Var3 != null) {
            zh1Var3.f(lg7VarC, z, this.o);
        }
        animatorSet.playTogether(hwf.a(lg7VarC));
    }

    public gg1(long j) {
        super(j, 2);
        this.z0 = bh1.a.c();
    }
}
