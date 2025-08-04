package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import one.me.image.crop.view.ImageCropView;

/* loaded from: classes2.dex */
public final /* synthetic */ class ms4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ ms4(View view, Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = view;
        this.c = obj;
        this.o = obj2;
        this.X = obj3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.X;
        Object obj2 = this.o;
        Object obj3 = this.c;
        View view = this.b;
        int i = 0;
        switch (this.a) {
            case 0:
                ps4 ps4Var = (ps4) view;
                ps4Var.getClass();
                Float f = (Float) valueAnimator.getAnimatedValue();
                while (true) {
                    float[] fArr = (float[]) obj3;
                    if (i >= 9) {
                        ps4Var.o.setValues(fArr);
                        ps4Var.invalidate();
                        break;
                    } else {
                        fArr[i] = (f.floatValue() * ((float[]) obj)[i]) + ((1.0f - f.floatValue()) * ((float[]) obj2)[i]);
                        i++;
                    }
                }
            default:
                rha rhaVar = (rha) view;
                rhaVar.getClass();
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                RectF rectF = rhaVar.a;
                RectF rectF2 = (RectF) obj3;
                rectF2.set(rectF);
                RectF rectF3 = (RectF) obj2;
                float f3 = rectF3.left;
                RectF rectF4 = (RectF) obj;
                rectF.left = (f2.floatValue() * (rectF4.left - f3)) + f3;
                float f4 = rectF3.top;
                rectF.top = (f2.floatValue() * (rectF4.top - f4)) + f4;
                float f5 = rectF3.right;
                rectF.right = (f2.floatValue() * (rectF4.right - f5)) + f5;
                float f6 = rectF3.bottom;
                rectF.bottom = (f2.floatValue() * (rectF4.bottom - f6)) + f6;
                rhaVar.b();
                sha shaVar = rhaVar.Q0;
                if (shaVar != null) {
                    j76 j76Var = ((ImageCropView) shaVar).a;
                    Matrix matrix = j76Var.H0;
                    matrix.reset();
                    float currentScale = 1.0f / j76Var.getCurrentScale();
                    matrix.postScale(currentScale, currentScale);
                    RectF rectF5 = j76Var.I0;
                    rectF5.set(rectF2);
                    matrix.mapRect(rectF5);
                    Matrix matrix2 = j76Var.y0;
                    float fV = e07.v(matrix2, 2);
                    float[] fArr2 = e07.d;
                    matrix2.getValues(fArr2);
                    float[] fArr3 = {fV - rectF2.left, fArr2[5] - rectF2.top};
                    matrix.mapPoints(fArr3);
                    float fMax = Math.max(rectF.width() / rectF5.width(), rectF.height() / rectF5.height()) / j76Var.getCurrentScale();
                    matrix2.postScale(fMax, fMax, rectF.centerX(), rectF.centerY());
                    matrix2.getValues(fArr2);
                    float f7 = -fArr2[2];
                    matrix2.getValues(fArr2);
                    matrix2.postTranslate(f7, -fArr2[5]);
                    matrix.reset();
                    float currentScale2 = j76Var.getCurrentScale();
                    matrix.postScale(currentScale2, currentScale2);
                    matrix.mapPoints(fArr3);
                    matrix2.postTranslate(rectF.left + fArr3[0], rectF.top + fArr3[1]);
                    j76Var.setImageMatrix(matrix2);
                    j76Var.G0.set(rectF);
                    if (j76Var.getDrawable() != null) {
                        j76Var.h(r14.getIntrinsicWidth(), r14.getIntrinsicHeight());
                    }
                    j76Var.postInvalidateOnAnimation();
                }
                rhaVar.postInvalidateOnAnimation();
                break;
        }
    }
}
