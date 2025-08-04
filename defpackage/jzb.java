package defpackage;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes2.dex */
public final class jzb implements Animator.AnimatorListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ lzb b;
    public final /* synthetic */ View c;

    public jzb(boolean z, lzb lzbVar, View view) {
        this.a = z;
        this.b = lzbVar;
        this.c = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.a) {
            boolean zBooleanValue = ((Boolean) this.b.a.invoke()).booleanValue();
            View view = this.c;
            if (zBooleanValue) {
                vyb vybVar = view instanceof vyb ? (vyb) view : null;
                if (vybVar == null || !vybVar.b()) {
                    return;
                }
            }
            lp.K(view, ie6.CONFIRM);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
