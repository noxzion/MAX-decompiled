package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* loaded from: classes.dex */
public final class o75 extends AnimatorListenerAdapter implements zqe {
    public final View a;
    public boolean b = false;

    public o75(View view) {
        this.a = view;
    }

    @Override // defpackage.zqe
    public final void a(cre creVar) {
    }

    @Override // defpackage.zqe
    public final void b() {
        float transitionAlpha;
        View view = this.a;
        if (view.getVisibility() == 0) {
            py1 py1Var = ocf.a;
            transitionAlpha = view.getTransitionAlpha();
        } else {
            transitionAlpha = 0.0f;
        }
        view.setTag(job.transition_pause_alpha, Float.valueOf(transitionAlpha));
    }

    @Override // defpackage.zqe
    public final void c(cre creVar) {
    }

    @Override // defpackage.zqe
    public final void d(cre creVar) {
    }

    @Override // defpackage.zqe
    public final void f() {
        this.a.setTag(job.transition_pause_alpha, null);
    }

    @Override // defpackage.zqe
    public final void g(cre creVar) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        py1 py1Var = ocf.a;
        this.a.setTransitionAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.b = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        boolean z2 = this.b;
        View view = this.a;
        if (z2) {
            view.setLayerType(0, null);
        }
        if (z) {
            return;
        }
        py1 py1Var = ocf.a;
        view.setTransitionAlpha(1.0f);
    }
}
