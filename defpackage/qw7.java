package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public final class qw7 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ rw7 c;

    public qw7(rw7 rw7Var, boolean z, int i) {
        this.c = rw7Var;
        this.a = z;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        rw7 rw7Var = this.c;
        rw7Var.b.setTranslationX(0.0f);
        rw7Var.a(0.0f, this.a, this.b);
    }
}
