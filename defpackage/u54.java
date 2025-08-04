package defpackage;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;

/* loaded from: classes.dex */
public final class u54 extends zg0 implements CloseableStaticBitmap {
    public static final /* synthetic */ int x0 = 0;
    public volatile Bitmap X;
    public final tjb Y;
    public final int Z;
    public e13 o;
    public final int w0;

    public u54(Bitmap bitmap, nbc nbcVar, tjb tjbVar, int i, int i2) {
        bitmap.getClass();
        this.X = bitmap;
        Bitmap bitmap2 = this.X;
        nbcVar.getClass();
        this.o = e13.p0(bitmap2, nbcVar, e13.Y);
        this.Y = tjbVar;
        this.Z = i;
        this.w0 = i2;
    }

    @Override // com.facebook.imagepipeline.image.CloseableStaticBitmap
    public final synchronized e13 cloneUnderlyingBitmapReference() {
        return e13.o(this.o);
    }

    @Override // defpackage.b13, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        e13 e13Var;
        synchronized (this) {
            e13Var = this.o;
            this.o = null;
            this.X = null;
        }
        if (e13Var != null) {
            e13Var.close();
        }
    }

    @Override // com.facebook.imagepipeline.image.CloseableStaticBitmap
    public final synchronized e13 convertToBitmapReference() {
        e13 e13Var;
        ez3.n(this.o, "Cannot convert a closed static bitmap");
        synchronized (this) {
            e13Var = this.o;
            this.o = null;
            this.X = null;
        }
        return e13Var;
        return e13Var;
    }

    public final void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        m75.m("DefaultCloseableStaticBitmap", "finalize: %s %x still open.", u54.class.getSimpleName(), Integer.valueOf(System.identityHashCode(this)));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // com.facebook.imagepipeline.image.CloseableStaticBitmap
    public final int getExifOrientation() {
        return this.w0;
    }

    @Override // defpackage.b13, defpackage.oq6
    public final int getHeight() {
        int i;
        if (this.Z % 180 != 0 || (i = this.w0) == 5 || i == 7) {
            Bitmap bitmap = this.X;
            if (bitmap == null) {
                return 0;
            }
            return bitmap.getWidth();
        }
        Bitmap bitmap2 = this.X;
        if (bitmap2 == null) {
            return 0;
        }
        return bitmap2.getHeight();
    }

    @Override // defpackage.zg0, defpackage.b13
    public final tjb getQualityInfo() {
        return this.Y;
    }

    @Override // com.facebook.imagepipeline.image.CloseableStaticBitmap
    public final int getRotationAngle() {
        return this.Z;
    }

    @Override // defpackage.b13
    public final int getSizeInBytes() {
        return mn0.d(this.X);
    }

    @Override // com.facebook.imagepipeline.image.CloseableStaticBitmap
    public final Bitmap getUnderlyingBitmap() {
        return this.X;
    }

    @Override // defpackage.b13, defpackage.oq6
    public final int getWidth() {
        int i;
        if (this.Z % 180 != 0 || (i = this.w0) == 5 || i == 7) {
            Bitmap bitmap = this.X;
            if (bitmap == null) {
                return 0;
            }
            return bitmap.getHeight();
        }
        Bitmap bitmap2 = this.X;
        if (bitmap2 == null) {
            return 0;
        }
        return bitmap2.getWidth();
    }

    @Override // defpackage.b13
    public final synchronized boolean isClosed() {
        return this.o == null;
    }

    public u54(e13 e13Var, tjb tjbVar, int i, int i2) {
        e13 e13VarN = e13Var.n();
        e13VarN.getClass();
        this.o = e13VarN;
        this.X = (Bitmap) e13VarN.e0();
        this.Y = tjbVar;
        this.Z = i;
        this.w0 = i2;
    }
}
