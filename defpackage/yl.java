package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.transition.TransitionValues;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Iterator;
import one.me.inappreview.ui.FakeInAppReviewBottomSheet;
import one.me.keyboardmedia.MediaKeyboardWidget;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class yl implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yl(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.b;
        Object obj2 = this.c;
        switch (this.a) {
            case 0:
                fm fmVar = (fm) obj;
                fmVar.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((lw7) obj2).k(fFloatValue);
                Drawable drawable = fmVar.N0;
                if (drawable instanceof lw7) {
                    ((lw7) drawable).k(fFloatValue);
                }
                Iterator it = fmVar.J0.iterator();
                if (it.hasNext()) {
                    hr1.r(it.next());
                    throw null;
                }
                return;
            case 1:
                gm1.x((bg) obj, (gm1) obj2);
                return;
            case 2:
                l03 l03Var = (l03) obj;
                l03Var.getClass();
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TransitionValues transitionValues = (TransitionValues) obj2;
                at7.j(l03Var.a, transitionValues.view);
                if (l03Var.b) {
                    double d = fFloatValue2;
                    if (d <= 0.5d || transitionValues.view.getClipBounds() == null) {
                        return;
                    }
                    Rect clipBounds = transitionValues.view.getClipBounds();
                    int i = clipBounds.top;
                    if (i != 0) {
                        clipBounds.top = i - ((int) (((d - 0.5d) * transitionValues.view.getClipBounds().top) / 0.5d));
                    }
                    if (clipBounds.bottom < transitionValues.view.getHeight()) {
                        clipBounds.bottom += (int) (((d - 0.5d) * (transitionValues.view.getHeight() - clipBounds.bottom)) / 0.5d);
                    }
                    transitionValues.view.setClipBounds(clipBounds);
                    return;
                }
                return;
            case 3:
                k77[] k77VarArr = FakeInAppReviewBottomSheet.L0;
                FakeInAppReviewBottomSheet fakeInAppReviewBottomSheet = (FakeInAppReviewBottomSheet) obj;
                fakeInAppReviewBottomSheet.getClass();
                k77[] k77VarArr2 = FakeInAppReviewBottomSheet.L0;
                ValueAnimator valueAnimator2 = (ValueAnimator) obj2;
                ((ConstraintLayout) fakeInAppReviewBottomSheet.C0.T0(fakeInAppReviewBottomSheet, k77VarArr2[0])).setAlpha(1.0f - valueAnimator2.getAnimatedFraction());
                ((FrameLayout) fakeInAppReviewBottomSheet.D0.T0(fakeInAppReviewBottomSheet, k77VarArr2[1])).setAlpha(valueAnimator2.getAnimatedFraction());
                return;
            case 4:
                k77[] k77VarArr3 = MediaKeyboardWidget.G0;
                float fFloatValue3 = ((Float) ((ValueAnimator) obj).getAnimatedValue()).floatValue();
                for (View view : (View[]) obj2) {
                    view.setScaleX(fFloatValue3);
                    view.setScaleY(fFloatValue3);
                }
                return;
            default:
                k77[] k77VarArr4 = RecordControlsWidget.m1;
                RecordControlsWidget recordControlsWidget = (RecordControlsWidget) obj2;
                if (valueAnimator.getAnimatedFraction() > 0.5f) {
                    i7c i7cVar = (i7c) obj;
                    if (!i7cVar.a) {
                        i7cVar.a = true;
                        recordControlsWidget.S0();
                    }
                }
                recordControlsWidget.N0().setLinesColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
        }
    }
}
