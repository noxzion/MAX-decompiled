package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Rational;

/* loaded from: classes.dex */
public abstract class q39 {
    public Rational a;

    public final p39 a(float f, float f2, float f3) {
        PointF pointF;
        l3b l3bVar = (l3b) this;
        float[] fArr = {f, f2};
        synchronized (l3bVar) {
            try {
                Matrix matrix = l3bVar.d;
                if (matrix == null) {
                    pointF = l3b.e;
                } else {
                    matrix.mapPoints(fArr);
                    pointF = new PointF(fArr[0], fArr[1]);
                }
            } finally {
            }
        }
        float f4 = pointF.x;
        float f5 = pointF.y;
        Rational rational = this.a;
        p39 p39Var = new p39();
        p39Var.a = f4;
        p39Var.b = f5;
        p39Var.c = f3;
        p39Var.d = rational;
        return p39Var;
    }
}
