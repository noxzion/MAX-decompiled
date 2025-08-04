package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import one.me.android.root.RootController;

/* loaded from: classes.dex */
public final class hfc extends AnimatorListenerAdapter {
    public final /* synthetic */ bi1 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ RootController c;

    public hfc(bi1 bi1Var, boolean z, RootController rootController) {
        this.a = bi1Var;
        this.b = z;
        this.c = rootController;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        k77[] k77VarArr = RootController.x0;
        this.c.q0(this.b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        k77[] k77VarArr = RootController.x0;
        this.c.q0(this.b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        boolean z = this.b;
        bi1 bi1Var = this.a;
        if (bi1Var != null) {
            bi1Var.b(z);
        }
        k77[] k77VarArr = RootController.x0;
        RootController rootController = this.c;
        rootController.t0().setTranslationY(0.0f);
        rootController.u0(z);
    }
}
