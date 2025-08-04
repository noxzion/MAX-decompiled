package defpackage;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final /* synthetic */ class pkd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ hx6 b;

    public /* synthetic */ pkd(hx6 hx6Var, int i) {
        this.a = i;
        this.b = hx6Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jkd jkdVar = (jkd) this.b;
                jkdVar.L0.setTextColor(r1g.G(jkdVar.L0.getCurrentTextColor(), fFloatValue));
                break;
            default:
                ((jkd) this.b).L0.setTextColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
        }
    }
}
