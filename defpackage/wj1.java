package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes.dex */
public final class wj1 extends ch {
    public final t97 z0;

    public wj1() {
        this(-1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o(wj1 wj1Var, View view, boolean z) {
        wj1Var.getClass();
        bi1 bi1Var = view instanceof bi1 ? (bi1) view : null;
        if (bi1Var != null) {
            bi1Var.a(z);
        }
        if (z) {
            view.setClipToOutline(true);
            kjd.j(view, new Rect(0, 0, view.getWidth(), view.getHeight()), dh4.c().getDisplayMetrics().density * 0.0f);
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
    public final void p(AnimatorSet animatorSet, View view, boolean z) {
        int height;
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.addListener(new fg1(this, view, z, view, z, view, z, 1));
        lg7 lg7VarC = hwf.c();
        if (z) {
            ((m81) ((l81) this.z0.getValue())).getClass();
            height = a24.X(174 * dh4.c().getDisplayMetrics().density);
        } else {
            height = view.getHeight();
        }
        int height2 = z ? view.getHeight() : 0;
        hg hgVar = new hg("bounds", height);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt((Object) null, hgVar, height, height2);
        objectAnimatorOfInt.addUpdateListener(new pg(view, hgVar, 2));
        lg7VarC.add(objectAnimatorOfInt);
        bi1 bi1Var = view instanceof bi1 ? (bi1) view : null;
        if (bi1Var != null) {
            bi1Var.h(lg7VarC, z, this.o);
        }
        animatorSet.playTogether(hwf.a(lg7VarC));
    }

    public wj1(long j) {
        super(j, 2);
        this.z0 = bh1.a.c();
    }
}
