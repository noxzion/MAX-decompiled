package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class mn0 {
    public static final r7e a = new r7e(new m(19));

    public static final afc a(InputStream inputStream) {
        wia wiaVar = null;
        if (inputStream == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        r7e r7eVar = a;
        ByteBuffer byteBufferAllocate = (ByteBuffer) ((p0b) r7eVar.getValue()).h();
        if (byteBufferAllocate == null) {
            rt0 rt0Var = d24.a;
            byteBufferAllocate = ByteBuffer.allocate(16384);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            options.inTempStorage = byteBufferAllocate.array();
            BitmapFactory.decodeStream(inputStream, null, options);
            ColorSpace colorSpace = options.outColorSpace;
            int i = options.outWidth;
            int i2 = options.outHeight;
            afc afcVar = new afc();
            afcVar.a = colorSpace;
            if (i != -1 && i2 != -1) {
                wiaVar = new wia(Integer.valueOf(i), Integer.valueOf(i2));
            }
            afcVar.b = wiaVar;
            return afcVar;
        } finally {
            ((p0b) r7eVar.getValue()).g(byteBufferAllocate);
        }
    }

    public static final int b(Bitmap.Config config) {
        switch (config == null ? -1 : ln0.$EnumSwitchMapping$0[config.ordinal()]) {
            case 1:
            case 6:
            case 7:
                return 4;
            case 2:
                return 1;
            case 3:
            case 4:
                return 2;
            case 5:
                return 8;
            default:
                throw new UnsupportedOperationException("The provided Bitmap.Config is not supported");
        }
    }

    public static final int c(int i, int i2, Bitmap.Config config) {
        if (i <= 0) {
            throw new IllegalArgumentException(wn6.h(i, "width must be > 0, width is: ").toString());
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException(wn6.h(i2, "height must be > 0, height is: ").toString());
        }
        int iB = b(config);
        int i3 = i * i2 * iB;
        if (i3 > 0) {
            return i3;
        }
        StringBuilder sbI = rf0.i("size must be > 0: size: ", i3, ", width: ", i, ", height: ");
        sbI.append(i2);
        sbI.append(", pixelSize: ");
        sbI.append(iB);
        throw new IllegalStateException(sbI.toString().toString());
    }

    public static final int d(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        try {
            return bitmap.getAllocationByteCount();
        } catch (NullPointerException unused) {
            return bitmap.getByteCount();
        }
    }
}
