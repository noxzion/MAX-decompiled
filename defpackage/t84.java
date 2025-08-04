package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* loaded from: classes.dex */
public final class t84 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ u84 b;
    public final /* synthetic */ ViewPropertyAnimator c;
    public final /* synthetic */ View d;
    public final /* synthetic */ w84 e;

    public /* synthetic */ t84(w84 w84Var, u84 u84Var, ViewPropertyAnimator viewPropertyAnimator, View view, int i) {
        this.a = i;
        this.e = w84Var;
        this.b = u84Var;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                this.c.setListener(null);
                View view = this.d;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                u84 u84Var = this.b;
                b7c b7cVar = u84Var.a;
                w84 w84Var = this.e;
                w84Var.c(b7cVar);
                w84Var.r.remove(u84Var.a);
                w84Var.i();
                break;
            default:
                this.c.setListener(null);
                View view2 = this.d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                u84 u84Var2 = this.b;
                b7c b7cVar2 = u84Var2.b;
                w84 w84Var2 = this.e;
                w84Var2.c(b7cVar2);
                w84Var2.r.remove(u84Var2.b);
                w84Var2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                b7c b7cVar = this.b.a;
                this.e.getClass();
                break;
            default:
                b7c b7cVar2 = this.b.b;
                this.e.getClass();
                break;
        }
    }
}
