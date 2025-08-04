package defpackage;

import android.animation.Animator;
import android.view.View;
import java.util.EnumMap;

/* loaded from: classes2.dex */
public final class woc implements Animator.AnimatorListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ zoc b;
    public final /* synthetic */ toc c;
    public final /* synthetic */ zoc d;
    public final /* synthetic */ qoc e;

    public woc(qoc qocVar, zoc zocVar, toc tocVar, zoc zocVar2, qoc qocVar2) {
        this.a = qocVar;
        this.b = zocVar;
        this.c = tocVar;
        this.d = zocVar2;
        this.e = qocVar2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        View view = this.a;
        view.setVisibility(8);
        view.setTranslationY(0.0f);
        this.b.z0.put((EnumMap) this.c, (toc) null);
        this.d.removeView(this.e);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        View view = this.a;
        view.setVisibility(8);
        view.setTranslationY(0.0f);
        this.b.z0.put((EnumMap) this.c, (toc) null);
        this.d.removeView(this.e);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
