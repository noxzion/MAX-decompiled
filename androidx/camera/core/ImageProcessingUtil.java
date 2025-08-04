package androidx.camera.core;

import android.graphics.Bitmap;
import android.util.Log;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import defpackage.e07;
import defpackage.lr6;
import defpackage.nr6;
import defpackage.pp6;
import defpackage.pw5;
import defpackage.yic;
import java.nio.ByteBuffer;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class ImageProcessingUtil {
    public static int a;

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static lr6 a(yic yicVar, byte[] bArr) {
        e07.k(yicVar.f() == 256);
        bArr.getClass();
        Surface surface = yicVar.getSurface();
        surface.getClass();
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            return null;
        }
        return yicVar.c();
    }

    public static Bitmap b(lr6 lr6Var) {
        if (lr6Var.k0() != 35) {
            throw new IllegalArgumentException("Input image format must be YUV_420_888");
        }
        int width = lr6Var.getWidth();
        int height = lr6Var.getHeight();
        int iH = lr6Var.v()[0].H();
        int iH2 = lr6Var.v()[1].H();
        int iH3 = lr6Var.v()[2].H();
        int iF = lr6Var.v()[0].F();
        int iF2 = lr6Var.v()[1].F();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(lr6Var.getWidth(), lr6Var.getHeight(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(lr6Var.v()[0].E(), iH, lr6Var.v()[1].E(), iH2, lr6Var.v()[2].E(), iH3, iF, iF2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), width, height) == 0) {
            return bitmapCreateBitmap;
        }
        throw new UnsupportedOperationException("YUV to RGB conversion failed");
    }

    public static pp6 c(final lr6 lr6Var, nr6 nr6Var, ByteBuffer byteBuffer, int i, boolean z) {
        if (!(lr6Var.k0() == 35 && lr6Var.v().length == 3)) {
            return null;
        }
        System.currentTimeMillis();
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            return null;
        }
        Surface surface = nr6Var.getSurface();
        int width = lr6Var.getWidth();
        int height = lr6Var.getHeight();
        int iH = lr6Var.v()[0].H();
        int iH2 = lr6Var.v()[1].H();
        int iH3 = lr6Var.v()[2].H();
        int iF = lr6Var.v()[0].F();
        int iF2 = lr6Var.v()[1].F();
        if (nativeConvertAndroid420ToABGR(lr6Var.v()[0].E(), iH, lr6Var.v()[1].E(), iH2, lr6Var.v()[2].E(), iH3, iF, iF2, surface, byteBuffer, width, height, z ? iF : 0, z ? iF2 : 0, z ? iF2 : 0, i) != 0) {
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            Locale locale = Locale.US;
            System.currentTimeMillis();
            a++;
        }
        final lr6 lr6VarC = nr6Var.c();
        if (lr6VarC == null) {
            return null;
        }
        pp6 pp6Var = new pp6(lr6VarC);
        pp6Var.a(new pw5() { // from class: kr6
            @Override // defpackage.pw5
            public final void a(lr6 lr6Var2) throws Exception {
                lr6 lr6Var3;
                int i2 = ImageProcessingUtil.a;
                if (lr6VarC == null || (lr6Var3 = lr6Var) == null) {
                    return;
                }
                lr6Var3.close();
            }
        });
        return pp6Var;
    }

    public static void d(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void e(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static void f(byte[] bArr, Surface surface) {
        surface.getClass();
        nativeWriteJpegToSurface(bArr, surface);
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Surface surface, ByteBuffer byteBuffer4, int i6, int i7, int i8, int i9, int i10, int i11);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Bitmap bitmap, int i6, int i7, int i8);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i, int i2, int i3, int i4, boolean z);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}
