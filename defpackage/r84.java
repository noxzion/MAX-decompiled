package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* loaded from: classes.dex */
public final class r84 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ b7c b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ w84 e;

    public r84(w84 w84Var, b7c b7cVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = w84Var;
        this.b = b7cVar;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                this.c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                this.d.setListener(null);
                this.c.setAlpha(1.0f);
                w84 w84Var = this.e;
                w84Var.l();
                b7c b7cVar = this.b;
                w84Var.c(b7cVar);
                w84Var.q.remove(b7cVar);
                w84Var.i();
                break;
            default:
                this.d.setListener(null);
                w84 w84Var2 = this.e;
                b7c b7cVar2 = this.b;
                w84Var2.c(b7cVar2);
                w84Var2.o.remove(b7cVar2);
                w84Var2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.e.getClass();
                break;
            default:
                this.e.getClass();
                break;
        }
    }

    public r84(w84 w84Var, b7c b7cVar, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = w84Var;
        this.b = b7cVar;
        this.c = view;
        this.d = viewPropertyAnimator;
    }
}
