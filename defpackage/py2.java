package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public final class py2 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ qy2 b;

    public /* synthetic */ py2(qy2 qy2Var, int i) {
        this.a = i;
        this.b = qy2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 1:
                super.onAnimationEnd(animator);
                qy2 qy2Var = this.b;
                qy2Var.x();
                ne neVar = qy2Var.z0;
                if (neVar != null) {
                    neVar.a((pv6) qy2Var.b);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.a) {
            case 0:
                super.onAnimationRepeat(animator);
                qy2 qy2Var = this.b;
                qy2Var.w0 = (qy2Var.w0 + 4) % qy2Var.Z.c.length;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
