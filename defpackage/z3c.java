package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;

/* loaded from: classes2.dex */
public final /* synthetic */ class z3c implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ RecordControlsWidget b;

    public /* synthetic */ z3c(RecordControlsWidget recordControlsWidget, int i) {
        this.a = i;
        this.b = recordControlsWidget;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        RecordControlsWidget recordControlsWidget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = RecordControlsWidget.m1;
                js.D(recordControlsWidget.q0().getDrawable(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 1:
                k77[] k77VarArr2 = RecordControlsWidget.m1;
                recordControlsWidget.A0().setTextColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 2:
                k77[] k77VarArr3 = RecordControlsWidget.m1;
                recordControlsWidget.M0().setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 3:
                k77[] k77VarArr4 = RecordControlsWidget.m1;
                View viewI0 = recordControlsWidget.I0();
                ViewGroup.LayoutParams layoutParams = viewI0.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                viewI0.setLayoutParams(layoutParams2);
                return;
            case 4:
                k77[] k77VarArr5 = RecordControlsWidget.m1;
                recordControlsWidget.A0().setTextColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 5:
                k77[] k77VarArr6 = RecordControlsWidget.m1;
                recordControlsWidget.M0().setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 6:
                k77[] k77VarArr7 = RecordControlsWidget.m1;
                recordControlsWidget.N0().setLinesColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 7:
                k77[] k77VarArr8 = RecordControlsWidget.m1;
                View viewI02 = recordControlsWidget.I0();
                ViewGroup.LayoutParams layoutParams3 = viewI02.getLayoutParams();
                if (layoutParams3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                }
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                layoutParams4.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                viewI02.setLayoutParams(layoutParams4);
                return;
            default:
                k77[] k77VarArr9 = RecordControlsWidget.m1;
                js.D(recordControlsWidget.D0(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
        }
    }
}
