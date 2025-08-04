package defpackage;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes.dex */
public final class rg implements Animator.AnimatorListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ String b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ u16 f;

    public rg(View view, int i, String str, float f, float f2, boolean z, u16 u16Var) {
        this.a = view;
        this.b = str;
        this.c = f;
        this.d = f2;
        this.e = z;
        this.f = u16Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        View view = this.a;
        view.setAlpha(this.d);
        view.setVisibility(this.e ? 0 : 8);
        u16 u16Var = this.f;
        if (u16Var != null) {
            u16Var.invoke(Boolean.valueOf(view.getVisibility() == 0));
        }
        view.setTag(o1a.m, null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        View view = this.a;
        view.setAlpha(this.d);
        view.setVisibility(this.e ? 0 : 8);
        u16 u16Var = this.f;
        if (u16Var != null) {
            u16Var.invoke(Boolean.valueOf(view.getVisibility() == 0));
        }
        view.setTag(o1a.m, null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = o1a.m;
        View view = this.a;
        view.setTag(i, this.b);
        view.setAlpha(this.c);
        view.setVisibility(0);
    }
}
