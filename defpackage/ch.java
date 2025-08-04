package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class ch extends wr3 {
    public boolean X;
    public boolean Y;
    public boolean Z;
    public long o;
    public Animator w0;
    public ah x0;
    public boolean y0;

    public ch() {
        this(0L, 3);
    }

    @Override // defpackage.wr3
    public final void a() {
        this.Y = true;
        Animator animator = this.w0;
        if (animator != null) {
            animator.end();
            return;
        }
        ah ahVar = this.x0;
        if (ahVar != null) {
            ahVar.a();
        }
    }

    @Override // defpackage.wr3
    public final boolean d() {
        return this.y0;
    }

    @Override // defpackage.wr3
    public final void f(wr3 wr3Var, rr3 rr3Var) {
        this.X = true;
        Animator animator = this.w0;
        if (animator != null) {
            animator.cancel();
            return;
        }
        ah ahVar = this.x0;
        if (ahVar != null) {
            ahVar.a();
        }
    }

    @Override // defpackage.wr3
    public final void g(ViewGroup viewGroup, View view, View view2, boolean z, ur3 ur3Var) {
        boolean z2 = view2 != null && view2.getParent() == null;
        if (z2) {
            if (z || view == null) {
                viewGroup.addView(view2);
            } else if (view2.getParent() == null) {
                viewGroup.addView(view2, viewGroup.indexOfChild(view));
            }
            if (view2.getWidth() <= 0 && view2.getHeight() <= 0) {
                this.x0 = new ah(this, ur3Var, view, view2, viewGroup, z);
                view2.getViewTreeObserver().addOnPreDrawListener(this.x0);
                return;
            }
        }
        m(viewGroup, view, view2, z, z2, ur3Var);
    }

    @Override // defpackage.wr3
    public final void h(Bundle bundle) {
        this.o = bundle.getLong("AnimatorChangeHandler.duration");
        this.y0 = bundle.getBoolean("AnimatorChangeHandler.removesFromViewOnPush");
    }

    @Override // defpackage.wr3
    public final void i(Bundle bundle) {
        bundle.putLong("AnimatorChangeHandler.duration", this.o);
        bundle.putBoolean("AnimatorChangeHandler.removesFromViewOnPush", this.y0);
    }

    public final void k(ur3 ur3Var, Animator.AnimatorListener animatorListener) {
        if (!this.Z) {
            this.Z = true;
            ur3Var.q();
        }
        Animator animator = this.w0;
        if (animator != null) {
            if (animatorListener != null) {
                animator.removeListener(animatorListener);
            }
            this.w0.cancel();
            this.w0 = null;
        }
        this.x0 = null;
    }

    public abstract AnimatorSet l(ViewGroup viewGroup, View view, View view2, boolean z, boolean z2);

    public final void m(ViewGroup viewGroup, View view, View view2, boolean z, boolean z2, ur3 ur3Var) {
        if (this.X) {
            k(ur3Var, null);
            return;
        }
        if (!this.Y) {
            AnimatorSet animatorSetL = l(viewGroup, view, view2, z, z2);
            this.w0 = animatorSetL;
            long j = this.o;
            if (j > 0) {
                animatorSetL.setDuration(j);
            }
            this.w0.addListener(new bh(this, ur3Var, view, view2, viewGroup, z));
            this.w0.start();
            return;
        }
        if (view != null && (!z || this.y0)) {
            viewGroup.removeView(view);
        }
        k(ur3Var, null);
        if (!z || view == null) {
            return;
        }
        n(view);
    }

    public abstract void n(View view);

    public /* synthetic */ ch(long j, int i) {
        this((i & 1) != 0 ? -1L : j, true);
    }

    public ch(long j, boolean z) {
        this.o = j;
        this.y0 = z;
    }

    public ch(int i) {
        this(-1L, true);
    }
}
