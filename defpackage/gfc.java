package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import one.me.android.root.RootController;

/* loaded from: classes.dex */
public final /* synthetic */ class gfc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ float c;

    public /* synthetic */ gfc(float f, az1 az1Var) {
        this.a = 0;
        this.c = f;
        this.b = az1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = this.c;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = RootController.x0;
                Object animatedValue = valueAnimator.getAnimatedValue("topMarginProp");
                Float f = animatedValue instanceof Float ? (Float) animatedValue : null;
                if (f != null) {
                    fFloatValue = f.floatValue();
                }
                View view = (View) obj;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                marginLayoutParams.topMargin = (int) fFloatValue;
                view.setLayoutParams(marginLayoutParams);
                break;
            case 1:
                View view2 = (View) obj;
                view2.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                if (fFloatValue == 0.0f) {
                    fFloatValue = 0.0f;
                }
                if (valueAnimator.getAnimatedFraction() >= fFloatValue) {
                    view2.setAlpha(valueAnimator.getAnimatedFraction());
                    break;
                }
                break;
            default:
                kw3 kw3Var = (kw3) obj;
                float fAbs = Math.abs((kw3Var.p - fFloatValue) - ((Float) valueAnimator.getAnimatedValue()).floatValue());
                kw3Var.p += fAbs;
                Matrix matrix = kw3Var.k;
                RectF rectF = kw3Var.g;
                matrix.postRotate(fAbs, rectF.centerX(), rectF.centerY());
                kw3Var.j.set(matrix);
                awf awfVar = kw3Var.b;
                if (awfVar != null) {
                    awfVar.f(matrix);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gfc(Object obj, float f, int i) {
        this.a = i;
        this.b = obj;
        this.c = f;
    }
}
