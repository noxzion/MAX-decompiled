package defpackage;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class t10 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ u10 b;

    public /* synthetic */ t10(u10 u10Var, int i) {
        this.a = i;
        this.b = u10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ValueAnimator valueAnimator = this.b.p;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    break;
                }
                break;
            default:
                ValueAnimator valueAnimator2 = this.b.p;
                if (valueAnimator2 != null) {
                    valueAnimator2.start();
                    break;
                }
                break;
        }
    }
}
