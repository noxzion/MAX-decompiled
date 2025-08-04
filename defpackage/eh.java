package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.transition.TransitionValues;
import android.view.View;

/* loaded from: classes2.dex */
public final class eh extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eh(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                super.onAnimationCancel(animator);
                ((TransitionValues) this.b).view.setClipBounds(null);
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
                ((ValueAnimator) this.b).removeListener(this);
                ((s16) this.c).invoke();
                break;
            case 1:
                super.onAnimationEnd(animator);
                if (((l03) this.c).b) {
                    ((TransitionValues) this.b).view.setClipBounds(null);
                    break;
                }
                break;
            case 2:
                ((y66) ((a76) this.b).getHierarchy()).n(pgc.b(((in4) this.c).b));
                break;
            case 3:
                a76 a76Var = (a76) this.b;
                y66 y66Var = (y66) a76Var.getHierarchy();
                nn4 nn4Var = (nn4) this.c;
                y66Var.h(nn4Var.b);
                if (nn4Var.o != null) {
                    y66 y66Var2 = (y66) a76Var.getHierarchy();
                    PointF pointF = nn4Var.o;
                    y66Var2.getClass();
                    pointF.getClass();
                    y66Var2.f(2).r(pointF);
                    break;
                }
                break;
            case 4:
                ps4 ps4Var = (ps4) this.c;
                ps4Var.o.setValues((float[]) this.b);
                ps4Var.o.invert(ps4Var.w0);
                ps4Var.invalidate();
                break;
            case 5:
                ((yr) this.b).remove(animator);
                ((cre) this.c).E0.remove(animator);
                break;
            default:
                asf asfVar = (asf) this.b;
                asfVar.a.d(1.0f);
                wrf.e((View) this.c, asfVar);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 5:
                ((cre) this.c).E0.add(animator);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ eh(Object obj, Object obj2, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }
}
