package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.transition.ChangeBounds;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.transition.TransitionValues;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class nn4 extends Transition {
    public final ilc a;
    public final ilc b;
    public final PointF c = null;
    public final PointF o = null;

    public nn4(fja fjaVar, fja fjaVar2) {
        this.a = fjaVar;
        this.b = fjaVar2;
    }

    public static void a(TransitionValues transitionValues) {
        if (transitionValues.view instanceof a76) {
            transitionValues.values.put("draweeTransition:bounds", new Rect(0, 0, transitionValues.view.getWidth(), transitionValues.view.getHeight()));
        }
    }

    public static TransitionSet b(fja fjaVar, fja fjaVar2) {
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(new ChangeBounds());
        transitionSet.addTransition(new nn4(fjaVar, fjaVar2));
        return transitionSet;
    }

    @Override // android.transition.Transition
    public final void captureEndValues(TransitionValues transitionValues) {
        a(transitionValues);
    }

    @Override // android.transition.Transition
    public final void captureStartValues(TransitionValues transitionValues) {
        a(transitionValues);
    }

    @Override // android.transition.Transition
    public final Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues != null && transitionValues2 != null) {
            Rect rect = (Rect) transitionValues.values.get("draweeTransition:bounds");
            Rect rect2 = (Rect) transitionValues2.values.get("draweeTransition:bounds");
            if (rect != null && rect2 != null) {
                ilc ilcVar = this.a;
                ilc ilcVar2 = this.b;
                if (ilcVar == ilcVar2 && this.c == this.o) {
                    return null;
                }
                a76 a76Var = (a76) transitionValues.view;
                hlc hlcVar = new hlc((fja) ilcVar, (fja) ilcVar2, rect, rect2);
                ((y66) a76Var.getHierarchy()).h(hlcVar);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(new ti0(3, hlcVar));
                valueAnimatorOfFloat.addListener(new eh(this, a76Var, false, 3));
                return valueAnimatorOfFloat;
            }
        }
        return null;
    }
}
