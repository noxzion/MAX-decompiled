package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* loaded from: classes2.dex */
public final class po0 extends ii0 {
    public static final /* synthetic */ int f = 0;
    public final yp6 c;
    public final int d;
    public final int e;

    public po0(yp6 yp6Var, int i, int i2) {
        this.c = yp6Var;
        this.d = i;
        this.e = i2;
    }

    public static void e(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        try {
            bitmap.recycle();
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.k1b
    public final ov0 b() {
        return new ngd("radius=" + this.d + ",sampling=" + this.e);
    }

    @Override // defpackage.ii0
    public final void d(Bitmap bitmap, Bitmap bitmap2) {
        Bitmap bitmap3;
        int i = this.e;
        Bitmap bitmapCreateScaledBitmap = null;
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2.getWidth() / i, bitmap2.getHeight() / i, Bitmap.Config.ARGB_8888);
            try {
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                float f2 = 1.0f / i;
                canvas.scale(f2, f2);
                Paint paint = new Paint();
                paint.setFlags(2);
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint);
                Bitmap bitmapA = this.c.a(bitmapCreateBitmap, this.d);
                try {
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapA, bitmap.getWidth(), bitmap.getHeight(), true);
                    bitmapA.recycle();
                    super.d(bitmap, bitmapCreateScaledBitmap);
                    e(bitmapA);
                    e(bitmapCreateScaledBitmap);
                } catch (Throwable th) {
                    th = th;
                    bitmap3 = bitmapCreateScaledBitmap;
                    bitmapCreateScaledBitmap = bitmapA;
                    try {
                        udd.s("po0", "process: failed to process blur", th);
                        throw th;
                    } catch (Throwable th2) {
                        e(bitmapCreateScaledBitmap);
                        e(bitmap3);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bitmap3 = null;
                bitmapCreateScaledBitmap = bitmapCreateBitmap;
            }
        } catch (Throwable th4) {
            th = th4;
            bitmap3 = null;
        }
    }

    @Override // defpackage.ii0, defpackage.k1b
    public final String getName() {
        return po0.class.getSimpleName();
    }
}
