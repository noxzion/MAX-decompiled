package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class sg extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ s16 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sg(s16 s16Var, FrameLayout frameLayout, s16 s16Var2, int i) {
        this.a = i;
        this.b = s16Var;
        this.c = frameLayout;
        this.d = s16Var2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.c.setTag(o1a.m, null);
                this.b.invoke();
                break;
            case 1:
                ((z0b) this.c).requestLayout();
                ((s16) this.d).invoke();
                break;
            default:
                ((b7e) this.c).requestLayout();
                ((s16) this.d).invoke();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                this.c.setTag(o1a.m, null);
                this.b.invoke();
                break;
            case 1:
                z0b z0bVar = (z0b) this.c;
                z0bVar.requestLayout();
                ((s16) this.d).invoke();
                z0bVar.w0 = null;
                break;
            default:
                b7e b7eVar = (b7e) this.c;
                b7eVar.requestLayout();
                ((s16) this.d).invoke();
                b7eVar.c = null;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                super.onAnimationStart(animator);
                this.c.setTag(o1a.m, (String) this.d);
                break;
            case 1:
                this.b.invoke();
                break;
            default:
                this.b.invoke();
                break;
        }
    }

    public sg(View view, int i, String str, u61 u61Var) {
        this.a = 0;
        this.c = view;
        this.d = str;
        this.b = u61Var;
    }
}
