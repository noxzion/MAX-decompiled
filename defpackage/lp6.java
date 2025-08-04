package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.ImageWriter;
import androidx.core.os.OperationCanceledException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class lp6 implements mr6 {
    public final Object A0;
    public boolean B0;
    public ImageWriter X;
    public Matrix Z;
    public volatile int a;
    public volatile boolean c;
    public yic o;
    public ByteBuffer w0;
    public ByteBuffer x0;
    public ByteBuffer y0;
    public ByteBuffer z0;
    public volatile int b = 1;
    public Rect Y = new Rect();

    public lp6() {
        new Rect();
        this.Z = new Matrix();
        new Matrix();
        this.A0 = new Object();
        this.B0 = true;
    }

    public abstract lr6 a(nr6 nr6Var);

    public final ch7 b(lr6 lr6Var) {
        int i = this.c ? this.a : 0;
        synchronized (this.A0) {
            try {
                if (this.c && i != 0) {
                    g(lr6Var, i);
                }
                if (this.c) {
                    d(lr6Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new as6(1, new OperationCanceledException("No analyzer or executor currently set.".toString()));
    }

    public abstract void c();

    public final void d(lr6 lr6Var) {
        if (this.b != 1) {
            if (this.b == 2 && this.w0 == null) {
                this.w0 = ByteBuffer.allocateDirect(lr6Var.getHeight() * lr6Var.getWidth() * 4);
                return;
            }
            return;
        }
        if (this.x0 == null) {
            this.x0 = ByteBuffer.allocateDirect(lr6Var.getHeight() * lr6Var.getWidth());
        }
        this.x0.position(0);
        if (this.y0 == null) {
            this.y0 = ByteBuffer.allocateDirect((lr6Var.getHeight() * lr6Var.getWidth()) / 4);
        }
        this.y0.position(0);
        if (this.z0 == null) {
            this.z0 = ByteBuffer.allocateDirect((lr6Var.getHeight() * lr6Var.getWidth()) / 4);
        }
        this.z0.position(0);
    }

    public abstract void e(lr6 lr6Var);

    @Override // defpackage.mr6
    public final void f(nr6 nr6Var) {
        try {
            lr6 lr6VarA = a(nr6Var);
            if (lr6VarA != null) {
                e(lr6VarA);
            }
        } catch (IllegalStateException unused) {
        }
    }

    public final void g(lr6 lr6Var, int i) {
        yic yicVar = this.o;
        if (yicVar == null) {
            return;
        }
        yicVar.a();
        int width = lr6Var.getWidth();
        int height = lr6Var.getHeight();
        int iF = this.o.f();
        int iL = this.o.l();
        boolean z = i == 90 || i == 270;
        int i2 = z ? height : width;
        if (!z) {
            width = height;
        }
        this.o = new yic(x87.n(i2, width, iF, iL));
        if (this.b == 1) {
            ImageWriter imageWriter = this.X;
            if (imageWriter != null) {
                imageWriter.close();
            }
            this.X = ImageWriter.newInstance(this.o.getSurface(), this.o.l());
        }
    }
}
