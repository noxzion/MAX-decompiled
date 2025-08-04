package defpackage;

import android.graphics.Matrix;
import android.view.ScaleGestureDetector;

/* loaded from: classes.dex */
public final class i76 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ j76 a;

    public i76(j76 j76Var) {
        this.a = j76Var;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        j76 j76Var = this.a;
        float f = j76Var.U0;
        float f2 = j76Var.V0;
        if (scaleFactor != 0.0f) {
            Matrix matrix = j76Var.y0;
            matrix.postScale(scaleFactor, scaleFactor, f, f2);
            j76Var.setImageMatrix(matrix);
        }
        j76Var.W0 = scaleGestureDetector.getFocusX();
        j76Var.X0 = scaleGestureDetector.getFocusY();
        return true;
    }
}
