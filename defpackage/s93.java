package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;

/* loaded from: classes.dex */
public final class s93 implements vr6 {
    public static final s93 c = new s93(true, (int) (true ? 1 : 0));
    public final boolean a;
    public final int b;

    public /* synthetic */ s93(boolean z, int i) {
        this.a = z;
        this.b = i;
    }

    @Override // defpackage.vr6
    public String a() {
        return "SimpleImageTranscoder";
    }

    @Override // defpackage.vr6
    public ii5 b(ax4 ax4Var, kl8 kl8Var, rfc rfcVar, hbc hbcVar, ColorSpace colorSpace) throws Throwable {
        Bitmap bitmapCreateBitmap;
        ii5 ii5Var;
        Integer num = 85;
        rfc rfcVar2 = rfcVar == null ? rfc.b : rfcVar;
        int i = !this.a ? 1 : n1g.i(rfcVar2, hbcVar, ax4Var, this.b);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = i;
        if (colorSpace != null) {
            options.inPreferredColorSpace = colorSpace;
        }
        try {
            Matrix matrix = null;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(ax4Var.n(), null, options);
            if (bitmapDecodeStream == null) {
                if (m75.a.i(6)) {
                    m75.a.e("SimpleImageTranscoder", "Couldn't decode the EncodedImage InputStream ! ");
                }
                return new ii5(2, 7);
            }
            zy zyVar = z47.a;
            ax4Var.n0();
            if (z47.a.contains(Integer.valueOf(ax4Var.X))) {
                int iA = z47.a(rfcVar2, ax4Var);
                Matrix matrix2 = new Matrix();
                if (iA == 2) {
                    matrix2.setScale(-1.0f, 1.0f);
                } else if (iA == 7) {
                    matrix2.setRotate(-90.0f);
                    matrix2.postScale(-1.0f, 1.0f);
                } else if (iA == 4) {
                    matrix2.setRotate(180.0f);
                    matrix2.postScale(-1.0f, 1.0f);
                } else if (iA == 5) {
                    matrix2.setRotate(90.0f);
                    matrix2.postScale(-1.0f, 1.0f);
                }
                matrix = matrix2;
            } else {
                int iB = z47.b(rfcVar2, ax4Var);
                if (iB != 0) {
                    matrix = new Matrix();
                    matrix.setRotate(iB);
                }
            }
            Matrix matrix3 = matrix;
            if (matrix3 != null) {
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrix3, false);
                } catch (OutOfMemoryError e) {
                    e = e;
                    bitmapCreateBitmap = bitmapDecodeStream;
                    m75.c("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                    ii5Var = new ii5(2, 7);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return ii5Var;
                } catch (Throwable th) {
                    th = th;
                    bitmapCreateBitmap = bitmapDecodeStream;
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    throw th;
                }
            } else {
                bitmapCreateBitmap = bitmapDecodeStream;
            }
            try {
                try {
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, num.intValue(), kl8Var);
                    ii5Var = new ii5(i > 1 ? 0 : 1, 7);
                } catch (Throwable th2) {
                    th = th2;
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    throw th;
                }
            } catch (OutOfMemoryError e2) {
                e = e2;
                m75.c("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                ii5Var = new ii5(2, 7);
                bitmapCreateBitmap.recycle();
                bitmapDecodeStream.recycle();
                return ii5Var;
            }
            bitmapCreateBitmap.recycle();
            bitmapDecodeStream.recycle();
            return ii5Var;
        } catch (OutOfMemoryError e3) {
            m75.c("SimpleImageTranscoder", "Out-Of-Memory during transcode", e3);
            return new ii5(2, 7);
        }
    }

    @Override // defpackage.vr6
    public boolean c(lq6 lq6Var) {
        return lq6Var == o84.k || lq6Var == o84.a;
    }

    @Override // defpackage.vr6
    public boolean d(ax4 ax4Var, rfc rfcVar, hbc hbcVar) {
        if (rfcVar == null) {
            rfcVar = rfc.b;
        }
        return this.a && n1g.i(rfcVar, hbcVar, ax4Var, this.b) > 1;
    }

    public s93(int i, boolean z) {
        this.b = i;
        this.a = z;
    }
}
