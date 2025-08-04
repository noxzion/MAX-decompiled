package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import com.facebook.imagepipeline.common.TooManyBitmapsException;
import defpackage.ax4;
import defpackage.bm3;
import defpackage.e13;
import defpackage.jl8;
import defpackage.jr6;
import defpackage.kj4;
import defpackage.kjd;
import defpackage.lj4;
import defpackage.mm0;
import defpackage.mn0;
import defpackage.nm0;
import defpackage.nxa;
import defpackage.rf0;
import defpackage.t54;
import java.util.Locale;

@lj4
/* loaded from: classes.dex */
public abstract class DalvikPurgeableDecoder implements nxa {
    public static final byte[] b;
    public final mm0 a;

    @kj4
    public static class OreoUtils {
        private OreoUtils() {
        }
    }

    static {
        int i = jr6.a;
        kjd.D("imagepipeline");
        b = new byte[]{-1, -39};
    }

    public DalvikPurgeableDecoder() {
        if (nm0.c == null) {
            synchronized (nm0.class) {
                if (nm0.c == null) {
                    nm0.c = new mm0(nm0.b, nm0.a);
                }
            }
        }
        this.a = nm0.c;
    }

    public static boolean d(int i, e13 e13Var) {
        jl8 jl8Var = (jl8) e13Var.e0();
        return i >= 2 && jl8Var.o(i + (-2)) == -1 && jl8Var.o(i - 1) == -39;
    }

    @lj4
    private static native void nativePinBitmap(Bitmap bitmap);

    @Override // defpackage.nxa
    public final e13 a(ax4 ax4Var, Bitmap.Config config) {
        int i = ax4Var.w0;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i;
        options.inMutable = true;
        options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        e13 e13VarO = e13.o(ax4Var.a);
        e13VarO.getClass();
        try {
            return f(b(e13VarO, options));
        } finally {
            e13.S(e13VarO);
        }
    }

    public abstract Bitmap b(e13 e13Var, BitmapFactory.Options options);

    public abstract Bitmap c(e13 e13Var, int i, BitmapFactory.Options options);

    @Override // defpackage.nxa
    public final e13 e(ax4 ax4Var, Bitmap.Config config, int i, ColorSpace colorSpace) {
        int i2 = ax4Var.w0;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i2;
        options.inMutable = true;
        if (colorSpace == null) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        options.inPreferredColorSpace = colorSpace;
        e13 e13VarO = e13.o(ax4Var.a);
        e13VarO.getClass();
        try {
            return f(c(e13VarO, i, options));
        } finally {
            e13.S(e13VarO);
        }
    }

    public final t54 f(Bitmap bitmap) {
        int i;
        long j;
        int i2;
        bitmap.getClass();
        try {
            nativePinBitmap(bitmap);
            mm0 mm0Var = this.a;
            synchronized (mm0Var) {
                int iD = mn0.d(bitmap);
                int i3 = mm0Var.a;
                if (i3 < mm0Var.c) {
                    long j2 = mm0Var.b + iD;
                    if (j2 <= mm0Var.d) {
                        mm0Var.a = i3 + 1;
                        mm0Var.b = j2;
                        return e13.p0(bitmap, this.a.e, e13.Y);
                    }
                }
                int iD2 = mn0.d(bitmap);
                bitmap.recycle();
                Locale locale = Locale.US;
                mm0 mm0Var2 = this.a;
                synchronized (mm0Var2) {
                    i = mm0Var2.a;
                }
                mm0 mm0Var3 = this.a;
                synchronized (mm0Var3) {
                    j = mm0Var3.b;
                }
                mm0 mm0Var4 = this.a;
                synchronized (mm0Var4) {
                    i2 = mm0Var4.c;
                }
                int iB = this.a.b();
                StringBuilder sbI = rf0.i("Attempted to pin a bitmap of size ", iD2, " bytes. The current pool count is ", i, ", the current pool size is ");
                sbI.append(j);
                sbI.append(" bytes. The current pool max count is ");
                sbI.append(i2);
                sbI.append(", the current pool max size is ");
                sbI.append(iB);
                sbI.append(" bytes.");
                throw new TooManyBitmapsException(sbI.toString());
            }
        } catch (Exception e) {
            bitmap.recycle();
            bm3.z(e);
            throw null;
        }
    }
}
