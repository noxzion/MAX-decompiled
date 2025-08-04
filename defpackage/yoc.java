package defpackage;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes2.dex */
public final class yoc implements u16 {
    public final /* synthetic */ qoc X;
    public final /* synthetic */ View a;
    public final /* synthetic */ zoc b;
    public final /* synthetic */ toc c;
    public final /* synthetic */ zoc o;

    public yoc(qoc qocVar, zoc zocVar, toc tocVar, zoc zocVar2, qoc qocVar2) {
        this.a = qocVar;
        this.b = zocVar;
        this.c = tocVar;
        this.o = zocVar2;
        this.X = qocVar2;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        ValueAnimator valueAnimator = (ValueAnimator) obj;
        View view = this.a;
        float translationY = 1 - (view.getTranslationY() / (dh4.c().getDisplayMetrics().density * 4.0f));
        float animatedFraction = valueAnimator != null ? valueAnimator.getAnimatedFraction() : 0.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(view.getTranslationY(), dh4.c().getDisplayMetrics().density * 4.0f);
        valueAnimatorOfFloat.setDuration((long) (200 * translationY));
        valueAnimatorOfFloat.setInterpolator(zoc.B0);
        qoc qocVar = (qoc) view;
        valueAnimatorOfFloat.addListener(new woc(qocVar, this.b, this.c, this.o, this.X));
        valueAnimatorOfFloat.addUpdateListener(new xoc(qocVar, animatedFraction));
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }
}
