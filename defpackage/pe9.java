package defpackage;

import android.animation.ValueAnimator;

/* loaded from: classes2.dex */
public final class pe9 extends gt0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ pe9(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // defpackage.gt0
    public final void D() {
        switch (this.h) {
            case 0:
                qe9 qe9Var = (qe9) this.i;
                qe9Var.Y.setAnimation(null);
                qe9Var.Y.setVisibility(8);
                qe9Var.o(new ai0(23));
                break;
            default:
                jwa jwaVar = (jwa) this.i;
                mj5 mj5Var = jwaVar.H0;
                if (mj5Var != null) {
                    try {
                        ValueAnimator valueAnimator = mj5Var.z0;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ek8.F(jwaVar.H0.getContext()).removeView(jwaVar.H0);
                    } catch (Exception unused) {
                    }
                }
                jwaVar.H0 = null;
                break;
        }
    }
}
