package defpackage;

import android.graphics.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;

/* loaded from: classes.dex */
public final class j76 extends oz6 {
    public ScaleGestureDetector R0;
    public qfc S0;
    public GestureDetector T0;
    public float U0;
    public float V0;
    public float W0;
    public float X0;
    public boolean Y0;
    public boolean Z0;
    public int a1;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getDrawable() == null) {
            return true;
        }
        if ((motionEvent.getAction() & 255) == 0) {
            removeCallbacks(this.N0);
            removeCallbacks(this.O0);
        }
        if (motionEvent.getPointerCount() > 1) {
            this.U0 = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
            this.V0 = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
        }
        this.T0.onTouchEvent(motionEvent);
        if (this.Z0) {
            this.R0.onTouchEvent(motionEvent);
        }
        if (this.Y0) {
            qfc qfcVar = this.S0;
            qfcVar.getClass();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                qfcVar.c = motionEvent.getX();
                qfcVar.d = motionEvent.getY();
                qfcVar.e = motionEvent.findPointerIndex(motionEvent.getPointerId(0));
                qfcVar.g = 0.0f;
                qfcVar.h = true;
            } else if (actionMasked == 1) {
                qfcVar.e = -1;
            } else if (actionMasked != 2) {
                if (actionMasked == 5) {
                    qfcVar.a = motionEvent.getX();
                    qfcVar.b = motionEvent.getY();
                    qfcVar.f = motionEvent.findPointerIndex(motionEvent.getPointerId(motionEvent.getActionIndex()));
                    qfcVar.g = 0.0f;
                    qfcVar.h = true;
                } else if (actionMasked == 6) {
                    qfcVar.f = -1;
                }
            } else if (qfcVar.e != -1 && qfcVar.f != -1 && motionEvent.getPointerCount() > qfcVar.f) {
                float x = motionEvent.getX(qfcVar.e);
                float y = motionEvent.getY(qfcVar.e);
                float x2 = motionEvent.getX(qfcVar.f);
                float y2 = motionEvent.getY(qfcVar.f);
                if (qfcVar.h) {
                    qfcVar.g = 0.0f;
                    qfcVar.h = false;
                } else {
                    float f = qfcVar.a;
                    float degrees = (((float) Math.toDegrees((float) Math.atan2(y2 - y, x2 - x))) % 360.0f) - (((float) Math.toDegrees((float) Math.atan2(qfcVar.b - qfcVar.d, f - qfcVar.c))) % 360.0f);
                    qfcVar.g = degrees;
                    if (degrees < -180.0f) {
                        qfcVar.g = degrees + 360.0f;
                    } else if (degrees > 180.0f) {
                        qfcVar.g = degrees - 360.0f;
                    }
                }
                wwc wwcVar = qfcVar.i;
                if (wwcVar != null) {
                    float f2 = qfcVar.g;
                    j76 j76Var = (j76) wwcVar.b;
                    float f3 = j76Var.U0;
                    float f4 = j76Var.V0;
                    if (f2 != 0.0f) {
                        Matrix matrix = j76Var.y0;
                        matrix.postRotate(f2, f3, f4);
                        j76Var.setImageMatrix(matrix);
                    }
                }
                qfcVar.a = x2;
                qfcVar.b = y2;
                qfcVar.c = x;
                qfcVar.d = y;
            }
        }
        if ((motionEvent.getAction() & 255) == 1) {
            setImageToWrapCropBounds(true);
        }
        return true;
    }
}
