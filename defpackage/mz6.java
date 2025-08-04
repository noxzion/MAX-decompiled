package defpackage;

import android.graphics.RectF;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class mz6 implements Runnable {
    public final float X;
    public final float Y;
    public final float Z;
    public final WeakReference a;
    public final long b = 500;
    public final long c = System.currentTimeMillis();
    public final float o;
    public final float w0;
    public final float x0;
    public final boolean y0;

    public mz6(oz6 oz6Var, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        this.a = new WeakReference(oz6Var);
        this.o = f;
        this.X = f2;
        this.Y = f3;
        this.Z = f4;
        this.w0 = f5;
        this.x0 = f6;
        this.y0 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oz6 oz6Var = (oz6) this.a.get();
        if (oz6Var == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
        long j = this.b;
        float fMin = Math.min(j, jCurrentTimeMillis);
        float f = j;
        float f2 = (fMin / f) - 1.0f;
        float f3 = (f2 * f2 * f2) + 1.0f;
        float f4 = (this.Y * f3) + 0.0f;
        float f5 = (f3 * this.Z) + 0.0f;
        float fH = js.h(fMin, this.x0, f);
        if (fMin < f) {
            float[] fArr = oz6Var.w0;
            oz6Var.g(f4 - (fArr[0] - this.o), f5 - (fArr[1] - this.X));
            if (!this.y0) {
                float f6 = this.w0 + fH;
                RectF rectF = oz6Var.G0;
                oz6Var.k(f6, rectF.centerX(), rectF.centerY());
            }
            if (oz6Var.j(oz6Var.o)) {
                return;
            }
            oz6Var.post(this);
        }
    }
}
