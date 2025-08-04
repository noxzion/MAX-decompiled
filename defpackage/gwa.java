package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;

/* loaded from: classes.dex */
public final class gwa extends AnimatorListenerAdapter {
    public final /* synthetic */ hwa a;
    public final /* synthetic */ View b;
    public final /* synthetic */ View c;
    public final /* synthetic */ RectF d;
    public final /* synthetic */ s16 e;

    public gwa(hwa hwaVar, View view, cf1 cf1Var, RectF rectF, k61 k61Var) {
        this.a = hwaVar;
        this.b = view;
        this.c = cf1Var;
        this.d = rectF;
        this.e = k61Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        hwa hwaVar = this.a;
        hwaVar.getClass();
        cf1 cf1Var = (cf1) this.c;
        View view = this.b;
        hwa.a(hwaVar, view, cf1Var, this.d);
        this.e.invoke();
        if (hwa.b()) {
            view.setLayerType(0, null);
            cf1Var.setLayerType(0, null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hwa hwaVar = this.a;
        hwaVar.getClass();
        cf1 cf1Var = (cf1) this.c;
        View view = this.b;
        hwa.a(hwaVar, view, cf1Var, this.d);
        this.e.invoke();
        if (hwa.b()) {
            view.setLayerType(0, null);
            cf1Var.setLayerType(0, null);
        }
    }
}
