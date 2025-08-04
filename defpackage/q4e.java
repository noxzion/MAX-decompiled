package defpackage;

import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class q4e implements Closeable {
    public final float[] X;
    public rf3 Y;
    public Executor Z;
    public final Surface b;
    public final int c;
    public final Size o;
    public final vn1 y0;
    public sn1 z0;
    public final Object a = new Object();
    public boolean w0 = false;
    public boolean x0 = false;

    public q4e(Surface surface, int i, Size size, ya0 ya0Var, ya0 ya0Var2) {
        float[] fArr = new float[16];
        this.X = fArr;
        this.b = surface;
        this.c = i;
        this.o = size;
        a(fArr, new float[16], ya0Var);
        a(new float[16], new float[16], ya0Var2);
        this.y0 = hwf.f(new sic(23, this));
    }

    public static void a(float[] fArr, float[] fArr2, ya0 ya0Var) {
        Matrix.setIdentityM(fArr, 0);
        if (ya0Var == null) {
            return;
        }
        e07.H(fArr);
        int i = ya0Var.d;
        e07.G(fArr, i);
        boolean z = ya0Var.e;
        if (z) {
            Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeG = hqe.g(ya0Var.a, i);
        float f = 0;
        android.graphics.Matrix matrixA = hqe.a(new RectF(f, f, r6.getWidth(), r6.getHeight()), new RectF(f, f, sizeG.getWidth(), sizeG.getHeight()), i, z);
        RectF rectF = new RectF(ya0Var.b);
        matrixA.mapRect(rectF);
        float width = rectF.left / sizeG.getWidth();
        float height = ((sizeG.getHeight() - rectF.height()) - rectF.top) / sizeG.getHeight();
        float fWidth = rectF.width() / sizeG.getWidth();
        float fHeight = rectF.height() / sizeG.getHeight();
        Matrix.translateM(fArr, 0, width, height, 0.0f);
        Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        Matrix.setIdentityM(fArr2, 0);
        e07.H(fArr2);
        hu1 hu1Var = ya0Var.c;
        if (hu1Var != null) {
            e07.p("Camera has no transform.", hu1Var.n());
            e07.G(fArr2, hu1Var.p().b());
            if (hu1Var.d()) {
                Matrix.translateM(fArr2, 0, 1.0f, 0.0f, 0.0f);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.a) {
            try {
                if (!this.x0) {
                    this.x0 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.z0.b(null);
    }

    public final Surface d(vd6 vd6Var, rf3 rf3Var) {
        boolean z;
        synchronized (this.a) {
            this.Z = vd6Var;
            this.Y = rf3Var;
            z = this.w0;
        }
        if (z) {
            m();
        }
        return this.b;
    }

    public final void m() {
        Executor executor;
        rf3 rf3Var;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.a) {
            try {
                if (this.Z == null || (rf3Var = this.Y) == null) {
                    this.w0 = true;
                } else if (!this.x0) {
                    atomicReference.set(rf3Var);
                    executor = this.Z;
                    this.w0 = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new sbc(this, 23, atomicReference));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    public final void n(float[] fArr, float[] fArr2) {
        Matrix.multiplyMM(fArr, 0, fArr2, 0, this.X, 0);
    }
}
