package defpackage;

import android.transition.Transition;
import android.view.View;

/* loaded from: classes2.dex */
public final class izb implements Transition.TransitionListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ vq4 b;
    public final /* synthetic */ float c;

    public izb(View view, vq4 vq4Var, float f) {
        this.a = view;
        this.b = vq4Var;
        this.c = f;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        View view = this.a;
        vq4 vq4Var = this.b;
        float f = this.c;
        fnd fndVar = new fnd(view, vq4Var, f);
        fndVar.a = 0.0f;
        gnd gndVar = new gnd(f);
        gndVar.b(400.0f);
        gndVar.a(0.68f);
        fndVar.m = gndVar;
        fndVar.g();
    }
}
