package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public final class yc7 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ zc7 b;

    public /* synthetic */ yc7(zc7 zc7Var, int i) {
        this.a = i;
        this.b = zc7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 1:
                super.onAnimationEnd(animator);
                zc7 zc7Var = this.b;
                zc7Var.x();
                ne neVar = zc7Var.z0;
                if (neVar != null) {
                    neVar.a((pv6) zc7Var.b);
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
                zc7 zc7Var = this.b;
                zc7Var.w0 = (zc7Var.w0 + 1) % zc7Var.Z.c.length;
                zc7Var.x0 = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}
