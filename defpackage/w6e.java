package defpackage;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final /* synthetic */ class w6e implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ y6e b;

    public /* synthetic */ w6e(y6e y6eVar, int i) {
        this.a = i;
        this.b = y6eVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                this.b.d(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                this.b.d(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
