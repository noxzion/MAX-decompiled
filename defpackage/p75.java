package defpackage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class p75 extends fdf {
    public p75(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.V0 = i;
    }

    public static float W(mre mreVar, float f) {
        Float f2;
        return (mreVar == null || (f2 = (Float) mreVar.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // defpackage.fdf
    public final ObjectAnimator T(ViewGroup viewGroup, View view, mre mreVar, mre mreVar2) {
        py1 py1Var = ocf.a;
        return V(view, W(mreVar, 0.0f), 1.0f);
    }

    @Override // defpackage.fdf
    public final ObjectAnimator U(ViewGroup viewGroup, View view, mre mreVar, mre mreVar2) {
        py1 py1Var = ocf.a;
        ObjectAnimator objectAnimatorV = V(view, W(mreVar, 1.0f), 0.0f);
        if (objectAnimatorV == null) {
            view.setTransitionAlpha(W(mreVar2, 1.0f));
        }
        return objectAnimatorV;
    }

    public final ObjectAnimator V(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        py1 py1Var = ocf.a;
        view.setTransitionAlpha(f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, ocf.a, f2);
        o75 o75Var = new o75(view);
        objectAnimatorOfFloat.addListener(o75Var);
        t().a(o75Var);
        return objectAnimatorOfFloat;
    }

    @Override // defpackage.cre
    public final void i(mre mreVar) {
        fdf.R(mreVar);
        int i = job.transition_pause_alpha;
        View view = mreVar.b;
        Float fValueOf = (Float) view.getTag(i);
        if (fValueOf == null) {
            if (view.getVisibility() == 0) {
                py1 py1Var = ocf.a;
                fValueOf = Float.valueOf(view.getTransitionAlpha());
            } else {
                fValueOf = Float.valueOf(0.0f);
            }
        }
        mreVar.a.put("android:fade:transitionAlpha", fValueOf);
    }
}
