package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import one.me.android.root.RootController;

/* loaded from: classes.dex */
public final class qs3 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qs3(Object obj, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Object obj = this.c;
        switch (this.a) {
            case 0:
                rs3 rs3Var = (rs3) obj;
                rs3Var.b = null;
                rs3Var.h.invoke(Boolean.valueOf(this.b));
                break;
            case 1:
                this.b = true;
                break;
            case 2:
                k77[] k77VarArr = RootController.x0;
                ((RootController) obj).q0(this.b);
                break;
            default:
                super.onAnimationCancel(animator);
                this.b = true;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Object obj = this.c;
        switch (this.a) {
            case 0:
                rs3 rs3Var = (rs3) obj;
                rs3Var.b = null;
                rs3Var.h.invoke(Boolean.valueOf(this.b));
                break;
            case 1:
                if (!this.b) {
                    s85 s85Var = (s85) obj;
                    if (((Float) s85Var.O0.getAnimatedValue()).floatValue() != 0.0f) {
                        s85Var.P0 = 2;
                        s85Var.H0.invalidate();
                        break;
                    } else {
                        s85Var.P0 = 0;
                        s85Var.l(0);
                        break;
                    }
                } else {
                    this.b = false;
                    break;
                }
            case 2:
                k77[] k77VarArr = RootController.x0;
                ((RootController) obj).q0(this.b);
                break;
            default:
                super.onAnimationEnd(animator);
                if (!this.b) {
                    ((View) obj).setVisibility(4);
                }
                this.b = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ((rs3) this.c).i.invoke(Boolean.valueOf(this.b));
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public qs3(View view) {
        this.a = 3;
        this.c = view;
    }

    public qs3(s85 s85Var) {
        this.a = 1;
        this.c = s85Var;
        this.b = false;
    }
}
