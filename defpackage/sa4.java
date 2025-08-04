package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;

/* loaded from: classes.dex */
public final class sa4 extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ jmd d;
    public final /* synthetic */ ta4 e;

    public sa4(ViewGroup viewGroup, View view, boolean z, jmd jmdVar, ta4 ta4Var) {
        this.a = viewGroup;
        this.b = view;
        this.c = z;
        this.d = jmdVar;
        this.e = ta4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.a;
        View view = this.b;
        viewGroup.endViewTransition(view);
        boolean z = this.c;
        jmd jmdVar = this.d;
        if (z) {
            c3d.a(jmdVar.a, view, viewGroup);
        }
        ta4 ta4Var = this.e;
        ((jmd) ta4Var.c.b).c(ta4Var);
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(jmdVar);
        }
    }
}
