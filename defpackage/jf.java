package defpackage;

import android.animation.ValueAnimator;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final /* synthetic */ class jf implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ jf(Object obj, Object obj2, float f, int i) {
        this.a = i;
        this.c = obj;
        this.o = obj2;
        this.b = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((OneMeButton) this.c).setTranslationY(fFloatValue);
                ((OneMeButton) this.o).setTranslationY((-this.b) + fFloatValue);
                break;
            case 1:
                z0b.d((z0b) this.c, (i26) this.o, this.b, valueAnimator);
                break;
            default:
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                j8e j8eVar = (j8e) ((a7e) this.c);
                boolean z = (((fca) ((k40) j8eVar.a).o).X.a & 1) != 0;
                hca hcaVar = (hca) j8eVar.c;
                hcaVar.offsetTopAndBottom(iIntValue - (z ? hcaVar.getBottom() : hcaVar.getTop()));
                ((i26) this.o).invoke(Float.valueOf(valueAnimator.getAnimatedFraction()), Float.valueOf(this.b));
                break;
        }
    }
}
