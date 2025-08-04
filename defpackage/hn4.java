package defpackage;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class hn4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ a76 a;
    public final /* synthetic */ in4 b;

    public hn4(in4 in4Var, a76 a76Var) {
        this.b = in4Var;
        this.a = a76Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i = 0;
        while (true) {
            in4 in4Var = this.b;
            if (i >= 8) {
                ((y66) this.a.getHierarchy()).n(pgc.b(in4Var.c));
                return;
            }
            in4Var.c[i] = (in4Var.b[i] * fFloatValue) + ((1.0f - fFloatValue) * in4Var.a[i]);
            i++;
        }
    }
}
