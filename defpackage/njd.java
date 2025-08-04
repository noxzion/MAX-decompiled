package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import ru.ok.messages.views.widgets.SlideOutLayout;

/* loaded from: classes2.dex */
public final class njd extends AnimatorListenerAdapter {
    public final /* synthetic */ int a;
    public final /* synthetic */ SlideOutLayout b;

    public njd(SlideOutLayout slideOutLayout, int i) {
        this.b = slideOutLayout;
        this.a = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ojd ojdVar = this.b.C0;
        if (ojdVar != null) {
            ojdVar.N(this.a);
        }
    }
}
