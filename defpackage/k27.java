package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes.dex */
public final class k27 implements Animator.AnimatorListener {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final b7c e;
    public final int f;
    public final ValueAnimator g;
    public boolean h;
    public float i;
    public float j;
    public boolean k = false;
    public boolean l = false;
    public float m;
    public final /* synthetic */ int n;
    public final /* synthetic */ b7c o;
    public final /* synthetic */ o27 p;

    public k27(o27 o27Var, b7c b7cVar, int i, float f, float f2, float f3, float f4, int i2, b7c b7cVar2) {
        this.p = o27Var;
        this.n = i2;
        this.o = b7cVar2;
        this.f = i;
        this.e = b7cVar;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ti0(5, this));
        valueAnimatorOfFloat.setTarget(b7cVar.a);
        valueAnimatorOfFloat.addListener(this);
        this.m = 0.0f;
    }

    public final void a(Animator animator) {
        if (!this.l) {
            this.e.v(true);
        }
        this.l = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.m = 1.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a(animator);
        if (this.k) {
            return;
        }
        int i = this.n;
        b7c b7cVar = this.o;
        o27 o27Var = this.p;
        if (i <= 0) {
            o27Var.B0.a(o27Var.G0, b7cVar);
        } else {
            o27Var.a.add(b7cVar.a);
            this.h = true;
            if (i > 0) {
                o27Var.G0.post(new p36(o27Var, this, i));
            }
        }
        View view = o27Var.L0;
        View view2 = b7cVar.a;
        if (view == view2) {
            o27Var.r(view2);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
