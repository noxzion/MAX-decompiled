package defpackage;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.view.View;
import com.futuremind.recyclerviewfastscroll.FastScroller;

/* loaded from: classes.dex */
public abstract class mpc {
    public FastScroller a;
    public ns7 b;

    public final ns7 a() {
        if (this.b == null) {
            View view = ((ka4) this).c;
            int i = klb.fastscroll__default_show;
            int i2 = klb.fastscroll__default_hide;
            ru1 ru1Var = new ru1();
            ru1Var.c = view;
            ru1Var.a = 1.0f;
            ru1Var.b = 1.0f;
            AnimatorSet animatorSet = (AnimatorSet) AnimatorInflater.loadAnimator(view.getContext(), i2);
            animatorSet.setStartDelay(1000);
            animatorSet.setTarget(view);
            ((AnimatorSet) AnimatorInflater.loadAnimator(view.getContext(), i)).setTarget(view);
            animatorSet.addListener(new qs3(view));
            ru1Var.a();
            this.b = new ns7(ru1Var);
        }
        return this.b;
    }
}
